---
title: Módulo predeterminado
language_tabs:
  - shell: Shell
  - http: HTTP
  - javascript: JavaScript
  - ruby: Ruby
  - python: Python
  - php: PHP
  - java: Java
  - go: Go
toc_footers: []
includes: []
search: true
code_clipboard: true
highlight_theme: darkula
headingLevel: 2
generator: "@tarslib/widdershins v4.0.30"

---

# Módulo predeterminado

Base URLs:

# Authentication

# Default

## GET Get Lista Mascotas

GET /mascotas

> Response Examples

> 200 Response

```json
[
  {
    "id": 1,
    "nombre": "Tino",
    "especie": "Perro",
    "fechaNacimiento": "2022-01-10",
    "propietario": "Alessia"
  },
  {
    "id": 2,
    "nombre": "Oliva",
    "especie": "Gata",
    "fechaNacimiento": "2019-05-20",
    "propietario": "Ariana"
  },
  {
    "id": 3,
    "nombre": "Zeus",
    "especie": "Perro",
    "fechaNacimiento": "2021-11-01",
    "propietario": "Jordan"
  }
]
```

### Responses

|HTTP Status Code |Meaning|Description|Data schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### Responses Data Schema

## POST Post Crear

POST /mascotas

> Body Parameters

```json
{
  "id": 5,
  "nombre": "Bongo",
  "especie": "Perro",
  "fechaNacimiento": "2023-01-10",
  "propietario": "Carlos"
}
```

### Params

|Name|Location|Type|Required|Description|
|---|---|---|---|---|
|body|body|object| yes |none|

> Response Examples

> 200 Response

```json
{
  "id": 5,
  "nombre": "Bongo",
  "especie": "Perro",
  "fechaNacimiento": "2023-01-10",
  "propietario": "Carlos"
}
```

### Responses

|HTTP Status Code |Meaning|Description|Data schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### Responses Data Schema

## GET Get Buscar por ID

GET /mascotas/2

> Response Examples

> 200 Response

```json
{
  "id": 2,
  "nombre": "Oliva",
  "especie": "Gata",
  "fechaNacimiento": "2019-05-20",
  "propietario": "Ariana"
}
```

### Responses

|HTTP Status Code |Meaning|Description|Data schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### Responses Data Schema

## GET Get Lista menores

GET /mascotas/menores

### Params

|Name|Location|Type|Required|Description|
|---|---|---|---|---|
|edad|query|string| no |none|

> Response Examples

> 200 Response

```json
[
  {
    "id": 1,
    "nombre": "Tino",
    "especie": "Perro",
    "fechaNacimiento": "2022-01-10",
    "propietario": "Alessia"
  },
  {
    "id": 3,
    "nombre": "Zeus",
    "especie": "Perro",
    "fechaNacimiento": "2021-11-01",
    "propietario": "Jordan"
  }
]
```

### Responses

|HTTP Status Code |Meaning|Description|Data schema|
|---|---|---|---|
|200|[OK](https://tools.ietf.org/html/rfc7231#section-6.3.1)|none|Inline|

### Responses Data Schema

# Data Schema

