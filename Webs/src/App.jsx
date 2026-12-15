import { useState, useEffect } from "react";
import {
  Box,
  Boxes,
  Shapes,
  Users,
  ShoppingBag,
  Plus,
  RefreshCw,
} from "lucide-react";
import Products from "./pages/Products";
import Categories from "./pages/Categories";
import Customers from "./pages/Customers";
import Orders from "./pages/Orders";
import Editor from "./components/Editor";
import { loadShop } from "./services/shop";

const pages = {
  products: [
    "Sản phẩm",
    Box,
    Products,
    "Theo dõi giá bán và số lượng tồn kho.",
  ],
  categories: [
    "Danh mục",
    Shapes,
    Categories,
    "Phân loại sản phẩm trong cửa hàng.",
  ],
  customers: [
    "Khách hàng",
    Users,
    Customers,
    "Quản lý thông tin liên hệ và lịch sử mua hàng.",
  ],
  orders: [
    "Đơn hàng",
    ShoppingBag,
    Orders,
    "Tạo đơn và theo dõi trạng thái xử lý.",
  ],
};
function current() {
  const key = location.hash.slice(1);
  return Object.hasOwn(pages, key) ? key : "products";
}
export default function App() {
  const [page, setPage] = useState(current),
    [data, setData] = useState(null),
    [error, setError] = useState(""),
    [busy, setBusy] = useState(false),
    [modal, open] = useState(null);
  const [title, , Page, description] = pages[page];
  async function refresh() {
    setBusy(true);
    setError("");
    try {
      setData(await loadShop());
    } catch (e) {
      setError(e.message);
      setData(null);
    } finally {
      setBusy(false);
    }
  }
  useEffect(() => {
    refresh();
    const change = () => {
      setPage(current());
      open(null);
    };
    window.addEventListener("hashchange", change);
    return () => window.removeEventListener("hashchange", change);
  }, []);
  return (
    <>
      <header>
        <div className="wrap bar">
          <a className="brand" href="#products">
            <i>
              <Boxes />
            </i>
            Kho Việt
          </a>
          <nav>
            {Object.entries(pages).map(([key, [name, Icon]]) => (
              <a
                key={key}
                href={"#" + key}
                aria-current={page === key ? "page" : undefined}
              >
                <Icon />
                {name}
              </a>
            ))}
          </nav>
          <button title="Tải lại dữ liệu" disabled={busy} onClick={refresh}>
            <RefreshCw />
          </button>
        </div>
      </header>
      <main className="wrap">
        <div className="heading">
          <div>
            <h1>{title}</h1>
            <p>{description}</p>
          </div>
          <button
            className="primary"
            disabled={!data || busy}
            onClick={() => open({})}
          >
            <Plus />
            {page === "orders" ? "Tạo" : "Thêm"} {title.toLowerCase()}
          </button>
        </div>
        {error ? (
          <section role="alert">
            {error} <button onClick={refresh}>Thử lại</button>
          </section>
        ) : data ? (
          <Page key={page} {...data} open={open} />
        ) : (
          <p>Đang tải…</p>
        )}
        {modal && data && (
          <Editor
            page={page}
            title={title.toLowerCase()}
            data={data}
            modal={modal}
            close={() => open(null)}
            refresh={refresh}
          />
        )}
      </main>
    </>
  );
}
