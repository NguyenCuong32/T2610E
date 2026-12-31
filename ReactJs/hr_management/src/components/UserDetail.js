import "./UserDetail.css";

function UserDetail({ user, onClose }) {
    if (!user) return null;

    return (
        <div className="detail-overlay" role="presentation" onClick={onClose}>
            <section
                className="user-detail-modal"
                role="dialog"
                aria-modal="true"
                aria-labelledby="user-detail-title"
                onClick={(event) => event.stopPropagation()}
            >
                <button className="detail-close" type="button" aria-label="Close" onClick={onClose}>
                    ×
                </button>
                <div className="detail-heading">
                    <img src={user.image} alt={user.fullname} />
                    <div>
                        <span>{user.code}</span>
                        <h2 id="user-detail-title">{user.fullname}</h2>
                        <p>{user.title} · {user.location}</p>
                    </div>
                </div>
                <div className="detail-contact">
                    <span>{user.email}</span>
                    <span>{user.phone}</span>
                </div>
                <div className="detail-sections">
                    <DetailSection title="Quá trình học tập" items={user.education} />
                    <DetailSection title="Quá trình làm việc" items={user.experience} />
                    <DetailSection title="Thành tích" items={user.achievements} />
                </div>
            </section>
        </div>
    );
}

function DetailSection({ title, items = [] }) {
    return (
        <div className="detail-section">
            <h3>{title}</h3>
            <ul>
                {items.map((item, index) => <li key={`${title}-${index}`}>{item}</li>)}
            </ul>
        </div>
    );
}

export default UserDetail;
