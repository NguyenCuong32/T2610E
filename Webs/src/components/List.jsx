import { Search, Pencil, Trash2 } from "lucide-react";
export function Actions({ row, open }) {
  return (
    <div className="actions">
      <button title={"Sửa " + row.name} onClick={() => open({ row })}>
        <Pencil />
      </button>
      <button
        className="red"
        title={"Xóa " + row.name}
        onClick={() => open({ row, remove: true })}
      >
        <Trash2 />
      </button>
    </div>
  );
}
export default function List({
  query,
  setQuery,
  placeholder,
  filters,
  columns,
  rows,
  render,
}) {
  return (
    <section>
      <div className="tools">
        <label className="search">
          <Search />
          <input
            type="search"
            aria-label={placeholder}
            placeholder={placeholder}
            value={query}
            onChange={(e) => setQuery(e.target.value)}
          />
        </label>
        {filters}
      </div>
      <div className="scroll">
        <table>
          <thead>
            <tr>
              {columns.map((c) => (
                <th key={c}>{c}</th>
              ))}
            </tr>
          </thead>
          <tbody>
            {rows.map((row) => (
              <tr key={row.id}>{render(row)}</tr>
            ))}
          </tbody>
        </table>
      </div>
      <footer>
        {rows.length
          ? "Hiển thị " + rows.length + " kết quả"
          : "Không có dữ liệu phù hợp"}
      </footer>
    </section>
  );
}
