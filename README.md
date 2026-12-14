# GlicoHouse

Back end of an e-commerce REST API for insulin products, written in Java 21 with Spring Boot.

## Features

- Login with JWT (tokens expire after 30 minutes). Two roles: `ADMINISTRADOR` (admin) and `USUARIO` (customer). Only an admin can create another admin.
- Password reset by e-mail, using a token sent to the user.
- Products: create (admin only), list with pagination, get by id, search by name. Each product has an active flag and a stock quantity; inactive products cannot be added to a cart.
- Cart: add and remove items. Checkout lowers the stock and saves the purchase.
- Admin reports: best sellers, low stock, customers who bought the most, total sales and profit.
- Pagination, input validation and global exception handling.

## Stack

Java 21, Spring Boot 3.4 (Web, Data JPA, Security, Validation, Mail), JWT (jjwt), MySQL, Lombok, Maven.

## API

| Path | What it does |
|---|---|
| `POST /api/auth` | Sign in, returns a JWT |
| `/api/usuario` | `POST` registers a customer, `POST /admin` creates an admin, `GET` lists (admin), `GET /{id}` |
| `/api/senha` | `POST /solicitar` asks for a reset token, `POST /redefinir` sets the new password |
| `/api/produto` | `POST` creates (admin), `GET` lists, `GET /{id}`, `GET /nome/{nome}` |
| `/api/carrinho` | `POST` adds an item, `DELETE /remover/{produtoId}`, `POST /finalizar` |
| `/api/relatorio` | `totalvendaselucro`, `produtobaixoestoque/{quantidade}`, `produtosmaisvendidos`, `clientesquemaiscompraram` |

## How to run

You need Java 21, Maven and MySQL.

1. Create a MySQL database named `ecommerce` (`localhost:3306`). Tables are created on start (`ddl-auto=update`).
2. Set these environment variables (see `Ecommerce-main/.env.example`). Never commit real values.
   - `JWT_SECRET`: key that signs the tokens, a long random string (required).
   - `DB_PASSWORD`: your MySQL password (required). `DB_USERNAME` defaults to `root`.
   - `MAIL_USERNAME` and `MAIL_PASSWORD`: the Gmail SMTP account that sends password-reset e-mails.
3. From the `Ecommerce-main` folder, run:

```bash
mvn spring-boot:run
```

The API listens on http://localhost:4040.

## Structure

The project is inside `Ecommerce-main/`, package `br.com.glicoHouse`: 6 controllers, services, repositories, entities, DTOs, JWT security classes and exception handling, in 47 Java files, plus one test class.

## Author

Gabriel Henrique Gemelli. [LinkedIn](https://www.linkedin.com/in/gabriel-henrique-gemelli)
