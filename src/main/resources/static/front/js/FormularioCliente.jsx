// Pantalla 2: formulario para crear o editar un cliente.
// Si recibe un "id" estamos editando; si no, estamos creando.
const CLIENTE_VACIO = { nombre: "", correo: "", telefono: "" };

// Mismas reglas que el back-end (Cliente.java), para avisar antes de enviar.
function validarCliente(datos) {
  const errores = {};
  if (!datos.nombre.trim()) errores.nombre = "El nombre es obligatorio.";
  else if (datos.nombre.length > 100) errores.nombre = "El nombre no puede superar 100 caracteres.";
  if (!datos.correo.trim()) errores.correo = "El correo es obligatorio.";
  else if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(datos.correo)) errores.correo = "El correo no tiene un formato válido.";
  if (datos.telefono && !/^\d{7,10}$/.test(datos.telefono)) errores.telefono = "El teléfono debe tener entre 7 y 10 dígitos.";
  return errores;
}

function FormularioCliente({ id }) {
  const [valores, setValores] = React.useState(CLIENTE_VACIO);
  const [errores, setErrores] = React.useState({});
  const [errorGeneral, setErrorGeneral] = React.useState("");

  // En modo edición, carga los datos actuales del cliente.
  React.useEffect(() => {
    if (!id) return setValores(CLIENTE_VACIO);
    clienteService.obtener(id)
      .then((c) => setValores({ nombre: c.nombre, correo: c.correo, telefono: c.telefono || "" }))
      .catch(() => setErrorGeneral("No se pudo cargar el cliente."));
  }, [id]);

  // Actualiza el campo que el usuario está escribiendo.
  const cambiar = (e) => setValores({ ...valores, [e.target.name]: e.target.value });

  async function guardar(evento) {
    evento.preventDefault();
    const erroresLocales = validarCliente(valores);
    setErrores(erroresLocales);
    if (Object.keys(erroresLocales).length > 0) return; // no envía si hay errores

    try {
      if (id) await clienteService.actualizar(id, valores);
      else await clienteService.crear(valores);
      window.mensajePendiente = id ? "Cliente actualizado correctamente." : "Cliente creado correctamente.";
      window.location.hash = "#/clientes"; // vuelve a la lista
    } catch (e) {
      if (e.tipo === "validacion") setErrores(e.errores);
      else setErrorGeneral("No se pudo guardar. ¿Está encendido Spring Boot?");
    }
  }

  // Campo reutilizable: etiqueta + input + mensaje de error.
  const campo = (nombre, etiqueta, tipo) => (
    <label className="campo">
      {etiqueta}
      <input name={nombre} type={tipo} value={valores[nombre]} onChange={cambiar} />
      {errores[nombre] && <span className="campo__error">{errores[nombre]}</span>}
    </label>
  );

  return (
    <section>
      <h2>{id ? "Editar cliente" : "Nuevo cliente"}</h2>
      {errorGeneral && <p className="aviso aviso--error">{errorGeneral}</p>}
      <form className="formulario" onSubmit={guardar} noValidate>
        {campo("nombre", "Nombre", "text")}
        {campo("correo", "Correo electrónico", "email")}
        {campo("telefono", "Teléfono (7 a 10 dígitos)", "tel")}
        <div className="acciones">
          <button type="submit" className="boton--principal">Guardar cliente</button>
          <a className="boton" href="#/clientes">Cancelar</a>
        </div>
      </form>
    </section>
  );
}
