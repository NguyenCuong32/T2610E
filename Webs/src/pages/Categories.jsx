import { useState } from "react";
import List, { Actions } from "../components/List";
import { matches, code } from "../format";
export default function Categories({ categories, products, open }) {
  const [q, search] = useState("");
  return (
    <List
      query={q}
      setQuery={search}
      placeholder="Tìm danh mục"
      columns={["Mã", "Danh mục", "Số sản phẩm", "Thao tác"]}
      rows={categories.filter((c) => matches(q, c.name, code("DM", c.id)))}
      render={(c) => (
        <>
          <td>{code("DM", c.id)}</td>
          <td>
            <b>{c.name}</b>
          </td>
          <td>{products.filter((p) => p.categoryId === c.id).length}</td>
          <td>
            <Actions row={c} open={open} />
          </td>
        </>
      )}
    />
  );
}
