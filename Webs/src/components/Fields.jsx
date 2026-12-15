export default function Fields({ page, title, row, categories }) {
  return (
    <>
      <label>
        Tên {title}
        <input name="name" required defaultValue={row?.name} />
      </label>
      {page === "customers" && (
        <label>
          Số điện thoại
          <input type="tel" name="phone" required defaultValue={row?.phone} />
        </label>
      )}
      {page === "products" && (
        <>
          <label>
            Danh mục
            <select
              name="categoryId"
              required
              defaultValue={row?.categoryId || ""}
            >
              <option value="">
                {categories.length ? "Chọn danh mục" : "Hãy tạo danh mục trước"}
              </option>
              {categories.map((c) => (
                <option key={c.id} value={c.id}>
                  {c.name}
                </option>
              ))}
            </select>
          </label>
          <label>
            Giá bán (₫)
            <input
              name="price"
              type="number"
              min="0"
              required
              defaultValue={row?.price}
            />
          </label>
          <label>
            Tồn kho
            <input
              name="stock"
              type="number"
              min="0"
              required
              defaultValue={row?.stock}
            />
          </label>
        </>
      )}
    </>
  );
}
