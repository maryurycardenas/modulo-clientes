// Componente principal: menú superior + navegación entre pantallas.
// La navegación usa el "hash" de la dirección (#/clientes, #/clientes/nuevo, ...).
function App() {
  const [ruta, setRuta] = React.useState(window.location.hash || "#/clientes");

  // Cuando cambia el hash (el usuario pulsa un enlace), actualiza la pantalla.
  React.useEffect(() => {
    const alCambiar = () => setRuta(window.location.hash || "#/clientes");
    window.addEventListener("hashchange", alCambiar);
    return () => window.removeEventListener("hashchange", alCambiar);
  }, []);

  // Decide qué pantalla mostrar según la ruta.
  let pantalla;
  const edicion = ruta.match(/^#\/clientes\/(\d+)\/editar$/);
  if (ruta === "#/clientes/nuevo") pantalla = <FormularioCliente key="nuevo" />;
  else if (edicion) pantalla = <FormularioCliente key={edicion[1]} id={edicion[1]} />;
  else if (ruta === "#/clientes") pantalla = <ListaClientes />;
  else pantalla = <p>La página no existe. <a href="#/clientes">Volver a clientes</a></p>;

  return (
    <>
      <header className="barra">
        <h1 className="barra__titulo">Módulo de clientes</h1>
        <nav className="barra__menu">
          <a href="#/clientes" className={ruta === "#/clientes" ? "active" : ""}>Clientes</a>
          <a href="#/clientes/nuevo" className={ruta === "#/clientes/nuevo" ? "active" : ""}>Nuevo cliente</a>
        </nav>
      </header>
      <main className="contenido">{pantalla}</main>
    </>
  );
}

ReactDOM.createRoot(document.getElementById("root")).render(<App />);
