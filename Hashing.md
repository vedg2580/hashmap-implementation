Hashing refers to the process of generating a small sized output (that can be used as index in a table) from and input of typically large and variable size.
This hashing algorithm uses mathematical formulas known as hash functions to do the transformation. This determines an index or location for the storage of an item in data structure (This data structure is called Hash table).

A hash function does not need to avoid all colisions. That is impossible. There are infinitely many possible strings and only finitely many integers we can store. 'Collisions are guaranteed'. Goal is to minimise collisions.

A good hash function should have:
Same input -> Same output
Different input -> Usually different outputs
Small input change -> large output change
Order of characters should matter
The function should be fast to compute
