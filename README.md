# WebKiosk – Academic Management System

Stack: **Servlets + JSP + JDBC + MySQL**, running on **Tomcat 9** (uses `javax.servlet`, not `jakarta.servlet` —
important if you ever add more jars, since Tomcat 10+ switched namespaces and would break this code).

## 0. What's in this project

```
webkiosk-project/
├── schema.sql                     <- run this in MySQL first
├── src/com/webkiosk/dao/          <- DBConnection.java
├── src/com/webkiosk/servlet/      <- all servlets + the login filter
└── WebContent/
    ├── *.jsp                      <- all pages
    └── WEB-INF/
        ├── web.xml
        └── lib/                   <- put mysql-connector-j jar here
```

## 1. Install what you need

- JDK 17 (or 11) — `java -version` to check
- MySQL Server + MySQL Workbench
- Eclipse IDE for Enterprise Java and Web Developers (has Dynamic Web Project support)
- Apache **Tomcat 9.0.x** — download the zip, don't need to install anything, just unzip it
- MySQL Connector/J — download `mysql-connector-j-8.x.x.jar` from the official MySQL site (Connector/J page)

## 2. Set up the database

1. Open MySQL Workbench, connect to your local server.
2. Open `schema.sql` from this project and run the whole script (it creates the DB, tables, and sample data).
3. Confirm: `SELECT * FROM students;` should show 2 rows.

## 3. Set your DB password in the code

Open `src/com/webkiosk/dao/DBConnection.java` and change this line to your actual MySQL root password:
```java
private static final String PASSWORD = "root"; // <-- change this
```

## 4. Create the Eclipse project

1. In Eclipse: **File → New → Dynamic Web Project**
2. Name it `webkiosk-project`, set **Target Runtime** to your Tomcat 9 (click "New Runtime" if it's not listed yet and point it at your unzipped Tomcat folder)
3. Set **Dynamic web module version** to 4.0, and make sure "Generate web.xml" is checked
4. Finish — Eclipse creates its own `src` and `WebContent` folders
5. Copy the contents of this project's `src/` folder into your new project's `src/` folder (keep the package structure)
6. Copy the contents of this project's `WebContent/` folder into your new project's `WebContent/` folder, **overwriting** the auto-generated `web.xml`
7. Copy your downloaded `mysql-connector-j-x.x.x.jar` into `WebContent/WEB-INF/lib/`
8. Right-click the project → **Refresh**, then right-click → **Build Path → Configure Build Path** → make sure the jar shows up under Libraries (Eclipse usually picks up everything in WEB-INF/lib automatically, but check)

## 5. Run it

1. Right-click the project → **Run As → Run on Server** → pick your Tomcat 9 → Finish
2. Eclipse opens a browser to `http://localhost:8080/webkiosk-project/`
3. You should land on the login page

**Sample logins (from the sample data in schema.sql):**
- Admin: `admin` / `admin123`
- Student: `CS101` / `student123`

## 6. Common problems

| Problem | Likely cause |
|---|---|
| `ClassNotFoundException: com.mysql.cj.jdbc.Driver` | The connector jar isn't actually in `WEB-INF/lib`, or wasn't added to build path |
| `Access denied for user 'root'` | Wrong password in `DBConnection.java` |
| `Communications link failure` | MySQL service isn't running — start it from Services (Windows) or `sudo service mysql start` (Linux/Mac) |
| 404 on every page except login | Servlet annotations (`@WebServlet`) need Dynamic web module version 3.0+ — recheck project facets |
| Blank white page, no error | Check the Tomcat console in Eclipse for the actual stack trace — it's always printed there |

## 7. What to try first (demo flow)

1. Log in as admin → add a new student → mark their attendance → enter their marks → post a notice
2. Log out → log in as that new student → confirm attendance, marks, and notice all show up
3. Click "View Timetable" from either role

## 8. Where to go from here

- Password hashing (currently plain text — fine for a college project, but worth mentioning in viva as a known limitation)
- Editable timetable for admin (currently read-only, seeded via SQL)
- Export marks/hall-ticket as PDF
