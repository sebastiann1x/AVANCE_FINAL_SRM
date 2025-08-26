Estructura del proyecto


Las clases de este paquete representan los elementos que se guardan en la base de datos y sus atributos, 
por lo tanto van a notar que cada una de las clases tiene muy poca lógica o casi nada, ya que lo único para lo que sirven estas clases es
para poder ubicar la información que obtenemos de la base de datos y poder usarla en el programa. Normalmente en un programa si quisiéramos actualizar un usuario,
consultaríamos la base de datos por ese usuario y si existe, lo reconstruiríamos extrayendo cada uno de los atributos de Usuario de la base de datos y colocándolos una nueva instancia del modelo usuario en Java,
después actualizaríamos el objeto en java, y volveríamos a guardarlo en la base de datos con las actualizaciones hechas.

Las clases en este paquete representan las clases que interactúan con cada una de las tablas de la base de datos
o los registros en general. Por ejemplo, UsuarioRepository se encarga del CRUD de Usuarios, en otras palabras,
de Crear, Leer, Actualizar y borrar Usuarios. Sin embargo, aquí solo implementamos las funciones básicas, es decir, si vamos a crear un nuevo usuario, el repositorio contendría la lógica
para insertarlo en la base de datos, pero todo lo que son las verificaciones de que el nombre de usuario no esté repetido y cosas como esas, se verifican en las clases Servicios. 
Vean la siguiente sección para entender


Las clases servicios llaman a los métodos de la clase Repositorio para interactuar con la base de datos, es decir, siempre es la 
clase repositorio la que tiene el contacto directo con la base de datos, pero la clase servicio implementa la lógica de negocio.
Por ejemplo, si los nombres de usuario tienen que tener un largo en específico, o si hay que checkear el formato de la cédula, etc. 
todo esto iría en esta capa.


Esto si es muy relativo y depende de cada quien. Bueno, forma en la que se organizan los archivos en general es subjetiva, las secciones anteriores son como un estándar.
En Util se puede agregar todas aquellas clases que nos proporcionan herramientas que necesitemos pero que no forman parte de las otras categorías,
en este caso tenemos la clase que crea la conexión a la base de datos aquí. Por lo cual, todos los repositories tienen que usar esta clase para establecer una conexión con la base de datos.
El cómo nos conectemos a la base de datos va a depender de si estamos usando un archivo o un motor de base de datos.
