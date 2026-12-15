import { useState } from "react";
import List from "../components/List";
import { code, matches, money, statuses } from "../format";
export default function Orders({ orders, customers, open }) {
  const [q, search] = useState(""),
    [status, filter] = useState("");
  const customer = (o) => customers.find((c) => c.id === o.customerId)?.name;
  return (
    <List
      query={q}
      setQuery={search}
      placeholder="Tìm mã đơn hoặc khách hàng"
      filters={
        <select
          aria-label="Trạng thái"
          onChange={(e) => filter(e.target.value)}
        >
          <option value="">Tất cả trạng thái</option>
          {Object.entries(statuses).map(([key, label]) => (
            <option key={key} value={key}>
              {label}
            </option>
          ))}
        </select>
      }
      columns={[
        "Đơn hàng",
        "Khách hàng",
        "Tổng tiền",
        "Trạng thái",
        "Thao tác",
      ]}
      rows={orders
        .filter(
          (o) =>
            (!status || o.status === status) &&
            matches(q, customer(o), code("DH", o.id)),
        )
        .reverse()}
      render={(o) => (
        <>
          <td>{code("DH", o.id)}</td>
          <td>{customer(o)}</td>
          <td>{money(o.total)}</td>
          <td>
            <span className={o.status}>{statuses[o.status]}</span>
          </td>
          <td>
            <button onClick={() => open({ row: o })}>Chi tiết</button>
          </td>
        </>
      )}
    />
  );
}
