# BDJ Woodworking Storefront

Custom e-commerce web application for a small-batch woodworking shop in **Corinth, NY**, built remotely with Java and Spring Boot.

## Architecture

- **Backend:** Java 21, Spring Boot (Spring Web, Spring Data JPA, Spring Security)
- **UI:** Thymeleaf, custom CSS, vanilla JavaScript
- **Database:** PostgreSQL (`Long` integer cents, UTC `Instant`)
- **Media:** Cloudinary (`secure_url` stored in PostgreSQL)
- **Payments:** Stripe Checkout + signed webhooks

## Features

- [ ] Catalog backed by PostgreSQL with startup seed data
- [ ] Sold gallery (`Sold` badge, purchase disabled) + wood-type filtering + detail pages
- [ ] Role-gated `/admin` portal (`ROLE_ADMIN`) with Cloudinary photo uploads
- [ ] Session cart, `OrderItem` records, and `America/New_York` discount cutoffs
- [ ] Guest Stripe Checkout with flat parcel shipping or `$0` Corinth, NY pickup
- [ ] Atomic stock decrement on verified webhooks to prevent one-of-one oversells
- [ ] Optional accounts (orders matched by email) and pickup/parcel confirmation emails
- [ ] Care, wood-movement, lead-time, returns, and custom-order inquiry pages

## Solo Agile Workflow

Tracked on the BDJ Woodworking Project Board (GitHub Projects).

- **Cadence:** Six 1-week iterations (`Sprint 1`–`Sprint 6`)
- **Columns:** `Backlog` -> `In Progress` (WIP limit: 2) -> `Done`
- **Branching:** Squash-merge PRs with `Closes #<issue>`
- **Definition of Done:** Backend works, desktop and phone layouts hold up, no secrets or street addresses committed, merged to `main`

## Local Setup

```sql
CREATE DATABASE bdj_woodworking;
CREATE USER bdj_user WITH PASSWORD 'your_password';
GRANT ALL PRIVILEGES ON DATABASE bdj_woodworking TO bdj_user;
GRANT ALL ON SCHEMA public TO bdj_user;
```

```powershell
\$env:SPRING_DATASOURCE_URL="jdbc:postgresql://localhost:5432/bdj_woodworking"
\$env:SPRING_DATASOURCE_USERNAME="bdj_user"
\$env:SPRING_DATASOURCE_PASSWORD="your_password"
\$env:SHOP_PICKUP_LABEL="Corinth, NY"
.\mvnw.cmd spring-boot:run
```

Open `http://localhost:8080`.
