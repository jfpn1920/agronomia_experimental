<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=260&section=header&text=Agronomia%20experimental&desc=Bienvenidos%20usuarios%20a%20mi%20proyecto&fontSize=43&fontColor=ffffff&descSize=18&fontAlignY=38&descAlignY=58&animation=fadeIn"/>

<p align="justify">Este proyecto, llamado <b>agronomía experimental</b>, fue desarrollado en <b>java</b> como un ejercicio práctico para fortalecer la lógica de programación mediante la creación de un sistema de gestión de experimentos agrícolas desde la consola. El programa cuenta con un menú principal de siete opciones que permite <b>registrar, editar, listar, buscar, eliminar y mostrar los resultados</b> de los experimentos almacenados. Cada experimento guarda datos como el nombre, el cultivo, la variedad, el tratamiento aplicado, el tipo de suelo, el área experimental, la cantidad de plantas, la duración, el rendimiento obtenido y el estado, utilizando arreglos con una capacidad máxima de <b>10 experimentos durante la ejecución</b>. Durante su desarrollo se aplicaron conceptos fundamentales de programación, como variables, arreglos, estructuras condicionales, ciclos repetitivos y estructuras de selección, además de procesos para buscar, modificar, eliminar y calcular estadísticas sobre los registros. Este proyecto permite poner en práctica los conocimientos adquiridos en java y sirve como base para desarrollar sistemas de gestión más avanzados utilizando clases, colecciones y otras tecnologías.</p>

<h2 align="center">⚙️ Funcionamiento del menú principal</h2>

### ➕ Registrar experimento

<p align="justify">La opción <b>1) registrar experimento</b> permite agregar un nuevo experimento al sistema. Antes de realizar el registro, el programa comprueba que haya espacio disponible mediante la condición <b>total &gt;= experimentos.length</b>. Si el arreglo está lleno, muestra el mensaje <b>"No hay espacio para registrar mas experimentos."</b> y regresa al menú. Si existe espacio, genera automáticamente el <b>id</b> del experimento (<b>total + 1</b>), lo muestra en pantalla y solicita el <b>nombre, cultivo, variedad, tratamiento, tipo de suelo, área, cantidad de plantas, duración, rendimiento y estado</b>. Los datos se almacenan en la posición <b>total</b> de sus respectivos arreglos. Después de leer los valores numéricos, el programa usa <b>entrada.nextLine()</b> para limpiar el salto de línea pendiente en el buffer. Finalmente, muestra el mensaje <b>"Experimento registrado correctamente."</b> y aumenta la variable <b>total</b> en uno.</p>

### ✏️ Editar experimento

<p align="justify">La opción <b>2) editar experimento</b> permite modificar la información de un experimento registrado. Primero, el programa comprueba si existen experimentos almacenados mediante la variable <b>total</b>. Si no hay registros, muestra el mensaje <b>"No existen experimentos registrados."</b>. En caso contrario, presenta una lista con todos los datos de cada experimento y solicita el ID del que se desea editar. Después, comprueba que el ID esté dentro del rango permitido mediante la condición <b>idBuscar &gt;= 1 y idBuscar &lt;= total</b>. Si la selección es válida, calcula la posición (<b>idBuscar - 1</b>) y solicita nuevamente los diez datos del experimento, sobrescribiendo los valores de los arreglos correspondientes. Finalmente, presenta el mensaje <b>"Experimento actualizado correctamente."</b>. Si el ID no corresponde a un experimento registrado, informa <b>"ID no encontrada."</b>.</p>

### 📋 Listar experimentos

<p align="justify">La opción <b>3) listar experimentos</b> permite visualizar todos los experimentos registrados actualmente. Antes de mostrar la información, el programa comprueba si la variable <b>total</b> es igual a cero. Si no existen registros, presenta el mensaje <b>"No existen experimentos registrados."</b>. Si hay experimentos disponibles, utiliza un ciclo <b>for</b> para recorrer los arreglos desde la posición 0 hasta <b>total - 1</b>. Durante el recorrido, muestra en una sola línea el ID, el experimento, el cultivo, la variedad, el tratamiento, el suelo, el área, las plantas, la duración, el rendimiento y el estado de cada registro. Esta función facilita consultar los datos existentes sin necesidad de buscar cada experimento individualmente.</p>

### 🔎 Buscar experimento

<p align="justify">La opción <b>4) buscar experimento</b> permite localizar un experimento mediante su ID. Primero, el programa comprueba si existen experimentos registrados. Si no los hay, muestra el mensaje <b>"No existen experimentos registrados."</b>. En caso contrario, solicita el ID que se desea buscar y verifica que esté dentro del rango válido (<b>idBusqueda &gt;= 1 y idBusqueda &lt;= total</b>). Si el ID es válido, calcula la posición correspondiente (<b>idBusqueda - 1</b>) y muestra los datos completos del experimento encontrado. Si el ID está fuera del rango, presenta el mensaje <b>"ID no encontrada."</b>. La búsqueda accede directamente a la posición del arreglo, por lo que no necesita recorrerlo completo.</p>

### 🗑️ Eliminar experimento

<p align="justify">La opción <b>5) eliminar experimento</b> permite eliminar un experimento registrado mediante su ID. Antes de comenzar, el programa comprueba que existan experimentos almacenados. Si no hay registros, muestra el mensaje <b>"No existen experimentos registrados."</b>. Si hay datos disponibles, presenta la lista completa de experimentos y solicita el ID del que se desea eliminar. Después, verifica que la selección esté dentro del rango válido. Si el experimento existe, utiliza un ciclo <b>for</b> que comienza en la posición seleccionada y llega hasta <b>total - 2</b>, copiando en cada repetición los datos de la posición siguiente sobre la actual en los diez arreglos. De esta manera se mantienen los arreglos paralelos sincronizados y sin espacios vacíos. Posteriormente, disminuye la variable <b>total</b> en uno y muestra el mensaje <b>"Experimento eliminado correctamente."</b>. Si el ID no corresponde a un experimento registrado, informa <b>"ID no encontrada."</b>.</p>

### 📊 Mostrar resultados

<p align="justify">La opción <b>6) mostrar resultados</b> calcula y presenta un resumen estadístico de todos los experimentos registrados. Primero, el programa comprueba si existen registros; si no los hay, muestra el mensaje <b>"No existen experimentos registrados."</b>. En caso contrario, inicializa los acumuladores y recorre los arreglos con un ciclo <b>for</b>, sumando las <b>plantas totales</b>, el <b>área total</b> y el <b>rendimiento total</b>. Durante el mismo recorrido, compara cada rendimiento para identificar el <b>mayor</b> y el <b>menor</b>, guardando también su posición para poder mostrar el nombre del experimento correspondiente. Además, cuenta los experimentos según su estado usando <b>equalsIgnoreCase</b>: <b>"En prueba"</b>, <b>"Finalizado"</b> u otros estados. Al terminar el ciclo, calcula el promedio de rendimiento dividiendo el rendimiento total entre <b>total</b> y presenta el resumen completo en pantalla.</p>

### 🚪 Salir del menú principal

<p align="justify">La opción <b>7) salir</b> finaliza la ejecución del programa y muestra el mensaje <b>"Gracias por utilizar Agronomia Experimental."</b>. El menú principal se encuentra dentro de una estructura repetitiva <b>do ... while</b>, cuya condición es <b>opcion != 7</b>. De esta forma, el programa se mantiene en funcionamiento mientras el usuario realiza operaciones y termina únicamente cuando selecciona la opción de salida. Al finalizar el ciclo, el programa cierra el objeto <b>Scanner</b> con <b>entrada.close()</b>.</p>

<h2 align="center">🧠 Temas aplicados en el proyecto</h2>

### 📦 Variables

<p align="justify">En este proyecto se utilizan variables para guardar la opción seleccionada en el menú, controlar la cantidad de experimentos registrados, recorrer los arreglos, seleccionar los experimentos que se desean editar, buscar o eliminar, y almacenar los valores calculados en el resumen de resultados. Cada variable cumple una función específica dentro de las operaciones de gestión de experimentos.</p>

🔢 **opcion:** Almacena la opción seleccionada por el usuario en el menú principal.

📊 **total:** Almacena la cantidad actual de experimentos registrados.

🆔 **id:** Almacena el identificador automático asignado al registrar un experimento.

🔍 **idBuscar, idBusqueda, idEliminar:** Almacenan el ID introducido por el usuario para editar, buscar o eliminar un experimento.

📍 **posicion:** Almacena la posición real del experimento dentro de los arreglos (ID - 1).

🔄 **i:** Funciona como contador en los ciclos **for** para recorrer los arreglos y desplazar los datos.

🌱 **plantasTotales, areaTotal, rendimientoTotal:** Acumuladores utilizados para calcular los totales del resumen.

🏆 **mayorRendimiento, menorRendimiento:** Guardan el rendimiento más alto y el más bajo encontrados.

📌 **posicionMayor, posicionMenor:** Guardan la posición de los experimentos con mayor y menor rendimiento.

✅ **enPrueba, finalizados, otrosEstados:** Contadores que clasifican los experimentos según su estado.

📈 **promedioRendimiento:** Almacena el promedio de rendimiento de todos los experimentos.

### 🗃️ Arreglos

<p align="justify">En este proyecto se utilizan diez arreglos paralelos relacionados con los datos de cada experimento. Cada arreglo tiene una capacidad de <b>10 posiciones</b> y utiliza el mismo índice para representar la información correspondiente a un mismo experimento. Por ejemplo, los datos de un experimento almacenado en la posición <b>0</b> se encuentran distribuidos entre <b>experimentos[0], cultivos[0], variedades[0], tratamientos[0], tiposSuelo[0], areas[0], cantidadesPlantas[0], duraciones[0], rendimientos[0] y estados[0]</b>. Esta organización permite recorrer, buscar, modificar, mostrar y eliminar los experimentos de manera ordenada.</p>

📝 **experimentos[10]:** Almacena los nombres de los experimentos.

🌾 **cultivos[10]:** Almacena el cultivo utilizado en cada experimento.

🌿 **variedades[10]:** Almacena la variedad del cultivo.

🧪 **tratamientos[10]:** Almacena el tratamiento aplicado.

🟤 **tiposSuelo[10]:** Almacena el tipo de suelo utilizado.

📐 **areas[10]:** Almacena el área experimental en hectáreas.

🌱 **cantidadesPlantas[10]:** Almacena la cantidad de plantas utilizadas.

⏳ **duraciones[10]:** Almacena la duración del experimento en días.

📈 **rendimientos[10]:** Almacena el rendimiento obtenido en toneladas por hectárea.

🏷️ **estados[10]:** Almacena el estado actual del experimento.

### 🔀 Estructuras condicionales

<p align="justify">En este proyecto se utilizan las estructuras <b>if</b>, <b>else if</b> y <b>else</b> para comprobar si existe espacio antes de registrar un experimento, verificar si existen registros antes de realizar determinadas operaciones, validar el ID seleccionado para editar, buscar o eliminar, comparar los rendimientos para encontrar el mayor y el menor, y clasificar los experimentos según su estado. Estas condiciones permiten que el programa responda de manera diferente según el contenido de los arreglos y el resultado de cada operación.</p>

### 🔄 Estructuras repetitivas

<p align="justify">En este proyecto se utilizan los ciclos <b>for</b> y <b>do ... while</b>. Los ciclos <b>for</b> permiten recorrer los arreglos para mostrar los experimentos, calcular las estadísticas del resumen y, durante la eliminación, desplazar los datos de los experimentos posteriores una posición hacia atrás. Por otro lado, el ciclo <b>do ... while</b> mantiene activo el menú principal para que el usuario pueda ejecutar diferentes operaciones antes de salir del programa.</p>

### 🎯 Estructura switch

<p align="justify">El programa evalúa el valor almacenado en la variable <b>opcion</b> mediante la estructura <b>switch</b> y ejecuta el bloque de instrucciones correspondiente. Cada <b>case</b> representa una operación específica del sistema: <b>registrar, editar, listar, buscar, eliminar, mostrar resultados o salir</b>. También se utiliza el bloque <b>default</b> para mostrar el mensaje <b>"Opcion no valida."</b> cuando el valor introducido no coincide con ninguna de las opciones definidas.</p>

### 🔢 Dimensionamiento de arreglos

<p align="justify">El programa utiliza la instrucción <b>new</b> para establecer la capacidad de los arreglos que almacenan la información de los experimentos, por ejemplo <b>new String[10]</b> o <b>new double[10]</b>. Se definieron <b>10 posiciones</b> para cada arreglo, lo que permite administrar hasta 10 experimentos durante la ejecución. La cantidad de posiciones ocupadas se controla mediante la variable <b>total</b>, por lo que las operaciones recorren únicamente los registros comprendidos entre la posición 0 y <b>total - 1</b>.</p>

### 🔄 Reorganización de registros

<p align="justify">Cuando se selecciona un experimento para eliminarlo, el programa utiliza un ciclo <b>for</b> que comienza en la posición seleccionada y llega hasta <b>total - 2</b>. En cada repetición, los datos de la posición siguiente se copian sobre la posición actual en los diez arreglos. Después, la variable <b>total</b> disminuye en uno, de modo que la última posición deja de considerarse parte de los registros activos y queda disponible para ser sobrescrita en un nuevo registro. De esta manera, los experimentos posteriores ocupan las posiciones libres sin dejar espacios vacíos entre los registros activos.</p>

### 🧮 Acumuladores, contadores y comparaciones

<p align="justify">En la opción de resultados se utilizan operadores de asignación compuesta como <b>+=</b> y <b>++</b> para acumular las plantas, el área y el rendimiento, y para contar los experimentos según su estado. También se emplean comparaciones con <b>&gt;</b> y <b>&lt;</b> para encontrar el mayor y el menor rendimiento, y el método <b>equalsIgnoreCase</b> para comparar los estados sin distinguir entre mayúsculas y minúsculas.</p>

<h2 align="center">¿Cómo se implementaron las operaciones crud en el proyecto?</h2>

<p align="justify">Las operaciones <b>crud</b> se implementaron mediante las opciones del menú principal, permitiendo administrar los experimentos registrados. La operación <b>crear</b> corresponde a <b>registrar experimento</b>, donde se introducen los datos de un nuevo experimento; <b>leer</b> se realiza mediante las opciones <b>listar experimentos, buscar experimento y mostrar resultados</b>; <b>actualizar</b> corresponde a <b>editar experimento</b>, donde se modifican los datos de un experimento registrado; y <b>eliminar</b> se realiza mediante la opción <b>eliminar experimento</b>. Estas operaciones utilizan variables, arreglos, condicionales y ciclos para gestionar la información almacenada temporalmente durante la ejecución del programa.</p>

<h2 align="center">Diagrama de flujo del proyecto</h2>

<img src="./agronomia_experimental.png" alt="diagrama de flujo de agronomía experimental" width="100%">

<h2 align="center">🛡️ Validaciones del programa</h2>

### 📭 No existen experimentos registrados

<p align="justify">Esta validación se utiliza en las opciones de <b>editar, listar, buscar, eliminar y mostrar resultados</b>. El programa comprueba si la variable <b>total</b> es igual a <b>0</b> y, si no existen experimentos registrados, muestra el mensaje <b>"No existen experimentos registrados."</b>. Esta comprobación evita continuar con las operaciones que necesitan información almacenada cuando el sistema está vacío. En el caso de los resultados, además evita acceder a la posición 0 de los arreglos cuando no hay datos.</p>

### ⚠️ Sin espacio para registrar

<p align="justify">Esta validación se utiliza durante el registro de nuevos experimentos para controlar la capacidad máxima de los arreglos. El programa comprueba si <b>total &gt;= experimentos.length</b> antes de permitir agregar un nuevo registro. Si el arreglo está lleno, muestra el mensaje <b>"No hay espacio para registrar mas experimentos."</b> y regresa al menú, impidiendo registrar más experimentos mientras se mantenga la capacidad máxima.</p>

### ❌ ID no encontrada

<p align="justify">Esta validación se utiliza en las opciones de editar, buscar y eliminar. El programa comprueba que el ID introducido sea mayor o igual a <b>1</b> y menor o igual al valor de <b>total</b>. Si la selección está fuera de ese rango, muestra el mensaje <b>"ID no encontrada."</b>. Esta validación evita modificar, consultar o eliminar posiciones que no corresponden a experimentos registrados.</p>

### ⚠️ Opción inválida

<p align="justify">La estructura <b>switch</b> incluye el bloque <b>default</b>, que muestra el mensaje <b>"Opcion no valida."</b> cuando el usuario introduce un número que no corresponde a ninguna de las opciones definidas en el menú. Como la condición de salida del ciclo es <b>opcion != 7</b>, el menú se vuelve a mostrar y el usuario puede elegir una opción correcta.</p>

<h2 align="center">🔧 Aspectos a mejorar</h2>

<p align="justify">Aunque el programa cumple con todas las operaciones planteadas, se identificaron algunos puntos que pueden mejorarse en futuras versiones. Primero, el ID de cada experimento se calcula a partir de su posición (<b>posición + 1</b>), por lo que al eliminar un experimento los IDs de los siguientes se recorren una posición. Segundo, el programa no valida el tipo de dato ingresado, por lo que si el usuario escribe letras donde se espera un número, se produce una <b>InputMismatchException</b> y la ejecución se detiene. Tercero, la línea que imprime los datos de un experimento se repite en varias opciones y podría moverse a un método reutilizable. Finalmente, el programa podría reorganizarse en métodos y en una clase <b>Experimento</b>, utilizando colecciones como <b>ArrayList</b> para eliminar el límite fijo de 10 registros.</p>

<h2 align="center">🎯 Objetivo del proyecto</h2>

<p align="justify">El objetivo principal de este proyecto es fortalecer la <b>lógica de programación</b> mediante el desarrollo de un sistema de gestión de experimentos agrícolas en <b>java</b>. A través de su construcción se busca aplicar los conocimientos adquiridos sobre variables, arreglos, estructuras condicionales, ciclos repetitivos y estructuras de selección, integrándolos para resolver un problema de manera organizada. Además, el proyecto permite comprender cómo registrar, consultar, modificar, eliminar y analizar información en una aplicación de consola, estableciendo una base para desarrollar sistemas de gestión más completos con otros lenguajes y tecnologías.</p>

<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=110&section=footer&text=%C2%A9%202026%20%7C%20L%C3%B3gica%20de%20programaci%C3%B3n%20hecha%20en%20java%20%7C%20agronomia%20experimental&fontSize=14&fontColor=FFFFFF&fontAlignY=87.5"/>