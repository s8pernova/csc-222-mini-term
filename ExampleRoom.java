
public class ExampleRoom {
	public static void main(String[] args) {
		//Robot robot= new Robot(5, 5); // 5x5 room, in top-left
		//Robot robot = new Robot("xxxxx\nxx xx\nx  xxx\nxxxxx", 0, 0); // messy shape
		/*
		int x = 3;
		robot.go('E');
		if (robot.check('N')) {
			robot.go('N');
		}
		robot.go('W');
		robot.say(x + " rooms");	
		robot.go('W');
		*/

      /* 
		//Q1 - maze1  romote control the robot, we solve the maze for robot
		Robot robot = new Robot("xxx \n  x \n  xx", 0, 0); 
		*/

		//Q2   path is uniq, robot needs to solve the maze
		//Robot robot = new Robot("xxxxx\n    x\nxxx x\nx xxx\nx    \nxxxxx", 0, 0);
		//loop till robot is at the exit      while(!(robot.get_x()==5 && xx))
		// at everyroom, check for all 4 directions 
		//if a room is open, and it is not where we came from
		//then we go into it, and update the came from info


		//Q3   geneal alg. 
		//huging the left (or right wall)
		//robot has a direction, based upon this direction, you check other rooms
		//if robot is facing east,
		//then check N -> E -> S ->W 
		//if robot is facing south,
		//then check E -> S -> W ->N 
		//...

		Robot robot = new Robot("xx xx  xxx\n"
                +        "xx x    x \n"
                +        "x   xxxxx \n"
                +        "xx xx x xx\n"
                +        " xxxx x x \n"
                +        "     xxx x\n"
                +        "xxxxx x xx\n"
                +        "xxxxxxxxxx\n"
                +        "xx    x   \n"
                +        "x xxxxxxxx\n", 0, 0);
	}
}
