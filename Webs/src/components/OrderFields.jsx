import { useState } from "react";
import { money, statuses } from "../format";
export default function OrderFields({ row, customers, products }) {
  const [qty, setQty] = useState({});
  if (row)
    return (
      <>
        <b>
          {customers.find((c) => c.id === row.customerId)?.name} ·{" "}
          {statuses[row.status]}
        </b>
        {row.items.map((item, i) => (
          <div className="line" key={i}>
            {item.productName} × {item.quantity}
            <b>{money(item.subtotal)}</b>
          </div>
        ))}
        <div className="line">
          Tổng tiền<b>{money(row.total)}</b>
        </div>
      </>
    );
  const available = products.filter((p) => p.stock > 0);
  if (!customers.length || !available.length)
    return <p>Cần có khách hàng và sản phẩm còn hàng để tạo đơn.</p>;
  return (
    <>
      <label>
        Khách hàng
        <select required name="customerId" defaultValue="">
          <option value="">Chọn khách hàng</option>
          {customers.map((c) => (
            <option key={c.id} value={c.id}>
              {c.name} · {c.phone}
            </option>
          ))}
        </select>
      </label>
      {available.map((p) => (
        <label className="line" key={p.id}>
          <div>
            {p.name}
            <small>
              {money(p.price)} · Còn {p.stock}
            </small>
          </div>
          <input
            type="number"
            min="0"
            max={p.stock}
            name={"qty-" + p.id}
            placeholder="0"
            onChange={(e) => setQty({ ...qty, [p.id]: Number(e.target.value) })}
          />
        </label>
      ))}
      <div className="line">
        Tổng tiền
        <b>
          {money(
            available.reduce((sum, p) => sum + p.price * (qty[p.id] || 0), 0),
          )}
        </b>
      </div>
    </>
  );
}
