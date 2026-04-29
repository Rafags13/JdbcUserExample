# Guia Completo: Java + MySQL com Docker (do zero ao entendimento de rede)

---

# 🐳 0. Introdução: O que é Docker e Docker Compose?

## 🔹 O que é Docker?

Docker permite rodar aplicações em containers (ambientes isolados com tudo que a aplicação precisa).

## 🔹 O que é Docker Compose?

Define múltiplos containers em um único arquivo e sobe tudo com um comando.

---

# 🧱 1. Pré-requisitos

- WSL2
- Docker Desktop

---

# 🔧 1.1 Instalando o WSL

```bash
wsl --install
```

---

# 🔧 1.2 Instalando o Docker

Baixe e instale Docker Desktop:
https://www.docker.com/products/docker-desktop/

---

# 📁 2. Estrutura do Projeto

```
meu-projeto/
├── docker-compose.yml
├── .devcontainer/
│   └── devcontainer.json
├── src/
├── pom.xml
```

---

# 🐳 3. Docker Compose

```yaml
version: '3.8'

services:
  java:
    image: eclipse-temurin:17-jdk
    container_name: java_runtime
    working_dir: /app
    volumes:
      - .:/app
    command: tail -f /dev/null
    tty: true

  db:
    image: mysql:8.0
    container_name: mysql_db
    restart: always
    environment:
      MYSQL_ROOT_PASSWORD: Senhadificil123#
      MYSQL_DATABASE: app_db
    ports:
      - "3306:3306"
    volumes:
      - db_data:/var/lib/mysql

volumes:
  db_data:
```

---

# ▶️ 4. Subindo os containers

```bash
docker compose up -d
```

---

# 💻 5. Dev Containers (VS Code)

Aqui entra uma parte MUITO importante para desenvolvimento.

## 🔹 O que são Dev Containers?

Permitem abrir seu projeto diretamente dentro do container usando VS Code.

👉 Isso significa:
- Você usa o Java do container
- Não precisa instalar nada localmente
- Ambiente consistente

---

## 📄 Arquivo `.devcontainer/devcontainer.json`

```json
{
  "name": "Java 17 Container",
  "dockerComposeFile": "../docker-compose.yml",
  "service": "java",
  "workspaceFolder": "/app",
  "workspaceMount": "source=${localWorkspaceFolder},target=/app,type=bind"
}
```

---

## ▶️ Como abrir no container

No VS Code:

```
Ctrl + Shift + P → Dev Containers: Reopen in Container
```

---

## 🎯 Resultado

- VS Code roda dentro do container
- Terminal usa Linux do container
- Java = versão do container

---

# 💻 6. Acessando manualmente (opcional)

```bash
docker exec -it java_runtime bash
```

---

# 🧠 7. Problema do localhost

```java
jdbc:mysql://localhost:3306/app_db
```

Erro:
```
Communications link failure
```

---

## 🤔 Por quê?

Containers são isolados.

| Host | Significado |
|------|------------|
| localhost | próprio container |
| db | container MySQL |

---

# 🌐 8. Rede do Docker

Cada serviço vira um hostname:

- java
- db

---

# ✅ 9. Conexão correta

```java
jdbc:mysql://db:3306/app_db
```

---

# 🔄 10. Dentro vs Fora

| Origem | Host |
|--------|------|
| Container | db |
| Máquina | localhost |

---

# 🧠 Regra final

> Sempre use o nome do serviço dentro de containers
