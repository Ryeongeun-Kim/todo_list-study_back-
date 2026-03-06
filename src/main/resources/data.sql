//테스트 데이터 추가 데이터는 터미널 입력
insert into todos (title, content, completed, created_at, updated_at)
values ('첫 할 일', '스프링 Todo API 만들기', false, current_timestamp, current_timestamp);

insert into todos (title, content, completed, created_at, updated_at)
values ('두번째 할 일', 'CRUD 테스트하기', true, current_timestamp, current_timestamp);
