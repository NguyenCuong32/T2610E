const money = n => new Intl.NumberFormat('vi-VN', { style: 'currency', currency: 'VND' }).format(n);
const getCart = () => JSON.parse(localStorage.getItem('minishop-cart') || '[]');
const saveCart = cart => { localStorage.setItem('minishop-cart', JSON.stringify(cart)); updateCartBadge(); };
function updateCartBadge() { 
    const el = document.querySelector('[data-cart-count]');
    if (el) el.textContent = getCart().reduce((s, i) => s + i.quantity, 0) 
    }
function addToCart(product) { const cart = getCart(), item = cart.find(i => i.id === product.id); if (item) item.quantity = Math.min(item.quantity + 1, product.stock); else cart.push({ id: product.id, name: product.name, price: product.price, image: product.image, stock: product.stock, quantity: 1 }); saveCart(cart); alert('Đã thêm sản phẩm vào giỏ hàng.'); }
document.addEventListener('DOMContentLoaded', updateCartBadge);
