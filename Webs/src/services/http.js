export async function request(path, method = "GET", data) {
  const response = await fetch("/api/" + path, {
    method,
    headers: data ? { "Content-Type": "application/json" } : {},
    body: JSON.stringify(data),
  });
  const value = await response.json().catch(() => null);
  if (!response.ok)
    throw new Error(
      value?.message ||
        (response.status >= 500
          ? "Không thể tải dữ liệu. Kiểm tra máy chủ Example 02."
          : "Dữ liệu không hợp lệ."),
    );
  return value;
}
