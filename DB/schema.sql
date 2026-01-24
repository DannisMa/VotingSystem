create table voting_items(
    id number generated always as identity primary key,
    item_name varchar2(100) not null unique,
    vote_count number default 0 not null
);

create table voting_records(
    id number generated always as identity primary key,
    user_name varchar2(100) not null,
    item_id number not null,
    constraint fk_vote_item foreign key (item_id) references voting_items(id),
    constraint uq_user_item unique (user_name, item_id)
);

create or replace procedure sp_add_item(p_name in varchar2) is
begin
    insert into voting_items(item_name, vote_count) values(p_name, 0);
    commit;
    exception
        when others then
            rollback;
            raise;
end;

create or replace procedure sp_vote_action(p_user_name in varchar2, p_item_id in number) is
begin
    insert into voting_records(user_name, item_id) values(p_user_name, p_item_id);
    update voting_items set vote_count = vote_count + 1 where id = p_item_id;
    commit;
    exception
        when others then
            rollback;
            raise;
end;

create or replace procedure sp_update_item_name(p_item_id in number, p_new_name in varchar2) is
begin
    update voting_items set item_name = p_new_name where id = p_item_id;
    commit;
    exception
        when others then
            rollback;
            raise;
end;

create or replace procedure sp_delete_item(p_item_id in number) is
begin
    delete from voting_records where item_id = p_item_id;
    delete from voting_items where id = p_item_id;
    commit;
exception
    when others then
        rollback;
        raise;
end;