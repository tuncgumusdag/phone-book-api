create table contact (
    id         uuid primary key,
    first_name varchar(100) not null,
    last_name  varchar(100) not null,
    birthday   date
);

create index contact_name_index on contact (last_name, first_name, id);

create table contact_phone (
    contact_id uuid        not null references contact (id) on delete cascade,
    position   integer     not null,
    number     varchar(40) not null,
    primary key (contact_id, position)
);

create table contact_email (
    contact_id uuid         not null references contact (id) on delete cascade,
    position   integer      not null,
    address    varchar(254) not null,
    primary key (contact_id, position)
);
