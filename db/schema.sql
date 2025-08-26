create table if not exists customers (
  id serial primary key,
  name text not null,
  email text unique not null,
  password text not null
);

create table if not exists amount (
  cid int primary key references customers(id) on delete cascade,
  balance numeric(12,2) not null default 0
);

create table if not exists transactions (
  id serial primary key,
  pid int not null references customers(id) on delete cascade,
  amount numeric(12,2) not null,
  message text,
  created_at timestamptz not null default now()
);
