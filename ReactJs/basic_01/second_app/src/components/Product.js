import css from './Product.css';
function Product() {
    return (
        <div className="product" style={{ height: '280px', width: '250px' }}>
            <h1>Product Name</h1>
            <img style={{ width: '120px', height: '120px' ,borderRadius: '16px'}} src="./products/focaccia.jpg" alt="Product Image" />
            <p>Product Description</p>
            <p>Price: $99.99</p>
        </div>
    )
}
export default Product;