# Task Manager Desktop Application
A simple desktop Task Manager application built with Java Swing and MySQL.  
The application allows users to create, view, update, and manage tasks in a graphical interface.
## Features
- Add new tasks
- View all tasks in a table
- Edit tasks
- Mark tasks as done
- Delete tasks
- Persistent storage using MySQL database
- Desktop GUI built with Java Swing
## Technologies Used
- Java
- Swing (GUI)
- MySQL
- JDBC
- IntelliJ IDEA
## Screenshots
![Task Manager UI](screenshot.png.png)

## Database
The application uses a MySQL database with a `tasks` table:
```sql
CREATE TABLE tasks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255),
    description TEXT,
    status VARCHAR(50)
);
```  
   
## How to Run
1. Clone the repository
2. Create a MySQL database named `todo_db`
3. Import `todo_db.sql`
4. Add the MySQL Connector/J library to the project
5. Set your database user and password in `DBConnection.java`
6. Run `Main.java`



## Project Structure
src/com/taskmanager/
- Main.java
- Task.java
- TaskDao.java
- DBConnection.java
## Testing
Manual test cases, bug reports and retest results: [testfaelle.md](testfaelle.md) (German)
  
## Autor
Yasmin Esmail

