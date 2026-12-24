const estudiantes = [
  { nombre: "Ana", notas: [8, 7, 9, 8, 12] },
  { nombre: "Luis", notas: [6, 5, 7] },
  { nombre: "María", notas: [10, 9, 10] }
];

// 1. Arrow function para calcular el promedio
const calcularPromedio = (notas) => 
{
  if (notas.length === 0)
    {
        return 0;
    }
  let suma = 0;
  for (const nota of notas) 
    {
    suma += nota;
  }
  return suma / notas.length;
};

// 2. Generar el arreglo promediosEstudiantes
const promediosEstudiantes = [];
for (const estudiante of estudiantes) 
{
  promediosEstudiantes.push({ nombre: estudiante.nombre, promedio: calcularPromedio(estudiante.notas)});
}

// 3. Ordenar de mayor a menor y mostrar en consola
promediosEstudiantes.sort((a, b) => b.promedio - a.promedio);

for (const est of promediosEstudiantes) 
{
  console.log(`${est.nombre}: ${est.promedio.toFixed(2)}`);
}

//Parte 4
/*
// 1. Arrow function con reduce
const calcularPromedio = (notas) =>
  notas.length === 0 ? 0 : notas.reduce((acc, nota) => acc + nota, 0) / notas.length;

// 2. Nuevo arreglo con map
const promediosEstudiantes = estudiantes.map((estudiante) => ({
  nombre: estudiante.nombre,
  promedio: calcularPromedio(estudiante.notas)
}));

// 3. Ordenamiento de mayor a menor e impresión sin bucles
[...promediosEstudiantes]
  .sort((a, b) => b.promedio - a.promedio)
  .forEach((est) => console.log(`${est.nombre}: ${est.promedio.toFixed(2)}`));
*/