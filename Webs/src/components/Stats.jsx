export default function Stats({ items }) {
  return (
    <div className="stats">
      {items.map(([label, value, Icon, color]) => (
        <section key={label}>
          <i className={color}>
            <Icon />
          </i>
          <div>
            {label}
            <strong>{value}</strong>
          </div>
        </section>
      ))}
    </div>
  );
}
