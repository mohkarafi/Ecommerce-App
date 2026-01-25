create table if not exists category(
    id BIGINT not null primary key ,
    name varchar(255),
    description varchar(255)
);
create table if not exists product(
  id BIGINT not null primary key ,
  name varchar(255),
  description varchar(255),
  price numeric(36 , 2),
  available_quantity double precision not null ,
  category_id integer constraint fk1 references category
);
create sequence if not exists category_seq increment by 50;
create sequence if not exists product_seq increment by 50;
