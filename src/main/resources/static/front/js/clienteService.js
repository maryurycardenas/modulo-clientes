// Servicio de clientes: concentra TODAS las llamadas al back-end (Spring Boot).
// Las pantallas no usan fetch directamente; llaman a este objeto.
const URL_BASE = "/api/clientes";

// Convierte la respuesta HTTP en datos o en un error entendible.
async function procesarRespuesta(respuesta) {
  if (respuesta.ok) {
    return respuesta.status === 204 ? null : respuesta.json();
  }
  if (respuesta.status === 400) {
    // El back-end devuelve { campo: "mensaje" } cuando una validación falla.
    throw { tipo: "validacion", errores: await respuesta.json() };
  }
  throw new Error("Error del servidor (código " + respuesta.status + ").");
}

// Arma las opciones de una petición que envía datos (POST o PUT).
function opciones(metodo, cuerpo) {
  return {
    method: metodo,
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(cuerpo),
  };
}

const clienteService = {
  /** Consulta la lista; si llega texto, filtra por él. */
  listar: (texto = "") => fetch(URL_BASE + "?q=" + encodeURIComponent(texto)).then(procesarRespuesta),
  /** Consulta un cliente por su id. */
  obtener: (id) => fetch(URL_BASE + "/" + id).then(procesarRespuesta),
  /** Crea un cliente nuevo. */
  crear: (cliente) => fetch(URL_BASE, opciones("POST", cliente)).then(procesarRespuesta),
  /** Actualiza un cliente existente. */
  actualizar: (id, cliente) => fetch(URL_BASE + "/" + id, opciones("PUT", cliente)).then(procesarRespuesta),
  /** Elimina un cliente. */
  eliminar: (id) => fetch(URL_BASE + "/" + id, { method: "DELETE" }).then(procesarRespuesta),
};
