# Bridge Pattern – Shape and Color Combination (Java)
# Overview

*This project demonstrates the Bridge Design Pattern in Java using Shapes and Colors.*
*The Bridge Pattern decouples an abstraction (Shape) from its implementation (Color), allowing both to evolve independently.*

**For example:**
A red circle or a green square can be combined without creating new subclasses.


# Design Explanation
**Role	Class	Description
Abstraction	Shape	Defines the abstract concept of a shape. Holds a reference to a Color.
Refined Abstractions	Circle, Square	Concrete shapes that delegate color application to the Color interface.
Implementor	Color	Interface defining how colors are applied.
Concrete Implementors	Red, Green	Specific color implementations.**
_________________________________________________
 

 # Class Overview

- Main.java – runs the demo

- Shape.java – abstract class (bridge holder)

- Circle.java,

- Square.java – refined abstractions

- Color.java – interface

- Red.java,

- Green.java – concrete implementors

# Sample Output
Drawing Square with Applying red color

Drawing Circle with Applying green color

Drawing Square with Applying green color

Drawing Circle with Applying red color

# Explanation

Each Shape object is linked to a Color object using composition, not inheritance.
This makes it possible to freely combine shapes and colors — the essence of the Bridge Pattern.
