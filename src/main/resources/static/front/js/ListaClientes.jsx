// Pantalla 1: lista de clientes con buscador, editar y eliminar.
function ListaClientes() {
  const [clientes, setClientes] = React.useState([]);
  const [texto, setTexto] = React.useState("");
  const [cargando, setCargando] = React.useState(true);
  const [error, setError] = React.useState("");
  // Mensaje que deja el formulario (por ejemplo "Cliente creado"), si hay alguno.
  const [mensaje, setMensaje] = React.useState(window.mensajePendiente || "");

  // Pide la lista al back-end y la guarda en el estado.
  async function cargarClientes(filtro = "") {
    setCargando(true);
    setError("");
    try {
      setClientes(await clienteService.listar(filtro));
    } catch (e) {
      setError("No se pudo conectar con el servidor. ¿Está encendido Spring Boot?");
    } finally {
      setCargando(false);
    }
  }

  // Se ejecuta una sola vez, al abrir la pantalla.
  React.useEffect(() => {
    window.mensajePendiente = "";
    cargarClientes();
  }, []);

  function buscar(evento) {
    evento.preventDefault(); // evita que el formulario recargue la página
    cargarClientes(texto);
  }

  async function eliminar(cliente) {
    if (!window.confirm("¿Eliminar a " + cliente.nombre + "?")) return;
    try {
      await clienteService.eliminar(cliente.id);
      setMensaje("Cliente eliminado.");
      cargarClientes(texto);
    } catch (e) {
      setError("No se pudo eliminar el cliente.");
    }
  }

  return (
    <section>
      <h2>Clientes</h2>
      {mensaje && <p className="aviso aviso--ok">{mensaje}</p>}
      {error && <p className="aviso aviso--error">{error}</p>}

      <form className="buscador" onSubmit={buscar}>
        <input
          value={texto}
          onChange={(e) => setTexto(e.target.value)}
          placeholder="Buscar por nombre o correo"
          aria-label="Buscar cliente"
        />
        <button type="submit">Buscar</button>
        <a className="boton boton--principal" href="#/clientes/nuevo">Nuevo cliente</a>
      </form>

      {cargando ? (
        <p>Cargando clientes…</p>
      ) : clientes.length === 0 ? (
        <p>No hay clientes. Crea el primero con «Nuevo cliente».</p>
      ) : (
        <div className="tabla-contenedor">
          <table>
            <thead>
              <tr><th>Nombre</th><th>Correo</th><th>Teléfono</th><th>Acciones</th></tr>
            </thead>
            <tbody>
              {clientes.map((c) => (
                <tr key={c.id}>
                  <td>{c.nombre}</td>
                  <td>{c.correo}</td>
                  <td>{c.telefono || "—"}</td>
                  <td className="acciones">
                    <a className="boton" href={"#/clientes/" + c.id + "/editar"}>Editar</a>
                    <button className="boton--peligro" onClick={() => eliminar(c)}>Eliminar</button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </section>
  );
}
