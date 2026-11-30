-----------------------------------------------OOP PolyMorphism LAB--------------------------------------------
1. What is the difference between the reference type and the object type in Product p = new Book(...)?

- The reference type can traditionally be used a blanket, covering various items that fall into its category, allowing use of the cod found within its class file, but will default to the overridden toString() of the actual object that the reference points to, e.g. the book object in this instance is allowed to use the methods found in the Product class, while defaulting to the overridden toString found in the Book class.

2. Why does p.getAuthor() fail to compile when p refers to a Book?

- It cannot compile as getAuthor is not declared within Product.

3. Why does product.calculatePrice() return different results for different products in the same loop? 

- The loop cycles through all of the Product referenced objects, however the objects themselves have their own overridden behaviors for calculatePrice(), meaning the overridden behavior will be called instead of the standard behavior.

4. What is the purpose of @Override and how does it help detect mistakes?

- @Override when used will throw an error if an overridden method is called without the proper syntax, spelling or parameter instead of treating it like a new method unique to the class it is in. It also allows subclasses to define new behaviors for methods taken from superclasses.

5. Why did ProductService not need to change when Electronics was introduced? 

- There was no need for ProductService to change when electronics was introduced as there is no stipulation for what kind of object can be referenced or stored as in its arraylist.

------------------------------------------------------------------------------------------------------------------

_Final output code is as follows:_

Java Programming | Base price: 45.0 | Author: John Smith \
Final price: 40.50 \
Video Editor | Base price: 80.0 | Licence: Annual \
Final price: 64.00 \
Notebook | Base price: 10.0 \
Final price: 10.00 \
Headphones | Base price: 100.0 | Warranty Duration: 24 \
Final price: 95.00 \
airBrush | Base price: 58.0 | Warranty Duration: 12 \
Final price: 55.10 \
Total: 264.60 