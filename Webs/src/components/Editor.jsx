import { useState, useEffect, useRef } from "react";
import { X } from "lucide-react";
import { shop } from "../services/shop";
import Fields from "./Fields";
import OrderFields from "./OrderFields";
import { code } from "../format";

export default function Editor({
  page,
  title,
  data,
  modal: { row, remove },
  close,
  refresh,
}) {
  const ref = useRef(null);
  const [busy, setBusy] = useState(false),
    [error, setError] = useState("");
  const order = page === "orders";
  const heading =
    order && row
      ? "Đơn hàng " + code("DH", row.id)
      : (remove ? "Xóa" : row ? "Sửa" : order ? "Tạo" : "Thêm") + " " + title;
  useEffect(() => {
    ref.current.showModal();
  }, []);
  async function submit(event) {
    event.preventDefault();
    if (busy) return;
    const action = event.nativeEvent.submitter?.value;
    if (
      action === "cancel" &&
      !window.confirm("Hủy đơn hàng và hoàn lại tồn kho?")
    )
      return;
    const values = Object.fromEntries(new FormData(event.currentTarget));
    setBusy(true);
    try {
      const api = shop[page];
      if (remove) await api.remove(row.id);
      else if (order) {
        if (row) await api.process(row.id, action);
        else {
          const items = data.products
            .map((p) => ({
              productId: p.id,
              quantity: Number(values["qty-" + p.id]),
            }))
            .filter((line) => line.quantity > 0);
          if (!items.length)
            throw new Error("Hãy nhập số lượng cho ít nhất một sản phẩm.");
          await api.create({ customerId: Number(values.customerId), items });
        }
      } else {
        for (const key of ["categoryId", "price", "stock"])
          if (key in values) values[key] = Number(values[key]);
        await api.save(row?.id, values);
      }
      close();
      refresh();
    } catch (e) {
      setError(e.message);
      setBusy(false);
    }
  }
  return (
    <dialog
      ref={ref}
      aria-labelledby="heading"
      onCancel={(e) => (busy ? e.preventDefault() : close())}
    >
      <form onSubmit={submit}>
        <div className="line">
          <h2 id="heading">{heading}</h2>
          <button type="button" title="Đóng" disabled={busy} onClick={close}>
            <X />
          </button>
        </div>
        {remove ? (
          <p>Bạn muốn xóa “{row.name}”?</p>
        ) : order ? (
          <OrderFields row={row} {...data} />
        ) : (
          <Fields
            page={page}
            title={title}
            row={row}
            categories={data.categories}
          />
        )}
        {error && <p role="alert">{error}</p>}
        <div className="actions">
          <button type="button" disabled={busy} onClick={close}>
            Đóng
          </button>
          {order && row ? (
            row.status === "PENDING" && (
              <>
                <button className="red" value="cancel" disabled={busy}>
                  Hủy đơn
                </button>
                <button className="primary" value="complete" disabled={busy}>
                  Hoàn thành
                </button>
              </>
            )
          ) : (
            <button
              disabled={
                busy ||
                (order &&
                  (!data.customers.length ||
                    !data.products.some((p) => p.stock)))
              }
              className={remove ? "danger" : "primary"}
            >
              {remove ? "Xóa" : order ? "Tạo đơn" : "Lưu"}
            </button>
          )}
        </div>
      </form>
    </dialog>
  );
}
