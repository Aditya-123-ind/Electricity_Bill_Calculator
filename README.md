# Electricity Bill Calculator (Java)

A simple console program for a 3rd semester Java assignment. It reads the units used and the connection type, then prints the electricity bill.

## Concepts used

- **if-else-if ladder** — picks the energy slab and the fixed charge.
- **Relational operators** — `<=`, `>`, `<`, `==`.
- **Logical operators** — `||` in the input check, `&&` in the surcharge check.
- **double** — all units and money values use `double`, printed with 2 decimals.

## Inputs

| Input | Example |
|---|---|
| Consumer name | `Ravi` |
| Units used | `450` |
| Connection type | `1` = Domestic, `2` = Commercial, `3` = Industrial |

The program stops with `Invalid input.` if the units are below 0, or the type is not 1, 2 or 3.

## Slab rates

| Units | Rate per unit (Rs.) |
|---|---|
| First 50 | 3.75 |
| 51 – 100 | 5.50 |
| 101 – 200 | 6.50 |
| 201 – 400 | 7.50 |
| Above 400 | 8.00 |

The charge is built slab by slab. For 150 units:

```
50 x 3.75 + 50 x 5.50 + 50 x 6.50
```

## Other charges

- **Fixed charge** — Domestic 50, Commercial 150, Industrial 500.
- **Duty** — 5% of (energy charge + fixed charge).
- **Surcharge** — 2% of (energy charge + fixed charge), only when the bill is above Rs. 5000 **and** the units are above 400.

```
Total = energy charge + fixed charge + duty + surcharge
```

## How to run

You need a JDK (version 8 or later).

```bash
javac ElectricityBillCalculator.java
java ElectricityBillCalculator
```

## Sample run

```
Consumer name : Ravi
Units used    : 450
Type (1=Domestic 2=Commercial 3=Industrial) : 1

--- BILL for Ravi ---
Units        : 450.00
Energy charge: Rs. 3012.50
Fixed charge : Rs. 50.00
Duty         : Rs. 153.13
Surcharge    : Rs. 0.00
Total payable: Rs. 3215.63
```

A large industrial bill shows the surcharge. For 900 units, type 3:

```
Energy charge: Rs. 6612.50
Fixed charge : Rs. 500.00
Duty         : Rs. 355.63
Surcharge    : Rs. 142.25
Total payable: Rs. 7610.38
```

## Files

| File | Purpose |
|---|---|
| `ElectricityBillCalculator.java` | The full program |
| `README.md` | This file |

To use other slab rates, change the rates inside the if-else-if ladder in `main`.
