# EBAC WebApp — Aplicación Web Frontend

Aplicación web desarrollada como parte de las prácticas de Frontend en EBAC, utilizando JavaScript moderno, arquitectura modular y diseño responsivo.

---

# Tabla de contenidos

- Arquitectura del proyecto
- Tecnologías utilizadas
- Características
- Estructura del proyecto
- Diseño Frontend
- Instalación
- Ejecución
- Componentes
- Responsive Design

---

# Arquitectura del proyecto

La aplicación sigue una arquitectura frontend modular:

```text
┌──────────────────────────────┐
│          HTML UI             │ ← Interfaz principal
├──────────────────────────────┤
│            CSS               │ ← Estilos y responsive
├──────────────────────────────┤
│        JavaScript            │ ← Lógica de interacción
├──────────────────────────────┤
│      DOM Manipulation        │ ← Eventos y dinámicas
├──────────────────────────────┤
│      Browser Storage         │ ← Persistencia local
└──────────────────────────────┘
```

---

# Tecnologías utilizadas

| Tecnología | Uso |
|------------|-----|
| HTML5 | Estructura |
| CSS3 | Estilos |
| JavaScript ES6 | Lógica |
| Git | Control de versiones |
| GitHub | Repositorio |

---

# Características

- Diseño responsivo
- Interfaz dinámica
- Manipulación del DOM
- Navegación moderna
- Componentes reutilizables
- Arquitectura frontend organizada

---

# Estructura del proyecto

```text
ebac-webapp/
├── index.html
├── package.json
├── src/
│   ├── assets/
│   │   ├── images/
│   │   └── icons/
│   ├── css/
│   │   ├── styles.css
│   │   └── responsive.css
│   ├── js/
│   │   ├── main.js
│   │   ├── components/
│   │   └── services/
│   └── pages/
├── public/
└── README.md
```

---

# Diseño Frontend

La aplicación fue diseñada siguiendo principios de UX/UI:

- Responsive Design
- Jerarquía visual
- Navegación intuitiva
- Espaciado consistente
- Diseño adaptable
- Optimización visual

---

# Instalación

## Clonar repositorio

```bash
git clone https://github.com/XavierSantamaria052/ebac-webapp.git
```

## Entrar al proyecto

```bash
cd ebac-webapp
```

## Instalar dependencias

```bash
npm install
```

---

# Ejecución

## Ejecutar entorno local

```bash
npm start
```

o abrir:

```bash
index.html
```

---

# Componentes

| Componente | Función |
|------------|----------|
| Navbar | Navegación |
| Cards | Contenido dinámico |
| Forms | Captura de datos |
| Footer | Información adicional |

---

# Responsive Design

La aplicación está optimizada para:

- Desktop
- Tablet
- Mobile

---

# Mejoras futuras

- Integración con APIs REST
- Autenticación
- Backend con Spring Boot
- Deploy en Vercel
- Optimización de rendimiento

---

# Autor

Xavier Santamaria
