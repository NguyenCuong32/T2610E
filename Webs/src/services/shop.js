import { request } from "./http.js";
function resource(path) {
  return {
    list: () => request(path),
    save: (id, data) =>
      id ? request(path + "/" + id, "PUT", data) : request(path, "POST", data),
    remove: (id) => request(path + "/" + id, "DELETE"),
  };
}
export const shop = {
  products: resource("products"),
  categories: resource("categories"),
  customers: resource("customers"),
  orders: {
    list: () => request("orders"),
    create: (data) => request("orders", "POST", data),
    process: (id, action) => request("orders/" + id + "/" + action, "PATCH"),
  },
};
export async function loadShop() {
  const entries = await Promise.all(
    Object.entries(shop).map(async ([key, api]) => [key, await api.list()]),
  );
  return Object.fromEntries(entries);
}
