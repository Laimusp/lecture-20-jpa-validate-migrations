alter table product
    add column price numeric(12, 2) not null default 0 check (price >= 0);

alter table product
    alter column price drop default;
