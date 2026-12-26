import css from './Product.css';
function Product() {
    return (
        <div className="product" style={{ height: '320px', width: '250px', display: 'flex', flexDirection: 'column', alignItems: 'center', justifyContent: 'space-between' }}>
            <h1>Product Name</h1>
            <img style={{ width: '120px', height: '120px' ,borderRadius: '16px'}} src="./products/focaccia.jpg" alt="Product Image" />
            <p>Product Description</p>
            <p>Price: $99.99</p>
            <button className="button" style={{ backgroundColor: '#2c642e' }}>Add to Cart</button>
            <button className="button" style={{ backgroundColor: '#4caf50' }}>Buy Now</button>
        </div>
    )
}
export default Product;