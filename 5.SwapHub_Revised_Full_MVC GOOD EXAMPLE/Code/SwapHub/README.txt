SwapHub  Setup Guide (Code folder)
=================================

Requirements
------------
- Java JDK 22+
- IntelliJ IDEA (recommended)
- MySQL running locally

Run Steps
---------
1) Open this folder as a Maven project in IntelliJ:
   Code/SwapHub/pom.xml

2) Ensure MySQL is running and you have a database named `swaphub`:
   CREATE DATABASE swaphub;

3) application.properties defaults:
   - user: root
   - password: HackerGoToHell444.

4) Run the app:
   - In IntelliJ, run `SwapHubApplication`
   - Open http://localhost:8080/

Accounts
--------
- Admin: adminHZ / GoodLuck123
- User: Register via /register

URLs
----
- Home:  http://localhost:8080/
- Login: http://localhost:8080/login
- Admin: http://localhost:8080/admin/login

Notes
-----
- Google/eBay services are mock-ready (see service package).
- Hot reload is available via Spring DevTools.
