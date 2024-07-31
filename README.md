# WESTERN GOVERNORS UNIVERSITY 
## D287 – JAVA FRAMEWORKS

Each note should include the prompt, file name, line number, and change.

### C.  Customize the HTML user interface for your customer’s application. The user interface should include the shop name, the product names, and the names of the parts.

File: mainscreen.html

- Line #: 17, 32
- Change: title and h1 changed to "Travo's Coffee House"
- Line #: 35-42, 75-82
- Change: created unordered lists to display parts and products

### D.  Add an “About” page to the application to describe your chosen customer’s company to web viewers and include navigation to and from the “About” page and the main screen.

File: about.html

- Line #: 21-30
- Change: Added navigation bar that includes a link to return to the homepage
- Line #: 31-40
- Change: Added h1, photo, and paragraphs describing the business

File: AboutController.java

- Line #: 3-4
- Change: Imported Spring dependencies needed for Controller and GetMapping
- Line #: 6-7
- Change: Established Controller class for the About page
- Line #: 9-12
- Change: Added GetMapping method to return about.html to user when navigated to

File: mainscreen.html

- Line #: 22-31
- Change: Added navigation bar that includes a link to the About page

### E.  Add a sample inventory appropriate for your chosen store to the application. You should have five parts and five products in your sample inventory and should not overwrite existing data in the database.

File: BootStrapData.java

- Line #: 46-96
- Change: First, I create an if statement to make sure that the part and product repositories were empty before adding in the sample inventory. Then I created 3 out-sourced part objects and 2 in-house part objects using the setters of the Part, OutsourcedPart, and InhousePart classes. After creating each part object, I added them to either to the outsourcedPartRepository or inhoursePartRepository using the .save() method. Finally, I created 5 products using the Product class constructor and added them to the productRepository using the .save() method

### F.  Add a “Buy Now” button to your product list. Your “Buy Now” button must meet each of the following parameters:
 - The “Buy Now” button must be next to the buttons that update and delete products.
- The button should decrement the inventory of that product by one. It should not affect the inventory of any of the associated parts.
- Display a message that indicates the success or failure of a purchase.


### G.  Modify the parts to track maximum and minimum inventory by doing the following:
- Add additional fields to the part entity for maximum and minimum inventory.
- Modify the sample inventory to include the maximum and minimum fields.
- Add to the InhousePartForm and OutsourcedPartForm forms additional text inputs for the inventory so the user can set the maximum and minimum values.
- Rename the file the persistent storage is saved to.
- Modify the code to enforce that the inventory is between or at the minimum and maximum value.


### H.  Add validation for between or at the maximum and minimum fields. The validation must include the following:
- Display error messages for low inventory when adding and updating parts if the inventory is less than the minimum number of parts.
- Display error messages for low inventory when adding and updating products lowers the part inventory below the minimum.
- Display error messages when adding and updating parts if the inventory is greater than the maximum.


### I.  Add at least two unit tests for the maximum and minimum fields to the PartTest class in the test package.


### J.  Remove the class files for any unused validators in order to clean your code.

