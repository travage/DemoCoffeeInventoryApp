# WESTERN GOVERNORS UNIVERSITY 
## D287 – JAVA FRAMEWORKS

Each note should include the prompt, file name, line number, and change.

### C.  Customize the HTML user interface for your customer’s application. The user interface should include the shop name, the product names, and the names of the parts.

File: mainscreen.html

- Line #: 17, 32
- Change: title and h1 changed to "Travo's Coffee House"
- Line #: 35 - 42, 79 - 86
- Change: created unordered lists to display parts and products

### D.  Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.

File: about.html

- Line #: 21 - 30
- Change: Added navigation bar that includes a link to return to the homepage
- Line #: 31 - 40
- Change: Added h1, photo, and paragraphs describing the business

File: AboutController.java

- Line #: 3 - 4
- Change: Imported Spring dependencies needed for Controller and GetMapping
- Line #: 6 - 7
- Change: Established Controller class for the About page
- Line #: 9 - 12
- Change: Added GetMapping method to return about.html to user when navigated to

File: mainscreen.html

- Line #: 22 - 31
- Change: Added navigation bar that includes a link to the About page

### E.  Add a sample inventory appropriate for your chosen store to the application. You should have five parts and five products in your sample inventory and should not overwrite existing data in the database.

File: BootStrapData.java

- Line #: 41 - 102
- Change: First, I created an if statement to make sure that the part and product repositories were empty before adding in the sample inventory. Then I created 3 out-sourced part objects and 2 in-house part objects using the setters of the Part, OutsourcedPart, and InhousePart classes. After creating each part object, I added them to either to the outsourcedPartRepository or inhoursePartRepository using the .save() method. Finally, I created 5 products using the Product class constructor and added them to the productRepository using the .save() method

### F.  Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters:
 - The “Buy Now” button must be next to the buttons that update and delete products.
- The button should decrement the inventory of that product by one. It should not affect the inventory of any of the associated parts.
- Display a message that indicates the success or failure of a purchase.

File: mainscreen.html

- Line #: 118 - 119
- Change: Added "Buy Now" button that passes the product ID to "/buyproduct". Also added in pop-up to confirm purchase, similar to the "Delete" button.

File: BuyNowController.java

- Line #: 1 - 32
- Change: Created a controller for the "Buy Now" button. First, I created an instance of ApplicationContext called "context". Then I created the buyNow method, which is mapped to "/buyproduct" and takes the product ID as a parameter. "context" retrieves a ProductService bean from the Spring container. ProductServiceImpl is the implementation of the ProductService interface. The .findById() method of ProductService then uses the product ID to find the product that is being purchased, which is assigned to an instance of Product called "product". The .getInv() method of Product is then used to assign the inventory of the product to the int "quantity". If "quantity" is more than 0, the .setInv() method is used to subtract 1 from the inventory, with the product then being saved using the .save() method of "productService" and the string "buynowcomplete" being returned. If the quantity is not above 0, the string "buynowfail" is returned.

File: buynowcomplete.html

- Line #: 1 - 25
- Change: Created this template for successful purchases. The BuyNowController will return this page if the purchase was completed, with the page simply stating that the purchase has gone through. A link back to the homepage was also added.

File: buynowfail.html
- Line#: 1 - 25
- Change: Created this template for failed purchases, i.e. if the product is out of inventory. The BuyNowController will return this page if the inventory of the product is =< 0, with the page simply stating that the product is out of stock. A link back to the homepage was also added.

### G.  Modify the parts to track maximum and minimum inventory by doing the following:
- Add additional fields to the part entity for maximum and minimum inventory.
- Modify the sample inventory to include the maximum and minimum fields.
- Add to the InhousePartForm and OutsourcedPartForm forms additional text inputs for the inventory so the user can set the maximum and minimum values.
- Rename the file the persistent storage is saved to.
- Modify the code to enforce that the inventory is between or at the minimum and maximum value.

File: Part.java
- Line #: 32 - 35
- Change: Added minInv and maxInv fields and set up the @Min annotations so that the fields can only be set to positive values.
- Line #: 58 - 65
- Change: Created new constructor that includes assigning the minInv and maxInv fields
- Line #: 99 - 105
- Change: Created getters and setters for the new minInv and maxInv fields
- Line #: 133 - 136
- Change: Utilizing the @AssertTrue annotation for automatic validation, I created the isInvValid method which returns true if inv is between or equal to minInv and/or maxInv, or false if inv falls outside those two values. Returning false will display the error message and stop the form from being submitted.

File: BootStrapData.java
- Line #: 48 - 49, 58 - 59, 68 - 69, 78 - 79, 88 - 89
- Change: Set the minInv and maxInv fields for each part using the setters

File: mainscreen.html
- Line #: 59 - 60, 69 - 70
- Change: Added columns to display the minimum inventory (minInv) and maximum inventory (maxInv) for each part in the table

File: InhousePartForm.html
- Line #: 25
- Change: Added hidden \<p> tag that will display the assigned error message if the inventory that is submitted is not between / equal to minInv and / or maxInv (validated by the isInvValid method; stops form from being submitted if this error occurs)
- Line #: 31 - 32, 34 - 35
- Change: Added form fields where the minimum inventory and maximum inventory level can be set; also added a hidden \<p> tag that will display error message if entered minimum or maximum is a negative value (validated by @Min annotation)

File: OutsourcedPartForm.html
- Line #: 26
- Change: Same as InhousePartForm.html: Added hidden \<p> tag that will display the assigned error message if the inventory that is submitted is not between / equal to minInv and / or maxInv (validated by the isInvValid method; stops form from being submitted if this error occurs)
- Line #: 32 - 33, 35 - 36
- Change: Same as InhousePartForm.html: Added form fields where the minimum inventory and maximum inventory level can be set; also added a hidden \<p> tag that will display error message if entered minimum or maximum is a negative value (validated by @Min annotation)

File: application.properties
- Line #: 6
- Change: Adjusted property to match the new name of the database file (renamed to coffeeshop.mv.db)

### H.  Add validation for between or at the maximum and minimum fields. The validation must include the following:
- Display error messages for low inventory when adding and updating parts if the inventory is less than the minimum number of parts.
- Display error messages for low inventory when adding and updating products lowers the part inventory below the minimum.
- Display error messages when adding and updating parts if the inventory is greater than the maximum.

File: Part.java
- Line #: 138 - 146
- Change: Added two more @AssertTrue validation methods: isLowInv and isHighInv. These methods check if the inventory is below the minimum or above the maximum, which returns false and displays an error message.

File: InHousePartForm.html
- Line #: 26 - 27
- Change: Added hidden \<p> tags that will display the error message if the inventory is above the maximum or below the minimum.

File: OutsourcedPartForm.html
- Line #: 27 - 28
- Change: Also added hidden \<p> tags that will display the error message if the inventory is above the maximum or below the minimum.

File: AddProductController.java
- Line #: 141 - 142
- Change: Added else if statement to check if the inventory of the product is above the inventory of the part that is being associated. If so, the lowpartserror.html page is returned.

File: lowpartserror.html
- Line #: 1 - 16
- Change: Created HTML template to display error message if the inventory of a product is above the inventory of the part being associated.


### I.  Add at least two unit tests for the maximum and minimum fields to the PartTest class in the test package.

File: PartTest.java
- Line #: 160 - 176
- Change: Added two unit tests, setMinimum and setMaximum. Tests the minInv and maxInv fields with assertEquals() method.


### J.  Remove the class files for any unused validators in order to clean your code.

File: DeletePartValidator.java
- Line #: N/A
- Change: Deleted the class since no usages were listed in IntelliJ