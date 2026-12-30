# Project Name

## Table of Contents

- [Technology Stack](#technology-stack)
- [Setup and Usage](#setup-and-usage)
    - [Prerequisites](#prerequisites)
    - [Installation](#installation)
    - [Running the Application](#running-the-application)

---

## Technology Stack

This project is built using the following technologies:

- **Backend:** Spring Boot
- **Database:** PostgreSQL
- **Containerization:** Docker & Docker Compose
- **Frontend Styling:** TailwindCSS
- **Dynamic UI:** Thymeleaf, htmx
- **Video Player:** video.js

---

## Setup and Usage

### Prerequisites

- [Docker](https://www.docker.com/get-started)
- [Docker Compose](https://docs.docker.com/compose/install/)
- Git

### Installation

1. Clone the repository:

```
git clone https://github.com/laxlite/LiveTorrentWeb.git
cd LiveTorrentWeb
```

2. Create database credentials:

```
mkdir -p secrets
```

   Add the following files:

- `secrets/db_name.txt` — Database name
- `secrets/db_user.txt` — Database username
- `secrets/db_password.txt` — Database password

   Example:
```
echo "myapp_db" > secrets/db_name.txt
echo "myapp_user" > secrets/db_user.txt
echo "secure_password" > secrets/db_password.txt
```

### Running the Application

Start all services:
```
docker compose up -d
```

To view logs:
```
docker compose logs -f
```
To stop the application:
```
docker compose down
```
Access the application at `http://localhost:8080`