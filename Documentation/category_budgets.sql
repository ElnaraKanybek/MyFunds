-- Run this once in the Supabase SQL editor. Safe to run again.
create table if not exists public.category_budgets (
    user_id  uuid not null default auth.uid() references auth.users(id) on delete cascade,
    category text not null,
    budgeted numeric not null default 0,
    spent    numeric not null default 0,
    locked   boolean not null default false,
    primary key (user_id, category)
);

-- For a table that already exists: add the lock column
alter table public.category_budgets add column if not exists locked boolean not null default false;

alter table public.category_budgets enable row level security;

grant select, insert, update, delete on public.category_budgets to authenticated;

drop policy if exists "own budgets select" on public.category_budgets;
drop policy if exists "own budgets insert" on public.category_budgets;
drop policy if exists "own budgets update" on public.category_budgets;
drop policy if exists "own budgets delete" on public.category_budgets;

create policy "own budgets select" on public.category_budgets for select using (auth.uid() = user_id);
create policy "own budgets insert" on public.category_budgets for insert with check (auth.uid() = user_id);
create policy "own budgets update" on public.category_budgets for update using (auth.uid() = user_id) with check (auth.uid() = user_id);
create policy "own budgets delete" on public.category_budgets for delete using (auth.uid() = user_id);
