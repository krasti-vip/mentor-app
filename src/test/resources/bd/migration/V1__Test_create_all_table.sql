CREATE TABLE access (
                        id SERIAL PRIMARY KEY,
                        role_access VARCHAR(255) NOT NULL
);

CREATE TABLE users (
                       id SERIAL PRIMARY KEY,
                       last_name VARCHAR(255) NOT NULL,
                       first_name VARCHAR(255) NOT NULL,
                       email VARCHAR(255) NOT NULL,
                       password VARCHAR(255) NOT NULL
);

CREATE TABLE user_access (
                             user_id INTEGER NOT NULL,
                             access_id INTEGER NOT NULL,
                             PRIMARY KEY (user_id, access_id),
                             FOREIGN KEY (user_id) REFERENCES users(id),
                             FOREIGN KEY (access_id) REFERENCES access(id)
);

CREATE TABLE payment_status (
                                id SERIAL PRIMARY KEY,
                                user_id INTEGER NOT NULL UNIQUE,
                                status BOOLEAN,
                                time_balance DOUBLE PRECISION,
                                FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE "order" (
                         id SERIAL PRIMARY KEY,
                         user_id INTEGER NOT NULL,
                         cheque VARCHAR(255) NOT NULL,
                         FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE home_work (
                           id SERIAL PRIMARY KEY,
                           status BOOLEAN NOT NULL,
                           data_of_completion TIMESTAMP NOT NULL,
                           work VARCHAR(255) NOT NULL,
                           user_id INTEGER,
                           FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE teachers (
                          id SERIAL PRIMARY KEY,
                          last_name VARCHAR(255) NOT NULL,
                          first_name VARCHAR(255) NOT NULL,
                          email VARCHAR(255) NOT NULL,
                          password VARCHAR(255) NOT NULL
);

CREATE TABLE teacher_access (
                                teacher_id INTEGER NOT NULL,
                                access_id INTEGER NOT NULL,
                                PRIMARY KEY (teacher_id, access_id),
                                FOREIGN KEY (teacher_id) REFERENCES teachers(id),
                                FOREIGN KEY (access_id) REFERENCES access(id)
);

CREATE TABLE classes (
                         id SERIAL PRIMARY KEY,
                         time_work TIMESTAMP NOT NULL,
                         status BOOLEAN NOT NULL,
                         time_start TIMESTAMP,
                         time_end TIMESTAMP,
                         user_id INTEGER NOT NULL,
                         teacher_id INTEGER NOT NULL,
                         FOREIGN KEY (user_id) REFERENCES users(id),
                         FOREIGN KEY (teacher_id) REFERENCES teachers(id)
);

CREATE TABLE cheat_sheat (
                             id SERIAL PRIMARY KEY,
                             title VARCHAR(255) NOT NULL,
                             content VARCHAR(255) NOT NULL,
                             user_id INTEGER,
                             FOREIGN KEY (user_id) REFERENCES users(id)
);

ALTER TABLE users ADD COLUMN payment_status_id INTEGER UNIQUE;
ALTER TABLE users ADD CONSTRAINT fk_users_payment_status
    FOREIGN KEY (payment_status_id) REFERENCES payment_status(id);