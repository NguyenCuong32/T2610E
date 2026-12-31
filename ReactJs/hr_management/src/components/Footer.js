import "./Footer.css";

function Footer() {
    return (
        <footer className="site-footer" id="about">
            <div className="footer-inner">
                <div>
                    <p className="footer-brand">HR Management</p>
                    <p className="footer-description">A simple, people-first employee directory.</p>
                </div>
                <p className="copyright">© {new Date().getFullYear()} HR Management. All rights reserved.</p>
            </div>
        </footer>
    );
}

export default Footer;
