# VecinApp — Aplicación Móvil Comunitaria (Huánuco)

Aplicación nativa Android desarrollada en Java bajo arquitectura **MVC** y persistencia local con **Room**, orientada al intercambio, préstamo y solicitud de objetos o servicios entre vecinos de distritos locales (Amarilis, Las Moras, Pillco Marca).

## Evidencias y Video Demostrativo

* **Carpeta en Google Drive (Video demostrativo + Plan de Avance + Bitácora):** (https://drive.google.com/drive/folders/13Ll64p9huwHE_w1fFAXmkMyiHtgpZJav?usp=sharing)
* **Documentación y capturas locales:** Disponibles en la carpeta `/evidencias` y en la raíz del repositorio (`PLAN_DE_AVANCE.docx` y `BITACORA.docx`).

## Estructura del Proyecto (MVC)
* `model/`: Entidades Room (`Publicacion`, `Solicitud`, `Mensaje`), DAOs y `VecinDatabase`.
* `view/`: Adaptadores de `RecyclerView` (`PublicacionAdapter`, `MensajeAdapter`) y layouts XML.
* `controller/`: Actividades principales (`MainActivity`, `CrearPublicacionActivity`, `DetallePublicacionActivity`, `ChatActivity`).
* `service/`: Lógica de negocio y validaciones (`PublicacionService`) cubiertas con pruebas unitarias JUnit (`PublicacionServiceTest`).