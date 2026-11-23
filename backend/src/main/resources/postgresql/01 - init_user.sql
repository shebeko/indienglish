-- Run this script as a PostgreSQL administrator
-- while connected to the 'postgres' database.
CREATE USER indienglish_app WITH PASSWORD '<password>';
CREATE DATABASE indienglish;
GRANT CONNECT ON DATABASE indienglish TO indienglish_app;
-- Then run 02_setup_db.sql against the 'indienglish' database.