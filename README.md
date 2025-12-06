# Maze Robot Project

A Java project where you program a robot to traverse mazes. The visualization and robot mechanics are pre-built. Your job is writing the control logic.

## Files

**Provided (do not edit)**

- `Robot.java` - Robot class with movement and detection methods
- `DoorRoom.java` - Maze rendering and door logic

**Your workspace**

- `ExampleRoom.java` - Write your solutions here

**Reference**

- `mazeinfo.txt` - Maze definitions for testing

## How Mazes Work

Mazes are defined as strings where non-space characters are rooms and spaces are walls. Newlines (`\n`) separate rows.

Example for a 4x3 grid:

```
"xxx \n  x \n  xx"
```

Visualized:

```
Row 0:  [0,0] [1,0] [2,0]  X
Row 1:   X     X   [2,1]  X
Row 2:   X     X   [2,2] [3,2]
```

X = wall, brackets = open room.

The robot always starts at (0,0). The exit is the bottom-right open room.

## Robot Methods

| Method             | Purpose                                    |
| ------------------ | ------------------------------------------ |
| `robot.check('N')` | Returns true if a door exists to the North |
| `robot.check('E')` | Returns true if a door exists to the East  |
| `robot.check('S')` | Returns true if a door exists to the South |
| `robot.check('W')` | Returns true if a door exists to the West  |
| `robot.go('N')`    | Move North (crashes if no door)            |
| `robot.go('E')`    | Move East                                  |
| `robot.go('S')`    | Move South                                 |
| `robot.go('W')`    | Move West                                  |
| `robot.get_x()`    | Returns current x coordinate               |
| `robot.get_y()`    | Returns current y coordinate               |
| `robot.say(msg)`   | Displays a message popup                   |

## Assignment Tasks

### Question 1 - Manual Maze Runner (10 pts)

Hardcode the exact sequence of `robot.go()` calls to solve maze1. No loops, no conditionals. Just trace the path and write each move.

### Question 2 - Automatic Maze Runner (20 pts)

Write an algorithm that automatically solves mazes with a single path. The robot should detect open doors and avoid backtracking. Test on maze1, maze2, and maze3.

Approach:

- Loop until robot reaches the exit
- At each room, check all four directions
- Move through any door that isn't where you came from
- Track the previous direction to prevent backtracking

### Question 3 - General Maze Solver (20 pts)

Modify your Q2 solution to handle mazes with multiple paths and dead ends. Test on maze4 and maze5.

Recommended approach (wall-following):

- Track which direction the robot is "facing"
- Always attempt to turn in a consistent pattern based on orientation
- If facing East, check N → E → S → W
- If facing South, check E → S → W → N
- If facing West, check S → W → N → E
- If facing North, check W → N → E → S

This "hug the left wall" strategy guarantees reaching the exit in any solvable maze.

## Running the Project

1. Place all `.java` files in the same directory
2. Compile: `javac *.java`
3. Run: `java ExampleRoom`

A window will appear showing the maze. The robot (white circle) will execute your commands.

## Exit Condition

For Q2 and Q3, you need to detect when the robot has reached the exit. Since the exit is the bottom-right room, you'll need to determine its coordinates based on the maze dimensions, or check if there are no unexplored doors left.

A simple approach: loop while the robot can still move somewhere new. When it can't, it's either stuck or at the exit.
