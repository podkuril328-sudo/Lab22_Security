CREATE TABLE clients (
                         id BIGSERIAL PRIMARY KEY,
                         full_name VARCHAR(150) NOT NULL,
                         phone VARCHAR(50),
                         email VARCHAR(100),
                         birth_date DATE
);

CREATE TABLE trainers (
                          id BIGSERIAL PRIMARY KEY,
                          full_name VARCHAR(150) NOT NULL,
                          specialization VARCHAR(150)
);

CREATE TABLE subscriptions (
                               id BIGSERIAL PRIMARY KEY,
                               title VARCHAR(150) NOT NULL,
                               duration_days INT NOT NULL,
                               price NUMERIC(10,2) NOT NULL
);

CREATE TABLE memberships (
                             id BIGSERIAL PRIMARY KEY,
                             client_id BIGINT NOT NULL,
                             subscription_id BIGINT NOT NULL,
                             start_date DATE NOT NULL,
                             end_date DATE NOT NULL
);

ALTER TABLE memberships
    ADD CONSTRAINT fk_membership_client FOREIGN KEY (client_id) REFERENCES clients(id);

ALTER TABLE memberships
    ADD CONSTRAINT fk_membership_subscription FOREIGN KEY (subscription_id) REFERENCES subscriptions(id);

CREATE TABLE rooms (
                       id BIGSERIAL PRIMARY KEY,
                       name VARCHAR(100) NOT NULL,
                       capacity INT
);

CREATE TABLE workouts (
                          id BIGSERIAL PRIMARY KEY,
                          client_id BIGINT NOT NULL,
                          trainer_id BIGINT NOT NULL,
                          room_id BIGINT,
                          workout_date TIMESTAMP NOT NULL,
                          workout_type VARCHAR(100)
);

ALTER TABLE workouts
    ADD CONSTRAINT fk_workout_client FOREIGN KEY (client_id) REFERENCES clients(id);

ALTER TABLE workouts
    ADD CONSTRAINT fk_workout_trainer FOREIGN KEY (trainer_id) REFERENCES trainers(id);

ALTER TABLE workouts
    ADD CONSTRAINT fk_workout_room FOREIGN KEY (room_id) REFERENCES rooms(id);

CREATE TABLE workout_schedule (
                                  id BIGSERIAL PRIMARY KEY,
                                  trainer_id BIGINT NOT NULL,
                                  room_id BIGINT NOT NULL,
                                  start_time TIMESTAMP NOT NULL,
                                  end_time TIMESTAMP NOT NULL
);

ALTER TABLE workout_schedule
    ADD CONSTRAINT fk_schedule_trainer FOREIGN KEY (trainer_id) REFERENCES trainers(id);

ALTER TABLE workout_schedule
    ADD CONSTRAINT fk_schedule_room FOREIGN KEY (room_id) REFERENCES rooms(id);
