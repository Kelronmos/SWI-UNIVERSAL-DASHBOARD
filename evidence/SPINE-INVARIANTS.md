# SWI build invariants

DATA != EVIDENCE != ADMISSION != AUTHORIZATION != ACTION
UNKNOWN != FALSE
MATCH != PERMIT != EXECUTE
TESTED != PROVEN
PROVEN != SEALED
SEALED != PRODUCTION_AUTHORIZED
CI_GREEN != SWI_AUTHORIZED
AVAILABLE != IDENTIFIED != VERIFIED != CONNECTED != AUTHORIZED

Firefly discovers, communicates and routes. It does not authorize.
JOE owns human authority checks for sensitive actions.
The Kernel enforces permitted workflow transitions.
Sentinel reports observations and evidence.
A QR scan is not identity authentication or authorization.
One-time QR redemption requires atomic authority-side consumption.
Boot diagnosis must not block Android startup.
The dashboard must not auto-launch after boot.
