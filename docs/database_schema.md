# Database Schema

## User
(id, name, email)

## Group
(id, name, created_by)

## Expense
(id, group_id, paid_by, amount, split_type)

## ExpenseSplit
(expense_id, user_id, share_amount)

## Balance
(from_user_id, to_user_id, amount)
