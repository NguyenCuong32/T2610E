import "./User.css";
function User({ user, onDetail }) {
    return (
        <div className="user">
            <img src={user.image} alt={user.fullname} />
            <h2>{user.code}</h2>
            <h2>{user.fullname}</h2>
            <p>{user.title}</p>
            <p>{user.location}</p>
            <p>{user.email}</p>
            <p>{user.phone}</p>
            <button className="user-detail-button" type="button" onClick={() => onDetail(user)}>
                Detail
            </button>
        </div>
    );
}
export default User;
