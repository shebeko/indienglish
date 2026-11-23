-- Run this script as a PostgreSQL administrator
-- while connected to the 'indienglish' database:
-- psql -U postgres -d indienglish -f 02_setup_db.sql
GRANT USAGE ON SCHEMA public TO indienglish_app;
GRANT CREATE ON SCHEMA public TO indienglish_app;