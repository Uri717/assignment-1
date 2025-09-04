# Assignment 1

*Credit for the ideas for many of these problems goes to Nick Parlante and the Stanford CS106A staff*

*Topics Covered In This Assignment*: Using and creating objects, calling methods, breaking down problems

**Due Date:** 9/4/25 11:59 PM ET

Note: no commits after that time will be graded, although you're free to continue to experiment with the code base. You can submit your code as many times as you'd like up to the due date, only the last submission will count.

**Grading Details**

Next to each commit on github, there will be a checkmark or x showing the results of the Autograder; you can click on 'details' to see a bit more information if something failed, but it's usually easier to just run the tests or the checkstyle plugin in Eclipse on your laptop.

If there is a test failure, the details tab will include output that says how many (and which) tests failed; for example, for this assignment there's one test that passes to start with, so the details would include 

```
Total tests: 20, tests passing: 5
Not all tests are passing yet!
```

 Your overall grade is based on how many tests passes, plus one point for checkstyle passing

## Assignment Details

**Formatting Note:**

You'll notice that the starter code for this assignment includes 3 .java files, one for each part. Use these files, otherwise the Autograder won't be able to find your work (if you move them or rename them, ditto).

**Reminder**: the Autograder (and in fact, any program) can only run code that compiles. Code that doesn't compile **will get a 0** \- make sure to comment out any non-compiling code before submitting\!

**Part 1: Follow the Yellow ~~Brick~~ Crumb Road**

Someone has left a path for Binky to follow to find the Magic Square\! They've left breadcrumb markers with the following rules:

- Binky does not start on a square with a breadcrumb  
- If Binky finds a square with a breadcrumb, he should turn right and continue moving  
- The mysterious path creator is benevolent, so the path will never lead Binky into a wall  
- If Binky finds a square with more than one breadcrumb, he should stop, this is the Magic Square. **Hint:** A square with more than one breadcrumb is one where after picking up a breadcrumb, there is still at least one breadcrumb left.

Start:

<img src="images/breadcrumbStart.png" alt="Breadcrumb Start" width="50%"/>

Middle:

<img src="images/breadcrumbMiddle.png" alt="Breadcrumb Middle" width="50%"/>

End:

<img src="images/breadcrumbEnd.png" alt="Breadcrumb End" width="50%"/>

**Extra Syntax**: So far, we've only seen conditionals and loops that use 'true' implicitly \- while (binky.isClear()) could also be written as while (binky.isClear() \== true) \- the first option is easier to read, though, so it's preferred. For negation (repeatedly/conditionally due something that's **not** true), you can use either a '\!' before the statement (pronounced 'not'), or an \== false (note that there are **two** \= signs). If you wanted to have Binky turn in a circle until he found a way forward, for example, you might write:   

```
while (!binky.isClear()) {   
  binky.turnRight();   
}
``` 
or the equivalent

```
while (binky.isClear() == false) {   
  binky.turnRight();   
}
```

For this problem, you will need to be able to express negations \- you can pick whichever syntax looks more readable to you\!

**Details:**  
To solve this problem, you'll need a few loops. As you get more used to programming, it will feel natural to start with the "biggest" loops first, but that can be a lot to keep track of at first. For this problem, we'll start with the "smaller" loop: finding the breadcrumb to make a right turn.

1. Create a loop to make Binky walk forward until he finds a breadcrumb; once he finds a breadcrumb, he should turn right.  
     
   Double-check this part of your program by running with singleTurn.world \- there's a single signpost square, so Binky should walk forward, turn right, and stop.  
     
2. Now we need Binky to repeatedly find signposts until he finds a square with multiple breadcrumbs. Add a loop around the loop from part (a) to check if the square Binky is on has a breadcrumb. But Wait\! What about the intermediate squares with breadcrumbs? We'll modify the code from part (a) to help with that \- after Binky turns right, he'll pick up the signpost breadcrumb. **Question for the reader:** Why will this solve the problem?  
   Run a small test of parts (a) and (b) with threeTurns.world to make sure everything looks good.  
     
   Now put your program through its paces \- run BreadCrumbTest from the AutograderSuite, which will check a number of interesting cases.

**Part 2: Pothole Repair**

The problem is this: Binky starts at the left side of a road. Sadly, the road has holes in it. Binky should move left-to-right along the road, filling the holes in with GRAY. The holes are always 1 square wide made of white squares, but the number, depth, and spacing of the holes varies. 

Start:

<img src="images/potholesStart.png" alt="Potholes Start" width="50%"/>

End:

<img src="images/potholesEnd.png" alt="Potholes End" width="50%"/>

To solve this problem you’ll need to use 3 while loops:

1\. While the front is clear, “check current column, then move forward”  
2\. For the “check current column” part, check to see if there is a hole below Binky. If so, you need to fill in the hole. Walk down the hole and color the spaces GRAY, until you hit the bottom.  
3\. Then, you need to walk Binky back out of the hole. Turn around and walk Binky until he’s out of the hole.

Of course, for the “check current column” part, if there was no hole, then you would not need to do part 2 or 3\.

When Binky can solve the holes.world problem, run PotholesTest in the Autograder to make sure Binky can tackle any road.

**Extra Credit: Find the Middle**

Now for the final challenge\! Binky needs to find the middle square of the top row. Binky starts at the top left of a square world (that is, the width and height of the world will be the same).  
The top row of the world will be clear of walls (except for the start and end of the row). Binky needs to find the middle square of the top row, and color that square GREEN. When Binky is done, the middle square will be GREEN and all other squares in that row will be WHITE (what they were originally). When the width of the world is odd, there is only one middle square. Binky colors this one. However, in the case that the world is of even width, there is no single middle square. In this case, Binky can color either of the two middle squares (but not both).

No hints on this one\! Remember to start with problem solving and pseudo code \- don't worry about syntax until you have a plan for what Binky should do. There are several ways to solve this problem \- as long as your solution works for any square world, you're all set (note: some solutions do not rely on the world being square \- if yours works for non-square worlds as well, that's fine too\!).

Example solution:

<img src="images/findMiddle.png" alt="Find Middle Solution" width="50%"/>
