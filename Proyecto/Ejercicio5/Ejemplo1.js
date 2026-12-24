import * as readline from 'node:readline/promises'; // Importamos el módulo readline/promises para poder usar promesas con readline
import { stdin as input, stdout as output } from 'node:process'; // Importamos stdin y stdout del módulo process para poder usarlos como entrada y salida en readline

const rl = readline.createInterface({ input, output }); // Creamos una interfaz de readline usando stdin y stdout

async function contarVocales() 
{
  const texto = await rl.question('Ingresá un texto: ');

  rl.close();

  const conteo = { A: 0, E: 0, I: 0, O: 0, U: 0 };

  for (const letra of texto.toUpperCase()) 
  {
    if (letra in conteo) 
    {
      conteo[letra]++;
    }
  }

  console.log(conteo);
}

contarVocales();