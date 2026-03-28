# MavBites

Android (Java + XML) prototype for **MavBites – Food Ordering System** (single restaurant).

**Implemented flows**

- **Auth:** Sign up (name, email/phone, password) → home; sign in → dashboard with **Daily hot picks**; logout from profile.
- **Menu:** Home hot picks + **View Menu** (full scrollable menu); **Search** tab with keyword filter; add to cart.
- **Cart:** Add/remove (delete icon); **Proceed** → **checkout details** (name, address, phone, payment method, total) → **Place My Order** → confirmation screen.
- **Orders & tracking:** **History** with *Recently bought* / *Previously bought* (7-day split); order status labels (pending → preparing → out for delivery → delivered). **Alerts** (toolbar) list order-related notifications as status changes.
- **Ratings:** Tap an order in History → rate line items with stars and optional comment; averages show on menu rows.
- **Admin:** `admin@mavbites.com` / `admin123` — **Menu** tab (add item, all-items list with delete); **Orders** tab with **Accept** and **Dispatch** (second step marks **delivered** when already out for delivery).