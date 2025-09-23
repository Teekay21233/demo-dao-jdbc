# JDBC DAO Example

This project is a **Java application** that demonstrates how to use **DAO (Data Access Object) design pattern** with **JDBC** to perform CRUD operations (Create, Read, Update, Delete) on a relational database.  

It includes two main entities:  
- **Department**  
- **Seller**  

Both entities have their own DAO interfaces and JDBC implementations, making the code clean, reusable, and easy to maintain.

---

## 📌 Features

- ✅ **Database connection management** with a reusable `DB` utility class  
- ✅ **DAO interfaces and JDBC implementations** for `Seller` and `Department`  
- ✅ **CRUD operations** for both entities:
  - `findById`
  - `findAll`
  - `insert`
  - `update`
  - `deleteById`
- ✅ **Factory class (`DaoFactory`)** to instantiate DAOs without exposing implementation details  
- ✅ **Entity classes (`Seller`, `Department`)** following good OOP practices (`equals`, `hashCode`, `toString`)  
- ✅ **Error handling** with custom `DbException` and `DbIntegrityException`

---

## 🗂 Project Structure

