package com.example.freshflow.features.product.data

object FakeProducts {

    fun getAllProducts(): List<Product> = products
    val products = listOf(

        // Fruits
        Product(1, "Fresh Apples", 120.0, "https://images.unsplash.com/photo-1567306226416-28f0efdc88ce", "fruits"),
        Product(2, "Bananas", 60.0, "https://images.unsplash.com/photo-1571771894821-ce9b6c11b08e", "fruits"),
        Product(3, "Mango", 150.0, "https://images.unsplash.com/photo-1553279768-865429fa0078", "fruits"),
        Product(4, "Oranges", 90.0, "https://images.unsplash.com/photo-1547514701-42782101795e", "fruits"),
        Product(5, "Grapes", 110.0, "https://images.unsplash.com/photo-1537640538966-79f369143f8f", "fruits"),

        // Vegetables
        Product(6, "Tomatoes", 40.0, "https://images.unsplash.com/photo-1546094096-0df4bcaaa337", "vegetables"),
        Product(7, "Potatoes", 35.0, "https://images.unsplash.com/photo-1518977676601-b53f82aba655", "vegetables"),
        Product(8, "Onions", 45.0, "https://images.unsplash.com/photo-1508747703725-719777637510", "vegetables"),
        Product(9, "Broccoli", 90.0, "https://images.unsplash.com/photo-1459411621453-7b03977f4bfc", "vegetables"),
        Product(10, "Carrots", 50.0, "https://images.unsplash.com/photo-1447175008436-170170753d52", "vegetables"),

        // Dairy
        Product(11, "Amul Milk", 65.0, "https://images.unsplash.com/photo-1550583724-b2692b85b150", "dairy"),
        Product(12, "Paneer", 120.0, "https://images.unsplash.com/photo-1631452180519-c014fe946bc7", "dairy"),
        Product(13, "Butter", 85.0, "https://images.unsplash.com/photo-1589985270826-4b7bb135bc9d", "dairy"),
        Product(14, "Curd", 50.0, "https://images.unsplash.com/photo-1571212515416-fef01fc43637", "dairy"),
        Product(15, "Cheese", 140.0, "https://images.unsplash.com/photo-1486297678162-eb2a19b0a32d", "dairy"),

        // Bakery
        Product(16, "Brown Bread", 55.0, "https://images.unsplash.com/photo-1509440159596-0249088772ff", "bakery"),
        Product(17, "Croissant", 80.0, "https://images.unsplash.com/photo-1555507036-ab794f4afe5a", "bakery"),
        Product(18, "Muffin", 70.0, "https://images.unsplash.com/photo-1607958996333-41aef7caefaa", "bakery"),
        Product(19, "Cake Slice", 95.0, "https://images.unsplash.com/photo-1578985545062-69928b1d9587", "bakery"),
        Product(20, "Cookies", 45.0, "https://images.unsplash.com/photo-1499636136210-6f4ee915583e", "bakery"),

        // Snacks
        Product(21, "Potato Chips", 30.0, "https://images.unsplash.com/photo-1566478989037-eec170784d0b", "snacks"),
        Product(22, "Nachos", 65.0, "https://images.unsplash.com/photo-1513456852971-30c0b8199d4d", "snacks"),
        Product(23, "Popcorn", 55.0, "https://images.unsplash.com/photo-1585647347483-22b66260dfff", "snacks"),
        Product(24, "Salted Peanuts", 40.0, "https://images.unsplash.com/photo-1599490659213-e2b9527bd087", "snacks"),
        Product(25, "Chocolate Bar", 60.0, "https://images.unsplash.com/photo-1549007994-cb92caebd54b", "snacks"),

        // Beverages
        Product(26, "Orange Juice", 99.0, "https://images.unsplash.com/photo-1600271886742-f049cd451bba", "beverages"),
        Product(27, "Cold Coffee", 110.0, "https://images.unsplash.com/photo-1509042239860-f550ce710b93", "beverages"),
        Product(28, "Green Tea", 85.0, "https://images.unsplash.com/photo-1597318181409-cf64d0b5d8a2", "beverages"),
        Product(29, "Lemon Soda", 45.0, "https://images.unsplash.com/photo-1622483767028-3f66f32aef97", "beverages"),
        Product(30, "Mineral Water", 20.0, "https://images.unsplash.com/photo-1564419320408-38e24e038f39", "beverages"),

        // Rice & Grains
        Product(31, "Basmati Rice", 180.0, "https://images.unsplash.com/photo-1586201375761-83865001e31c", "grains"),
        Product(32, "Wheat Flour", 140.0, "https://images.unsplash.com/photo-1574323347407-f5e1ad6d020b", "grains"),
        Product(33, "Oats", 120.0, "https://images.unsplash.com/photo-1515543904379-3d757afe72e3", "grains"),
        Product(34, "Cornflakes", 130.0, "https://images.unsplash.com/photo-1515003197210-e0cd71810b5f", "grains"),
        Product(35, "Poha", 70.0, "https://images.unsplash.com/photo-1586201375761-83865001e31c", "grains"),

        // Instant Food
        Product(36, "Maggi Noodles", 25.0, "https://images.unsplash.com/photo-1612929633738-8fe44f7ec841", "instant"),
        Product(37, "Pasta", 90.0, "https://images.unsplash.com/photo-1555949258-eb67b1ef0ceb", "instant"),
        Product(38, "Soup Pack", 60.0, "https://images.unsplash.com/photo-1547592180-85f173990554", "instant"),
        Product(39, "Frozen Fries", 110.0, "https://images.unsplash.com/photo-1576107232684-1279f390859f", "instant"),
        Product(40, "Pizza Base", 75.0, "https://images.unsplash.com/photo-1513104890138-7c749659a591", "instant"),

        // Personal Care
        Product(41, "Shampoo", 180.0, "https://images.unsplash.com/photo-1522335789203-aabd1fc54bc9", "personal"),
        Product(42, "Soap", 45.0, "https://images.unsplash.com/photo-1607006483225-7c7f8b2bb4b7", "personal"),
        Product(43, "Toothpaste", 95.0, "https://images.unsplash.com/photo-1556228578-8c89e6adf883", "personal"),
        Product(44, "Face Wash", 160.0, "https://images.unsplash.com/photo-1620916566398-39f1143ab7be", "personal"),
        Product(45, "Hand Wash", 85.0, "https://images.unsplash.com/photo-1584305574647-0cc949a2bb9f", "personal"),

        // Cleaning Essentials
        Product(46, "Detergent", 220.0, "https://images.unsplash.com/photo-1583947582886-f40ec95dd752", "cleaning"),
        Product(47, "Dishwash Liquid", 120.0, "https://images.unsplash.com/photo-1581578731548-c64695cc6952", "cleaning"),
        Product(48, "Floor Cleaner", 190.0, "https://images.unsplash.com/photo-1563453392212-326f5e854473", "cleaning"),
        Product(49, "Garbage Bags", 75.0, "https://images.unsplash.com/photo-1616628182509-6f68d8dbe528", "cleaning"),
        Product(50, "Tissue Paper", 60.0, "https://images.unsplash.com/photo-1583947215259-38e31be8751f", "cleaning")
    )

    fun getProductsByCategory(
        category: String
    ): List<Product> {

        return products.filter {
            it.category.equals(
                category,
                ignoreCase = true
            )
        }
    }

    fun getCategories(): List<String> {

        return products
            .map {
                it.category
            }
            .distinct()
    }
}