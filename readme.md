### Requirement

Implement the hash Map and its variants

    - Map interface
    - HashMap class
        collision resolution:
        - chaining  
        - balanced BST (a red black tree)
    - Linked hashmap class
        collision resolution:
        - chaining  
        - balanced BST (a red black tree)
    - Tree map
        requirement TBD


### core implementation:
    1. Singly Linked list
        - Should be generic
        - Insertion: duplicate key value should be overridden
        - Delete: delete the node and update the pointer
        - Get: return the value if present else null
    2. Balance BST aka Red Black tree
        - Should be generic
        - Insertion: duplicate key value should be overridden
        - Delete: delete the node and balance the tree
        - Get: return the value if present else null

        
            