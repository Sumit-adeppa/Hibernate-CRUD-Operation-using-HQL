<h1>Hibernate CRUD Operation using HQL</h1>

<p>
This repository demonstrates <b>CRUD (Create, Read, Update, Delete)</b> operations
using <b>Hibernate ORM</b> and <b>Hibernate Query Language (HQL)</b> with a MySQL database.
It shows how to use HQL to perform database operations in a clean and practical way.
</p>

<p>
The project is intended as a <b>learning and reference resource</b> for developers who want
hands-on experience with Hibernate and HQL.
</p>

<hr>

<h2>Hibernate Configuration Overview</h2>

<p>
The project uses an XML-based Hibernate configuration file
(<code>hibernate.cfg.xml</code>) to define database connectivity,
Hibernate behavior, and entity mappings.
</p>

<h3>Database Configuration</h3>
<ul>
    <li>Database: MySQL</li>
    <li>JDBC Driver: <code>com.mysql.cj.jdbc.Driver</code></li>
    <li>Hibernate Dialect: <code>org.hibernate.dialect.MySQL8Dialect</code></li>
    <li>Database will be created automatically if it does not exist</li>
    <li>Tables are automatically created or updated by Hibernate</li>
</ul>

<p>
Hibernate is configured to:
</p>
<ul>
    <li>Auto-create or update tables using <code>hibernate.hbm2ddl.auto=update</code></li>
    <li>Show formatted SQL queries in the console</li>
</ul>

<hr>

<h2>HQL-Based CRUD Operations</h2>

<p>
This project demonstrates how to perform CRUD operations using
<b>Hibernate Query Language (HQL)</b>:
</p>
<ul>
    <li>Create — Insert new records into the database</li>
    <li>Read — Retrieve records using HQL queries</li>
    <li>Update — Modify records using HQL update statements</li>
    <li>Delete — Remove records using HQL delete queries</li>
</ul>

<hr>

<h2>Technologies Used</h2>
<ul>
    <li>Java</li>
    <li>Hibernate ORM</li>
    <li>Hibernate Query Language (HQL)</li>
    <li>MySQL</li>
    <li>Maven</li>
    <li>JDBC</li>
</ul>

<hr>

<h2>Important Note for Users</h2>

<p>
This repository <b>does not include</b> the <code>hibernate.cfg.xml</code> file
for security and environment reasons.
</p>

<p>
Anyone cloning this repository must create their own
<code>hibernate.cfg.xml</code> file locally by referring to
the configuration format used in your other Hibernate projects.
</p>

<h3>Required File Location</h3>

<p>
The <code>hibernate.cfg.xml</code> file <b>must</b> be placed at this path:
</p>

<pre>
src/main/java/hibernate.cfg.xml
</pre>

<p>
Before running the project, update your database name, username, and password
according to your local MySQL setup.
</p>

<hr>

<h2>How to Run the Project</h2>
<ol>
    <li>Clone the repository</li>
    <li>Install and start MySQL</li>
    <li>Create <code>hibernate.cfg.xml</code> using the reference configuration</li>
    <li>Place the file at <code>src/main/java/hibernate.cfg.xml</code></li>
    <li>Update database credentials</li>
    <li>Run the application to observe HQL-based CRUD operations</li>
</ol>

<hr>

<h2>Learning Outcome</h2>
<ul>
    <li>Understand how to configure Hibernate via XML</li>
    <li>Perform CRUD operations using HQL</li>
    <li>Map entities with Hibernate and integrate with MySQL</li>
    <li>Use sessions and transactions with HQL</li>
</ul>

<hr>

<h2>Disclaimer</h2>
<p>
This project is intended for <b>educational purposes only</b>
and is not a production-ready application.
</p>
