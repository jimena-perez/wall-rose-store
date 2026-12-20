# Wall Rose Store

Java desktop application for managing a small store's customers, products, and purchase orders. The interface is in Spanish.

## Features

- Register customers and products
- Create purchase orders for registered customers
- Check and update stock when an order is created
- Save data to local text files

## Tech stack

Java · Swing

## Getting started

Requires JDK 8 or later.

```bash
git clone https://github.com/jimena-perez/wall-rose-store.git
cd wall-rose-store/TIENDA_WALL_ROSE

javac -encoding UTF-8 -d out -sourcepath src src/VentanaPrincipal.java
java -cp out VentanaPrincipal
```

Run it from the inner `TIENDA_WALL_ROSE` folder so the app can find its data files. All customer data in this repository is fictional.
