import { useState } from "react";
import List, { Actions } from "../components/List";
import { matches, code } from "../format";
export default function Customers({ customers, orders, open }) {
  const [q, search] = useState("");
  return (
    <List
      query={q}
      setQuery={search}
      placeholder="Tìm tên hoặc số điện thoại"
      columns={["Mã", "Khách hàng", "Điện thoại", "Số đơn hàng", "Thao tác"]}
      rows={customers.filter((c) => matches(q, c.name, c.phone))}
      render={(c) => (
        <>
          <td>{code("KH", c.id)}</td>
          <td>
            <b>{c.name}</b>
          </td>
          <td>{c.phone}</td>
          <td>{orders.filter((o) => o.customerId === c.id).length}</td>
          <td>
            <Actions row={c} open={open} />
          </td>
        </>
      )}
    />
  );
}
