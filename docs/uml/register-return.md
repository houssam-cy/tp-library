
# UC-07 – Register a return

**Use Case:** UC-07 – Register a return

**Primary Actor:** Librarian

**Precondition:** A member brings back a borrowed book copy.

**Main Success Scenario:**

1. The member returns the book copy.
2. The librarian receives the returned copy.
3. The system closes the loan.
4. The system checks whether the return is late.
5. If the return is late, the extension point "late return" is activated.
6. The system checks whether the book is reserved.
7. If the book is reserved, the system keeps the copy aside.
8. The system notifies the member who reserved the book.

**Extensions:**

- Late return: The use case "Suspend the member" is activated.
- Reserved copy: The copy is kept aside and the reserving member is notified.

**Postcondition:** The loan is closed and the returned copy is processed according to its reservation status.
