export const money = (n) => n.toLocaleString("vi-VN") + " ₫";
export const code = (prefix, id) => prefix + String(id).padStart(3, "0");
export const statuses = {
  PENDING: "Chờ xử lý",
  CANCELLED: "Đã hủy",
  COMPLETED: "Hoàn thành",
};
export const matches = (q, ...values) =>
  values.join(" ").toLowerCase().includes(q.trim().toLowerCase());
