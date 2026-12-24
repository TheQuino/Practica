const BASE_URL = 'https://thesimpsonsapi.com/api/characters';

function obtenerEpisodiosConPromises() {
  // 1. Creamos las 3 promesas para las páginas 1, 2 y 3 (60 personajes)
  const promesasPaginas = [1, 2, 3].map((pagina) =>
    fetch(`${BASE_URL}?page=${pagina}`).then((res) => {
      if (!res.ok) throw new Error(`Error al cargar página ${pagina}`);
      return res.json();
    })
  );

  Promise.all(promesasPaginas)
    .then((paginas) => {
      // Aplanamos los resultados de las 3 páginas en un solo arreglo de 60 personajes
      const personajes = paginas.flatMap((data) => data.results ?? data);

      // 2. Por cada personaje, consultamos su endpoint individual por ID
      const promesasDetalles = personajes.map((personaje) =>
        fetch(`${BASE_URL}/${personaje.id}`).then((res) => {
          if (!res.ok) throw new Error(`Error con personaje ${personaje.id}`);
          return res.json();
        })
      );

      return Promise.all(promesasDetalles);
    })
    .then((detallesPersonajes) => {
      // 3. Extraemos el nombre del primer episodio y filtramos repetidos con Set
      const episodios = detallesPersonajes
        .map((p) => p.first_appearance_ep?.name ?? p.first_appearance_ep)
        .filter(Boolean); // Descarta null o undefined si algún personaje no tiene dato

      const episodiosUnicos = [...new Set(episodios)];

      console.log(`Total de episodios únicos: ${episodiosUnicos.length}`);
      episodiosUnicos.forEach((ep) => console.log(`- ${ep}`));
    })
    .catch((err) => {
      console.error('Ocurrió un error en la cadena de promesas:', err);
    });
}

obtenerEpisodiosConPromises();

const BASE_URL1 = 'https://thesimpsonsapi.com/api/characters';

// Función auxiliar para traer y parsear JSON limpiamente
async function fetchJSON(url) {
  const res = await fetch(url);
  if (!res.ok) {
    throw new Error(`Error HTTP ${res.status} en ${url}`);
  }
  return res.json();
}

async function obtenerEpisodiosAsync1() {
  try {
    // 1. Obtenemos las 3 páginas en paralelo
    const paginas = await Promise.all(
      [1, 2, 3].map((pagina) => fetchJSON(`${BASE_URL}?page=${pagina}`))
    );

    const personajes = paginas.flatMap((data) => data.results ?? data);

    // 2. Obtenemos el detalle de los 60 personajes en paralelo
    const detalles = await Promise.all(
      personajes.map((p) => fetchJSON(`${BASE_URL}/${p.id}`))
    );

    // 3. Extraemos nombres de episodios y quitamos repetidos
    const nombresEpisodios = detalles
      .map((p) => p.first_appearance_ep?.name ?? p.first_appearance_ep)
      .filter(Boolean);

    const episodiosUnicos = [...new Set(nombresEpisodios)];

    console.log(`Total de episodios únicos: ${episodiosUnicos.length}`);
    episodiosUnicos.forEach((ep) => console.log(`- ${ep}`));
  } catch (err) {
    console.error('Error al obtener los episodios:', err);
  }
}

obtenerEpisodiosAsync1();