create table todos (
                       id uuid primary key,
                       owner_id varchar(255) not null,
                       title varchar(500) not null,
                       completed boolean not null default false,
                       created_at timestamptz not null,
                       updated_at timestamptz not null
);

create index ix_todos_owner_id on todos(owner_id);