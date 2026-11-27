# Project Documentation

## 1. Problem Statement
Campus canteens can become crowded during break periods. Students may spend a large part of their break waiting to place and collect an order. The proposed Campus Canteen Pre-Order & Smart Token Management System is a console-based Java application that lets students view available food, prepare a cart, place an order and use a token to check its progress. An admin can view orders, update order status and manage food stock.

## 2. Objectives
1. Provide student registration and login.
2. Display food items, categories, prices and stock.
3. Support cart preparation and order placement.
4. Generate a unique token for each order.
5. Allow students to check order status and history.
6. Allow an admin to update stock and order status.

## 3. Scope
Included: student and admin console menus, food listing, cart, order placement, token generation, order tracking, stock update, sales summary and text receipt generation.

Not included in the current prototype: GUI, real online payment, live notifications, cloud hosting, multi-canteen support and fully integrated database persistence.

## 4. Expected Outputs
- Food menu printed in the console.
- Cart total and order token.
- Order status (Pending, Preparing, Ready, Completed or Cancelled).
- Admin order list and sales summary.
- Receipt text file in the `receipts` directory.

## 5. Application Flow
Start -> Register/Login -> Student Dashboard -> View Menu -> Add to Cart -> Place Order -> Generate Token -> Track Order.
Admin Login -> Admin Dashboard -> View Orders / Update Status / Update Stock / Sales Summary.

## 6. Current Prototype Status
Working: registration/login during the current run, menu display, cart, order placement, token generation, order tracking, admin order status update, stock update, receipt file generation and sales summary.



## 7. Test Checklist
- Register two students and verify duplicate ID validation.
- Try invalid login details.
- Add an item with valid and excessive quantities.
- Place an order and verify stock decreases.
- Track a valid and invalid token.
- Update order status from admin login.
- Check the generated receipt.


- `students`: student ID, name and password hash.
- `canteen_orders`: token, student ID, total, status and creation time.
- `order_items`: food name, quantity and unit price for each order line.

## Multithreading design
