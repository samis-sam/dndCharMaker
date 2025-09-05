# My Personal Project: D&D Character Manager

## Outline


For my personal project I plan to make a management program for *D&D* characters. *D&D* is a pen and paper **RPG** game played with dice. It will allow users to create and save characters for the game. The character creation process is a long process that involves decision making and RNG, this project will streamline this process. As this project is made for *D&D*, it would be most useful to people who play the game. 

## Why I chose this project

My dad used to play *D&D* and there are lots of old *D&D* books at home. When I was younger I remember reading through them. I found the character creation book the most interesting because of how different it was depending on what character was being made. I think automating that process will be a fun way to explore Java.

## User Stories

As a user I want to be able to:

    - Store and access the characters I create in a character select
    - Be able to browse the character select
    - Be able to delete characters from the character select
    - I want to be able to determine and update the stats of the character
        - XP, inventory ect
    - I want to be able to filter the character select by the character's class

    - I want to be able to give the characters various items
    - I want to be able to transfer items between characters
    - I want to be able to transfer items between characters

    - To save my characters to file (if I choose to do so)
    - To loead my characters from file (if I choose to do so)

## Instructions for End User

How to create a new player character:

    - Enter the new character's name into the interaction box and click create new character
    - Pick the desired class from the pop up
    - You can now interact with the character by enetering their name into the interaction box and clicking view character

How to add an item to a character

    - Enter the character interaction menu by enetering their name into the interaction box and clicking view character
    - Click the give item button and fill out the item information

How to trade items between characters

    - Enter the character interaction menu for one of the characters
    - Add an item to their inventory
    - Press trade item and choose the item to give away and the character to give it to
    - Characters cannot trade to self

How to filter characters

    - After multiple characters have been added, they can be filtered by class by clicking the filter button
    - Select the class you want to filter by on the pop up

Where to find visual components

    - Main menu has a castle background
    - Saving and loading plays different animations
    - Different character will have different character portaits
    - Opening a character's inventory

How to save/load

    - Open the file menu from the top bar and select either save or load

Phase 4: Task 2

    Thu Mar 27 17:43:40 PDT 2025
    Added character:Larry

    Thu Mar 27 17:43:49 PDT 2025
    Gave Larry item: Sword.

    Thu Mar 27 17:44:07 PDT 2025
    Gave Larry item: Helmet.

    Thu Mar 27 17:44:16 PDT 2025
    Added character:Barry

    Thu Mar 27 17:44:38 PDT 2025
    Gave Barry item: Staff.

    Thu Mar 27 17:44:42 PDT 2025
    1000 added to Barry.

    Thu Mar 27 17:45:04 PDT 2025
    Gave Larry item: Gold.

    Thu Mar 27 17:45:09 PDT 2025
    item Gold removed from Larry.

    Thu Mar 27 17:45:09 PDT 2025
    Gave Barry item: Gold.

    Thu Mar 27 17:45:09 PDT 2025
    Traded Gold from Larry to Barry.

    Thu Mar 27 17:45:38 PDT 2025
    File Loaded

    Thu Mar 27 17:45:38 PDT 2025
    File Saved

Phase 4: Task 3

    After making my UML diagram I would refactor my CharacterApp class to not use CharacterSelect as CharacterSelectApp already does so and I would want to retain a vertial design in my code. The character app primarily makes use of PlayerCharacter, as its the UI for interacting with characters. The it only needs CharacterSelect to facilitate trades between characters and see both characters.

    I can refactor this in different ways. I can make trades be intialized through CharacterSelectApp by having the user select both characters for the trade instead of requiring the character menu be open for one of the characters. Then CharacterApp would only rely on PlayerCharacter. I could also have a bi-directional relationship between CharacterApp and CharacterSelectApp so CharacterApp makes trades through CharacterSelectApp. The tradeoff however is a bi-directional relationship in my code, which is not necessarily bad, but could make refacoring in the future harder.

 