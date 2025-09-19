# Triangle ASCII Art

## Description
This Java program draws an outer triangle with an inner triangle using a 2D character array. It visually represents the triangles using slashes (`/` and `\`) for the sides and underscores (`_`) for the base.

## How It Works
The program initializes a 2D character array filled with spaces to represent the canvas. It then draws the outer triangle by placing `/` and `\` characters along the edges and underscores `_` along the base. After that, it draws a smaller inner triangle inside the outer one using the same technique but scaled down to half the height.

## Usage
To compile and run the program, use the following commands in your terminal:

```bash
javac Triangle.java
java Triangle

        \        
       / \       
      /   \      
     /     \     
    /   \   \    
   /   / \   \   
  /   /   \   \  
 /   /_____\   \ 
/_______________\
