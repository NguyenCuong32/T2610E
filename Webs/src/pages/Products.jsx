import { useState } from "react";
import {
  Package,
  Warehouse,
  PackageX,
  Keyboard,
  Mouse,
  Cable,
  Laptop,
} from "lucide-react";
import List, { Actions } from "../components/List";
import Stats from "../components/Stats";
import { money, code, matches } from "../format";
function icon(name) {
  return (
    [/phím/i, /chuột/i, /cáp/i, /laptop/i]
      .map((pattern, i) =>
        pattern.test(name) ? [Keyboard, Mouse, Cable, Laptop][i] : null,
      )
      .find(Boolean) || Package
  );
}
export default function Products({ products, categories, open }) {
  const [q, search] = useState(""),
    [category, filter] = useState(""),
    [stock, status] = useState("");
  const rows = products.filter(
    (p) =>
      matches(q, p.name, code("SP", p.id)) &&
      (!category || p.categoryId === Number(category)) &&
      (!stock || (stock === "in") === p.stock > 0),
  );
  return (
    <>
      <Stats
        items={[
          ["Tổng sản phẩm", products.length, Package, "purple"],
          [
            "Tổng tồn kho",
            products.reduce((n, p) => n + p.stock, 0),
            Warehouse,
            "green",
          ],
          [
            "Hết hàng",
            products.filter((p) => !p.stock).length,
            PackageX,
            "orange",
          ],
        ]}
      />
      <List
        query={q}
        setQuery={search}
        placeholder="Tìm theo tên hoặc mã sản phẩm"
        filters={
          <>
            <select
              aria-label="Danh mục"
              value={category}
              onChange={(e) => filter(e.target.value)}
            >
              <option value="">Tất cả danh mục</option>
              {categories.map((c) => (
                <option key={c.id} value={c.id}>
                  {c.name}
                </option>
              ))}
            </select>
            <select
              aria-label="Trạng thái"
              value={stock}
              onChange={(e) => status(e.target.value)}
            >
              <option value="">Tất cả trạng thái</option>
              <option value="in">Còn hàng</option>
              <option value="out">Hết hàng</option>
            </select>
          </>
        }
        columns={[
          "Sản phẩm",
          "Danh mục",
          "Giá bán",
          "Tồn kho",
          "Trạng thái",
          "Thao tác",
        ]}
        rows={rows}
        render={(p) => {
          const Icon = icon(p.name);
          return (
            <>
              <td>
                <div className="product">
                  <i
                    className={
                      ["purple", "blue", "orange", "green"][(p.id - 1) % 4]
                    }
                  >
                    <Icon />
                  </i>
                  <div>
                    <b>{p.name}</b>
                    <small>{code("SP", p.id)}</small>
                  </div>
                </div>
              </td>
              <td>{categories.find((c) => c.id === p.categoryId)?.name}</td>
              <td>
                <b>{money(p.price)}</b>
              </td>
              <td>{p.stock}</td>
              <td>
                <span className={p.stock ? "green" : "rose"}>
                  {p.stock ? "Còn hàng" : "Hết hàng"}
                </span>
              </td>
              <td>
                <Actions row={p} open={open} />
              </td>
            </>
          );
        }}
      />
    </>
  );
}
