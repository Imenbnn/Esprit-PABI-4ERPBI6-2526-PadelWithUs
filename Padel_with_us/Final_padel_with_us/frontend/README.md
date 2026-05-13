# Padel With Us — Application complète

Application **React + Vite** (frontend) connectée à une base **MySQL** via un mini-backend **PHP** servi par **XAMPP**.

## 📦 Contenu du dossier

```
padel-with-us/
├── src/                    # Frontend React (Vite + TS + Tailwind)
├── backend-php/            # Backend PHP (connexion MySQL + endpoints API)
│   ├── config.php          # Configuration de la base
│   ├── index.php           # Page de test
│   └── api/
│       ├── equipement.php
│       ├── budget.php
│       └── sponsors.php
├── bdd_padel.sql           # Dump de la base à importer dans phpMyAdmin
└── README.md
```

---

## 🔧 Prérequis

- **XAMPP** (Apache + MySQL + PHP) — https://www.apachefriends.org/
- **Node.js 18+** ou **Bun** — https://bun.sh/
- Un navigateur moderne

---

## 🚀 Installation pas à pas

### 1️⃣ Lancer XAMPP

Ouvre **XAMPP Control Panel** et démarre :
- ✅ **Apache**
- ✅ **MySQL**

### 2️⃣ Importer la base de données

1. Ouvre http://localhost/phpmyadmin
2. Clique sur **Nouvelle base de données** → nom : `bdd_padel` → Crée
3. Sélectionne `bdd_padel` → onglet **Importer**
4. Choisis le fichier `bdd_padel.sql` (à la racine du projet) → **Exécuter**

### 3️⃣ Placer le backend PHP dans htdocs

Copie le dossier complet du projet dans `htdocs` de XAMPP :
- Windows : `C:\xampp\htdocs\padel-with-us\`
- macOS : `/Applications/XAMPP/htdocs/padel-with-us/`
- Linux : `/opt/lampp/htdocs/padel-with-us/`

Vérifie que le backend répond :
👉 http://localhost/padel-with-us/backend-php/index.php
Tu dois voir un JSON `{"status":"ok",...}`

### 4️⃣ Installer et lancer le frontend

Dans un terminal, à la racine du projet :

```bash
bun install        # ou : npm install
bun dev            # ou : npm run dev
```

Ouvre l'URL affichée (ex. http://localhost:8080).

---

## ⚙️ Configuration (optionnel)

Si XAMPP n'est pas à l'adresse par défaut, crée un fichier `.env` à la racine :

```env
VITE_PHP_API=http://localhost/padel-with-us/backend-php/api
```

Pour modifier les identifiants MySQL, édite `backend-php/config.php` :

```php
$DB_HOST = "127.0.0.1";
$DB_NAME = "bdd_padel";
$DB_USER = "root";
$DB_PASS = "";   // mot de passe par défaut XAMPP = vide
```

---

## 🧪 Tester l'API

- http://localhost/padel-with-us/backend-php/api/equipement.php
- http://localhost/padel-with-us/backend-php/api/budget.php
- http://localhost/padel-with-us/backend-php/api/sponsors.php

Chaque endpoint renvoie un tableau JSON depuis MySQL.

---

## 🧩 Architecture

```
Navigateur (React)
      │
      ▼  fetch JSON
http://localhost/padel-with-us/backend-php/api/*.php
      │
      ▼  PDO MySQL
MySQL — base : bdd_padel
```

Le frontend appelle les endpoints PHP via `src/lib/mysqlApi.ts`.

---

## ❓ Problèmes fréquents

| Problème | Solution |
|---|---|
| `DB connection failed` | MySQL n'est pas démarré dans XAMPP, ou la base `bdd_padel` n'a pas été importée |
| CORS error | Vérifie que tu accèdes au PHP via `http://localhost/...` (pas `file://`) |
| Page blanche | Lance `bun install` puis `bun dev` |
| Port 80 occupé | Change le port d'Apache dans XAMPP (ex. 8080) et adapte `VITE_PHP_API` |

Bon padel ! 🎾
