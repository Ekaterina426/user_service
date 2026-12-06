CREATE TABLE IF NOT EXISTS users(
  id       UUID PRIMARY KEY,
  name     VARCHAR(256),
  surname  VARCHAR(256),
  phone    VARCHAR(30),
  email    VARCHAR(30)
);