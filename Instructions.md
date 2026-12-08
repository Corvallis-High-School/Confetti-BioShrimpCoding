# Instructions

## Make a Fork of this repository

1. Append your GitHub username to the new Repository name
   - If your username is StudentCHS, the new repository will be processing-starter-web-StudentCHS
2. Make sure to select Corvallis-High-School as the owner of this repository
   - You should have received an invitation to join Corvallis-High-School
   - This way you do not need to add me as a collaborator
   - You will also be able to take advantage of more Codespaces allocations

## Confetti in Times Square

### Explore

Run the program. Then click the canvas a few times.

- What does Confetti keep track of right now?
- Confetti has two constructors. How are they different? Which one does Sketch.java use?
- Which line in Sketch.java creates the object? Which line reads its size? Which line changes its size?

### Build the Confetti class

A piece of confetti needs to know more than its size. In Confetti.java:

1. Add instance variables for the piece's other characteristics. Start with x, y, and speed. Keep them private.
2. Set them in the no-parameter constructor, next to the random size. Use Math.random() for a random starting x and a starting y just above the screen.
3. Add a getter for each new variable so Sketch.java can read it.
4. Add a fall() method that moves the piece down by its speed. When it falls off the bottom, send it back to the top at a new random x.
5. In Sketch.java, update drawConfetti() to use getX() and getY(), and call piece.fall() in draw().

Run it. Your piece should fall and loop.

### Make it rain

One piece is not a party. Create at least 100 pieces of confetti and draw them all.
Make it fun by adding these characteristics to make your confetti look realistic:

- Color: festive reds, golds, pinks, whites, silvers
- Depth: bigger pieces (closer to you) fall faster
- Drift: a little side-to-side movement as it falls
- Burst: new confetti appears where you click
- Instead of restarting the confetti when it reaches the bottom:
   - have them accumulate until the last one reaches the bottom
   - then ask the user if they want to restart 
