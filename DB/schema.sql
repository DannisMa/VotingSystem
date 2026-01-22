create table voting_items(
    id number generated always as identity primary key,
    item_name varchar2(100) not null,
    vote_count number default 0 not null
);

create table voting_records(
    id number generated always as identity primary key,
    user_name varchar2(100) not null,
    item_id number not null,
    constraint fk_vote_item foreign key (item_id) references voting_items(id),
    constraint uq_user_item unique (user_name, item_id)
);

create or replace procedure sp_add_item(_name in varchar2) is
begin
    insert into voting_items(item_name, vote_count) values(_name, 0);
    commit;
    exception
        when others then
            rollback;
            raise;
end;
/
create or replace procedure sp_vote_action(_user_name in varchar2, _item_id in number) is
begin
    insert into voting_records(user_name, item_id) values(_user_name, _item_id);
    update voting_items set vote_count = vote_count + 1 where id = _item_id;
    commit;
    exception
        when others then
            rollback;
            raise;
end;
/