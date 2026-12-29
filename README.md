# Retail Checkout & Fraud-Check Terminal
Console-based Java POS checkout &amp; fraud-detection engine built as a deliberate deep-dive into core Java mechanics, defensive edge-case handling, and precision business logic without framework overhead.

Project Overview

In retail payment environments, point-of-sale terminals must validate cashier availability, sanitize malformed loyalty IDs, bypass cancelled line items, halt high-value transactions for manager approval, and apply accurate tax and payment-channel fees.
This project models those production business rules end-to-end inside a pure procedural Java application.

Key Capabilities

• Terminal & Input Gatekeeping: Halts execution immediately if the cashier terminal is offline (isCashierOpen == false) or if the loyalty identifier is null/blank.
• Loyalty Normalization & VIP Verification: Strips outer whitespace, normalizes casing, validates minimum character length (>= 8), and awards a 10% VIP discount for verified VIP-prefixed accounts.
• Cart Scanning & Fraud Protection: Traverses synchronized parallel product arrays, filters cancelled items (quantity <= 0) via continue, and aborts scanning via break before an item pushes the subtotal past the R5,000.00 fraud threshold.
• Dynamic Fee Routing & Tax Precision: Routes payment-channel fees via switch (Cash: R0.00, Card: R15.50, EFT: R5.00), rejects unsupported payment codes, and computes 15% VAT on the discounted subtotal.
• Receipt Rendering & Rewards: Uses counter-controlled while loops for receipt formatting, widening type casting for exact average unit cost, narrowing type casting for whole-Rand loyalty points, and Math.round() for final settlement rounding.

Core Language Mechanics Applied

To sharpen raw language mechanics without relying on framework shortcuts, this implementation intentionally constrains the architecture to pure procedural Java:

Mechanic	Implementation in RetailCheckoutTerminal
Immutable Constants (final)
	Locks down business rules (VAT_RATE = 0.15, MAX_CART_ITEMS = 5, VALUE_LIMIT = 5000.00).
Type Casting (Widening & Narrowing)
	Applies widening ((double) totalUnits) to preserve decimal precision on average item cost, and narrowing ((int) grandTotal) to award integer loyalty points.
String Sanitization
	Cleans and validates raw cashier input using .trim(), .toUpperCase(), .startsWith(), .length(), and .isBlank().
Control Flow & Loop Interrupts
	Uses continue to skip invalid/cancelled quantities and break to enforce predictive fraud-limit stops before balance mutation.
Deterministic Routing (switch)
	Maps payment channel codes to transaction fees with a defensive default branch that aborts invalid settlements.
Parallel 1D Arrays
	Synchronizes product names, unit prices, and quantities across bounded index traversal (Math.min).
Standard Math Utilities
 Tracks peak unit price with Math.max(), enforces cart capacity bounds with Math.min(), and rounds totals with Math.round().

Edge-Case & Branch Verification

Every execution branch and failure mode was verified against targeted test scenarios:

Test Scenario	Input State	Verified System Behavior
1. Offline Terminal Gatekeeper
	isCashierOpen = false	Logs offline warning and exits immediately—zero cart scanning or receipt generation occurs.
2. Standard Customer Settlement
	isCashierOpen = true
loyaltyCode = "reg-1001-za"
paymentMethod = 2	Normalizes ID to REG-1001-ZA, assigns Standard status, applies R0.00 discount, adds 15% VAT + R15.50 Card fee, and prints receipt (R591 rounded).
3. VIP Customer Discount
	isCashierOpen = true
loyaltyCode = "  vip-8842-za  "
paymentMethod = 2	Sanitizes ID to VIP-8842-ZA, confirms Verified VIP, deducts 10% prior to VAT, and prints discounted receipt (R533 rounded).
4. Predictive Fraud Alert & Skip
	quantity = {1, 2, -1, 1, 1}
itemPrices = {500.00, 2500.00, ...}	Processes Item #1 (R500.00), detects that Item #2 (R5,000.00) would breach VALUE_LIMIT, triggers SECURITY ALERT, and breaks out of the loop.
5. Invalid Payment Channel
	isCashierOpen = true
loyaltyCode = "reg-1001-za"
paymentMethod = 9	Scans approved items, hits default switch branch ("Warning: invalid payment method code (9)"), and terminates prior to receipt output.


Running Locally

1. Requirements: JDK 17 .
2. Clone the repository:bash
git clone https://github.com<Leonard-CM>/retail-checkout-terminal.git
cd retail-checkout-terminal


