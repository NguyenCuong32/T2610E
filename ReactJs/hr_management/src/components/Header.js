import "./Header.css";

function Header() {
    return (
        <header className="site-header">
            <div className="header-inner">
                <a className="brand" href="/" aria-label="HR Management home">
                    <span className="brand-mark">HR</span>
                    <span>HR Management</span>
                </a>
                <nav className="main-nav" aria-label="Main navigation">
                    <a className="nav-link active" href="#team">Employees</a>
                    <a className="nav-link" href="#about">About us</a>
                </nav>
                <div className="header-status" aria-label="System status">
                    <span className="status-dot" />
                    <span>System online</span>
                </div>
            </div>
        </header>
    );
}

export default Header;
