# Duni Food

An Android application for browsing and managing food and restaurant listings.

## Features

- Display food and restaurant items in a scrollable list.
- Search items by name or city.
- Add new items.
- Edit existing items.
- Delete items.
- Show item details such as price, city, distance, rating, and image.

## Tech Stack

- **Language:** Kotlin
- **Platform:** Android
- **UI:** XML layouts, ViewBinding, RecyclerView
- **Components:** AndroidX, Material Components
- **Image Loading:** Glide

## Project Structure

```
app/
└── src/main/
    ├── java/com/example/dunifood/
    │   └── data/
    │       ├── model/       # Food data model
    │       ├── repository/  # Food data and operations
    │       └── ui/          # Main screen and list adapter
    └── res/
        ├── layout/          # XML layouts
        ├── drawable/        # Images and drawable resources
        └── values/          # App resources and themes
```

## Getting Started

1. Clone the repository:

   ```bash
   git clone https://github.com/mahdiizakerii/duni-food.git
   ```

2. Open the project in **Android Studio**.
3. Allow Gradle to sync and install the required dependencies.
4. Run the **app** configuration on an Android device or emulator.

## Notes

The current food entries are sample data stored in memory by the repository. Changes made while using the app are not persisted after the app process is restarted.

## License

This project is licensed under the [MIT License](LICENSE).
