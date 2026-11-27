# Campus Canteen Pre-Order & Smart Token Management System

A Java console-based OOP project. This version is **without JDBC and without MySQL**. It uses Java Collections for runtime data and File Handling to save order receipts in `data/receipts/`. Data held in collections (student accounts, menu changes and order history) resets when the application closes.

## Folder Structure

```text
CampusCanteenJava_NoJDBC/
├── src/main/java/canteen/
│   ├── app/       # Main class and application menus
│   ├── model/     # User, Student, FoodItem, Cart, Order, Token, etc.
│   ├── service/   # Login, menu, inventory, orders, reports, kitchen queue
│   └── util/      # Input handling and receipt file handling
├── data/receipts/ # Generated order receipt files
├── docs/          # Project documentation
└── README.md
```

## Run (JDK 17+)
Open terminal in the project root and run:

```powershell
 javac -d out (Get-ChildItem -Recurse src/main/java -Filter *.java).FullName
 java -cp out canteen.app.Main
```

Admin login: `admin` / `admin123`

## Features
- Student registration and login; admin login
- Food menu, search and category filter
- Cart add/remove and quantity checks
- Place, track and cancel orders using tokens
- Admin food/price/stock management
- Sales summary and popular item report
- File-based receipt generation
- Multithreading: a single kitchen worker processes orders in FCFS order using a BlockingQueue
- OOP, Collections, Exception Handling, File Handling and Multithreading

No external libraries are required.
