# DS.2E1--Ejercicio-6-Gestor-de-Temas-y-Apariencia-Visual

#### **Explicación y Razonamiento de la Solución (para documentar):**

&gt; **Razonamiento:** Para sincronizar la apariencia visual (tema Claro/Oscuro) en todas las vistas de la interfaz gráfica sin fragmentación de datos, se diseñó la clase `GestorTemas` bajo el patrón **Singleton**.

* **Acceso Centralizado (** **getInstancia()** **):** Proporciona un único punto de lectura y modificación del estado visual para todas las ventanas de la aplicación.
* **Constructor Privado y Holder Estático:** Garantiza la existencia de una única copia en memoria con instanciación controlada.
* **Gestión de Paletas (** **cambiarTema()** **,** **obtenerColores()** **):** Controla las modificaciones del estado a través de métodos sincronizados y entrega la configuración de colores mediante mapas inmutables (`Map.of`), previniendo que vistas individuales alteren las propiedades de diseño de la aplicación.

* <img width="1280" height="292" alt="captura" src="https://github.com/user-attachments/assets/7091348e-2a98-4e58-8e5d-eb993f530af4" />
