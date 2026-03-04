-- ТОП -5 счетов по количеству транзакций за последний месяц
select account_number , count(*) as tx_count
from (
    select from_account as account_number
    from transfers
    where creat_at >= now - interval '1 month'
    union all
    select to_account as account_number
    from transfers
    where created_at >= now - interval '1 month'
     ) as t
group by account_number
order by tx_count desc
limit 5;

-- Общая сумма переводов
select sum(amount) as total_transfers
feom transfers
where created_at between '2026-03-01' and '2026-03-31';

-- Счета с отрицательным балансом
select account_number, balance
from accounts
where balance <0;

-- Оптимизация запроса (индекс)
create index  idx_transfers_created_at on transfers(created_at);
-- Почему: многие запросы фильтруются по created_at(where created_at between ....)
-- Индекс ускорит поиск и сортировку по дате.