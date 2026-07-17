# 🏦 Mini Bank — Web App

A personal banking system, evolving from a Java console program into a full web app.
Built while learning — pushed and pulled on GitHub every day.

This README is your **roadmap**. Follow it phase by phase, commit at the end of every
phase, and don't skip ahead — each phase teaches the thing the next one needs.

---

## Where you are right now

You already built **Phase 1** — the Java console app (`BankAccount` class with
`createBankAccount`, `deposit`, `withdraw`, `display`). That app's rules are the
rulebook for everything below — the web app follows the exact same logic, it just
wears a browser instead of a terminal:

| Java console version | Web version |
|---|---|
| `BankAccount` class | plain objects `{ accNo, holderName, balance }` in `script.js` |
| `nextAccountNo` static counter | `nextAccountNo` variable, saved in `localStorage` |
| `Scanner` reading menu choice | Clicking a link / submitting a form |
| `System.out.println(...)` | A message box written into the page |
| Array `obj[5]` in memory (lost on exit) | `localStorage` (survives closing the browser) |
| One `main()` with a `switch` | Five separate `.html` pages, one per action |

You've now finished **Phase 2** — a real multi-page front end, styled to look like a
bank, sitting in this folder.

---

## Folder structure (as built)

```
MiniBank/
├── index.html        ← homepage / menu of actions
├── create.html        ← Create Account page
├── deposit.html        ← Deposit Money page
├── withdraw.html        ← Withdraw Money page
├── display.html        ← Display Account page
│
├── css/
│   └── style.css       ← every page's styling, one shared file
│
└── js/
    └── script.js        ← every page's logic, one shared file
```

Everything is **flat** — all five `.html` files sit next to `css/` and `js/`, not
inside another subfolder. That's why the links in each page look like
`href="css/style.css"` with no `../` in front: the HTML files can walk straight down
into `css/` and `js/` from where they already are.

`script.js` loads on every page but only acts on the elements that exist on that
particular page (it checks `if (document.getElementById("createForm"))` etc. first),
so one shared file safely runs everywhere.

---

## How to run it

1. Open the `MiniBank` folder in VS Code.
2. Install the **Live Server** extension (if you don't have it already).
3. Right-click `index.html` → **Open with Live Server**.
4. The app opens in your browser at `http://127.0.0.1:5500` (or similar).

No installs, no build step — it's plain HTML/CSS/JS, so it runs the moment you open it.

**Rules carried over from your Java app (coded into `script.js`):**
- Minimum opening balance: **₹2000**
- Minimum balance that must always remain: **₹2000**
- Account numbers auto-increment starting at **101** (same as `nextAccountNo`)

**Done when:** you can create an account, deposit, withdraw (and get blocked if it
would break the ₹2000 minimum), and look up an account's details — all without
losing data on refresh (thanks to `localStorage`).

---

## The full roadmap

```
Phase 1 ✅  Java console app (OOP practice)
Phase 2 ✅  Multi-page front end: HTML + CSS + JS, localStorage
Phase 3     Real backend API (Java Spring Boot or Node.js)
Phase 4     Real database (MySQL / PostgreSQL)
Phase 5     Login system (auth, hashed passwords, sessions)
Phase 6     Deploy it live on the internet
Phase 7     Polish: transfers, statements, admin view, tests
```

### Phase 3 — A real backend

Right now, all your "server logic" is JavaScript running in the browser — anyone can
open dev tools and edit their own balance. A backend fixes that: the browser asks, a
server you control decides.

**What you'll learn:** REST APIs, HTTP methods (GET/POST/PUT), JSON, calling an API
from JS with `fetch()`.

- **Path A (recommended for you): Java Spring Boot.** You already know Java and
  already have the account rules written — Spring Boot turns them into a web API
  with very little new syntax. Look up: *"Spring Boot REST API tutorial"*.
- **Path B: Node.js + Express.** Good if you'd rather stay in the JS ecosystem.
  Look up: *"Express REST API tutorial"*.

Every place `script.js` currently calls `localStorage.setItem(...)` will instead
call `fetch('/api/accounts', ...)`.

### Phase 4 — A real database

**What you'll learn:** SQL basics, tables, primary keys, connecting an app to
MySQL or PostgreSQL.

- Replace the backend's in-memory list with a table: `accounts(acc_no, holder_name, balance)`.
- **Done when:** restarting your backend server doesn't lose any accounts.

### Phase 5 — Login & accounts that belong to someone

**What you'll learn:** authentication, password hashing (look up **bcrypt** — never
store plain passwords), sessions or JWT tokens.

- Add a `users` table separate from `accounts`; each account belongs to a user.
- Add a login/signup screen before the homepage menu.
- **Done when:** two different logins see two different sets of accounts.

### Phase 6 — Put it on the internet

**What you'll learn:** deployment.

- Frontend (static HTML/CSS/JS): **GitHub Pages** or **Netlify**.
- Backend + database: **Render** or **Railway** (both have free tiers).
- **Done when:** you can send a friend a link and they can use Mini Bank with
  nothing installed.

### Phase 7 — Polish (any order, whenever you like)

- Transfer money between two accounts in one action.
- Download/print a statement as PDF.
- An admin view listing every account (admin-only login).
- Dark mode toggle.
- Basic tests for the deposit/withdraw rules.

---

## Git workflow, since you're pushing daily

- **Commit at the end of each working session**, even mid-phase — small, frequent
  commits look better than one giant one.
- **Write commit messages that say what changed**: `Add withdraw validation for
  minimum balance` beats `fix`.
- **Branch per phase** once you reach Phase 3+ (`git checkout -b phase-3-backend`),
  merge into `main` when that phase works end-to-end.
- Keep the Java console project and this web app as **separate top-level folders**
  in the same repo (or separate repos — your call).

---

## License

See `LICENSE` in the repo root. If you haven't added one yet, GitHub's own
"Choose a license" tool when creating the repo is the easiest way — MIT is the
common default for personal/learning projects like this one.

---

## Learning resources, in the order you'll need them

1. **MDN Web Docs** (developer.mozilla.org) — the reference for HTML/CSS/JS.
2. **freeCodeCamp — "Responsive Web Design"** — CSS layout fundamentals.
3. **JavaScript.info** — JS fundamentals explained in a way that clicks coming from Java.
4. **Spring Boot official guides** (spring.io/guides) — for Phase 3, Path A.
5. **freeCodeCamp — "Back End Development and APIs"** — for Phase 3, Path B.

---

## Why this order

Every phase adds exactly one new concept on top of things you already trust —
the same way you learned the Java console app: classes, then an array of classes,
then a menu tying it together. Skipping straight to "database with login" before
the front end is solid just means debugging three new things at once.
