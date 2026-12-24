async function pesosToUSD(montoARS)
{
  try {
    const respuesta = await fetch('https://dolarapi.com/v1/dolares/oficial');
    
    if (!respuesta.ok) 
    {
      throw new Error(`Error HTTP: ${respuesta.status}`);
    }

    const datos = await respuesta.json();
    // Usamos 'venta' que es el valor al que se adquiere el dólar
    const equivalencia = montoARS / datos.venta;

    return Number(equivalencia.toFixed(2));
  } catch (error) 
  {
    console.error('No se pudo obtener la cotización oficial:', error);
  }
}

// Ejemplo de uso:
pesosToUSD(6000).then((usd) => console.log(`Equivale a: ${usd} USD`));