import { useEffect, useState } from "react";
import "./UserManagerPage.css";
import User from "../components/User";
import UserDetail from "../components/UserDetail";
function UserManagerPage({ users }) {
    const [selectedUser, setSelectedUser] = useState(null);

    useEffect(() => {
        const closeWithEscape = (event) => {
            if (event.key === "Escape") setSelectedUser(null);
        };
        window.addEventListener("keydown", closeWithEscape);
        return () => window.removeEventListener("keydown", closeWithEscape);
    }, []);

    return (
        <main className="user-manager-page" id="team">
            <h1>User Manager</h1>
            {users.map(user => (
                <User key={user.id} user={user} onDetail={setSelectedUser} />
            ))}
            <UserDetail user={selectedUser} onClose={() => setSelectedUser(null)} />
        </main>
    );
}
export default UserManagerPage;
