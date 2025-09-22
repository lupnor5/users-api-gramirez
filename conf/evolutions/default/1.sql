--- !Ups

CREATE TABLE users(
                      ID NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                      NAME VARCHAR2(100) NOT NULL,
                      EMAIL VARCHAR2(100) UNIQUE NOT NULL,
                      AGE NUMBER NOT NULL,
                      CREATED_AT TIMESTAMP DEFAULT SYSTIMESTAMP,
                      UPDATED_AT TIMESTAMP DEFAULT SYSTIMESTAMP
);

--- !Downs

DROP TABLE users;