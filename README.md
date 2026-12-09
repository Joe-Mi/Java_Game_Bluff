## Overview ##

This is a simple Java-based card game replicating Bluff (also known as Bullshit or Cheat). It is currently built for single-player gameplay between a human user and a computer bot. During a typical game session, players take turns either bluffing or playing a truthful card, after which the opponent can call the play and be rewarded or penalized based on whether the claim was true.

## Installation ##

• Prerequisites: Java Development Kit (JDK) with javac and java available in your terminal.
• Dependencies: Install any required project dependencies (if applicable).
• Compile the source files:

javac *.java

• Run the application:

java Main

## Usage & Examples #

To compile and start a game from your terminal, run:

javac *.java
java Main


example run:

I play the Spades 9                                                                                                                     
Your turn. Choose a card to play:
Below are the cards in your hand: 
.1 Daimonds 2
.2 Hearts 8
.3 Daimonds Q
.4 Hearts Q
.5 Clovers 5
.6 Spades K
.7 Spades 2
.8 Clovers 4
.9 Hearts 10
.10 Spades 5
Type Y to play truthfully, or N to bluff:
y
Enter the number of the card to play:
9
I play the Hearts 10
[bot] Calls your play.
The last claimed card was the 10 of Hearts
I play the J of Daimonds
I play the Daimonds J
Type Y to call, or N to continue:
n
Your turn. Choose a card to play:
Below are the cards in your hand: 
.1 Daimonds 2
.2 Hearts 8
.3 Daimonds Q
.4 Hearts Q
.5 Clovers 5
.6 Spades K
.7 Spades 2
.8 Clovers 4
.9 Spades 5
Type Y to play truthfully, or N to bluff:
n
Enter the number of the card to play:
Q
Please enter a valid card number.
Enter the number of the card to play:
11
That card number is not in your hand.
Enter the number of the card to play:
3
What suit are you claiming (Hearts, Daimonds, Spades, Clovers)?
Hearts
What rank are you claiming (A, 2-10, J, Q, K)?
Q
I play the Hearts Q
[bot] Calls your play.
The last claimed card was the Q of Hearts
I play the K of Clovers
I play the Clovers K
Type Y to call, or N to continue:
Y
Your turn. Choose a card to play:
Below are the cards in your hand: 
.1 Daimonds 2
.2 Hearts 8
.3 Hearts Q
.4 Clovers 5
.5 Spades K
.6 Spades 2
.7 Clovers 4
.8 Spades 5
.9 Clovers 7
.10 Spades 10
Type Y to play truthfully, or N to bluff:
1
Please enter Y or N.
Type Y to play truthfully, or N to bluff:
y
Enter the number of the card to play:
4
I play the Clovers 5
[bot] Calls your play.
The last claimed card was the 5 of Clovers
I play the 6 of Spades
I play the Spades 6
Type Y to call, or N to continue:
n
Your turn. Choose a card to play:
Below are the cards in your hand: 
.1 Daimonds 2
.2 Hearts 8
.3 Hearts Q
.4 Spades K
.5 Spades 2
.6 Clovers 4
.7 Spades 5
.8 Clovers 7
.9 Spades 10
.10 Daimonds A
Type Y to play truthfully, or N to bluff:
y
Enter the number of the card to play:
1
I play the Daimonds 2
[bot] Calls your play.
The last claimed card was the 2 of Daimonds
I play the 3 of Spades
I play the Spades 3
Type Y to call, or N to continue:
n
Your turn. Choose a card to play:
Below are the cards in your hand: 
.1 Hearts 8
.2 Hearts Q
.3 Spades K
.4 Spades 2
.5 Clovers 4
.6 Spades 5
.7 Clovers 7
.8 Spades 10
.9 Daimonds A
.10 Hearts 9
Type Y to play truthfully, or N to bluff:
y
Enter the number of the card to play:
5
I play the Clovers 4
[bot] Calls your play.
The last claimed card was the 4 of Clovers
I play the 5 of Spades
I play the Spades 5
Type Y to call, or N to continue:
y
Your turn. Choose a card to play:
Below are the cards in your hand: 
.1 Hearts 8
.2 Hearts Q
.3 Spades K
.4 Spades 2
.5 Spades 5
.6 Clovers 7
.7 Spades 10
.8 Daimonds A
.9 Hearts 9


