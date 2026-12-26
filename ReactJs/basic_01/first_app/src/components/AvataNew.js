import './AvataNew.css';
function AvataNew({avata}) {
    return (
        <div className ="avata" style={{ width: '300px', height: '300px', border: '1px solid #ccc', padding: '10px', textAlign: 'center' ,borderRadius:'8px' }}>
            <img style={{ width: '120px', height: '120px', borderRadius: '64px' }} src="./avatas/focaccia.jpg" alt="Product Image" />
            <br />
            <b>{avata.name}</b>
            <p>{avata.title}</p>
            <p>Location: {avata.location}</p>
            <button className="button" style={{ backgroundColor: '#2c642e' }}>Follow</button>
            <button className="button" style={{ backgroundColor: '#4caf50' }}>Message</button>
        </div>
    )
}
export default AvataNew;