# Videogame Store


A console app that gets products for the store from a database for users to add to their cart. 
## Description of the Project

<!-- Three to five sentences. What the application does, who uses it, what problem it solves.
     Write it for someone who has never seen the workbook: a recruiter, a classmate, you in six months. -->
The app lets users filter through categories to help find products. It lets users add products to their cart after 
logging in, and keep track of what is added to the user's current cart after logging off. 
Users can create and change their profile when logged into the website.

## Features

<!-- One bullet per thing the app can do, in the order of your menu. Mark bonuses.
     For an API (Capstone 3), one line per endpoint instead: method, path, what it does.
     Be honest: list what works. If something is half done, say so under Future Work instead.
     Example:
     - Shows every product in the store
     - Searches products by name (bonus) -->

- Shows every category for types of products
- Create new category
- Change existing categories
- Remove a category
- Search all products
- Search for products by filter
- Create new product
- Change existing products
- Remove a product
- Find a user's cart
- Added user's product to a cart
- Change the quantity of a product
- Clears the user's cart
- Shows a user's profile
- Change details in a profile

## User Stories

<!-- The stories you worked from, one per bullet, in the format you learned in Workbook 3b:
     As a [type of user], I want [some goal] so that [some reason].
     Same text as the cards on your GitHub project board. -->

- As a user, I want to only view the categories, so that I can find the games I'm interested in
- As a user, I want to see games that I searched for, so that I can expand my options
- As a user, I want to add games to my cart, so that I can view all the games and their price
- As a user, I want to register an account, so that I can create and update the profile

## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open `src/main/java/com/pluralsight/YourMainClassName.java`. <!-- replace YourMainClassName with the class that has main -->
5. Right-click inside the file and choose Run 'YourMainClassName.main()'.

### Data and configuration

<!-- OPTIONAL. Anything the program needs that is not code: data files and where they must sit, files the
     program creates, a database script to run first, a settings file to edit (connection, port).
     If there is nothing, delete this subsection, heading included.
     Example:
     - `inventory.csv` sits at the project root, next to `pom.xml`. The program reads it at start.
     - `logs.txt` is created by the program at the project root on the first run. -->

- `create_database_videogamestore.sql` is found in the database package, need for the classes' saved data

## Technologies Used

- Java 17
- IntelliJ IDEA
- MySQL
- Insomnia
<!-- Add anything else you used: a library, Maven plugins, an external tool. For a console app this list is short. That is fine. -->

## Demo

<!-- Pictures of the app running: the console for a console app, Insomnia or Swagger for an API.
     Screenshots are enough; a GIF is a bonus.
     1. Create a folder named `images` at the project root, next to `pom.xml`.
     2. Take screenshots of the app in the IntelliJ console (the menu, one feature, one error message):
          Windows: Win + Shift + S, drag a rectangle, then paste into Paint and save as PNG, or open the
                   notification and save. Save into the `images` folder.
          Mac:     Shift + Cmd + 4, drag a rectangle. The file lands on the Desktop; move it into `images`.
     3. Name the files by what they show: `images/menu.png`, `images/search.png`.
     4. Reference each one below with a relative path. No spaces in file names.
     5. Commit the images with the rest of your work (Git > Commit shows them as unversioned files: tick them).
     Optional GIF: LICEcap (free, Windows and Mac, <https://www.cockos.com/licecap/>) records a region of the
     screen straight to a .gif. Keep it under 10 seconds and under 10 MB, save it into `images`. -->

![Main menu](images/home.png)

![One feature in action](images/category.png)

![One feature in action](images/filter.png)

![One feature in action](images/cart.png)

![One feature in action](images/profile.png)

## A piece of code I am proud of

<!-- Paste one short block of your own code (5 to 15 lines) between the three backticks, then write two
     or three sentences: what it does and why you chose to write it that way. This is what you show on
     demo day and what you talk about in an interview. -->

```java
@Test
    void search_NoFilters_ReturnAllProducts() {
        // Arrange
        Product product1 = new Product(1,"game",new BigDecimal("21")
                ,1,"Amazing","games",4,false,"game.jpg");
        Product product2 = new Product(2,"next",new BigDecimal("20")
                ,1,"Small game","games",9,false,"game.jpg");
        when(productRepository.findAll()).thenReturn(List.of(product1,product2));
        // Act
        List<Product> result = productService.search(null,null,null,null);
        // Assert
        assertEquals(2,result.size());
        assertEquals(product1, result.get(0));
        assertEquals(product2, result.get(1));
        verify(productRepository).findAll();
    }
```
This is a test method for search() that checks if both products are added to the list. 
After checks if products still match and verify that service used findAll. 
I wanted to improve my understanding of how to test the API and methods. 
## Future Work

<!-- What you would add or fix next, one bullet each. Unfinished bonuses belong here. -->

- create a checkout
- add more games and other products
- added a rating filter

## Resources

<!-- What helped you: the workbook, the week's hub pages, a tutorial, a documentation page. Real links. -->

- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>
- Geeks For Geeks <https://www.geeksforgeeks.org/>
- AI Agent <https://copilot.cloud.microsoft/chat/agent/T_20b53e3f-d488-d128-27fc-440ed32e7a02.eade2051-4773-4cb0-aa3e-b17cdf11ebd4.gpt.17fde386-a7a1-4dd0-a089-a0b0a70bb567?lhredirected=1&fromcode=cmm5vstpudj&es=AutoSignIn&redirfrom=userTypeCookie>

## Author

<!-- Your name and, if you like, your GitHub profile link. For a team workshop, one line per person with what each one built. -->

- **Adrian Lewis**

## Thanks

<!-- Optional. The people who helped: the instructor, a classmate who debugged with you, a mentor. -->

- Thank you to Raymond for all the support and resources
- Thank you to Maalik and Zion for helping me through the phases