public class ExampleRoom {
	public static void main(String[] args) {

		String maze1 = "xxx \n"
		             + "  x \n"
		             + "  xx";

		String maze2 = "xxxxx\n"
		             + "    x\n"
		             + " xxxx\n"
		             + " x   \n"
		             + " xxxx";

		String maze3 = "xxxxx\n"
		             + "    x\n"
		             + "xxx x\n"
		             + "x xxx\n"
		             + "x    \n"
		             + "xxxxx";

		String maze4 = "xxxx  \n"
		             + "xx xxx\n"
		             + "x  x  \n"
		             + "x xxxx";

		String maze5 = "xx xx  xxx\n"
		             + "xx x    x \n"
		             + "x   xxxxx \n"
		             + "xx xx x xx\n"
		             + " xxxx x x \n"
		             + "     xxx x\n"
		             + "xxxxx x xx\n"
		             + "xxxxxxxxxx\n"
		             + "xx    x   \n"
		             + "x xxxxxxxx";

		// Q1 - Manual maze runner
		/*
		Robot robot = new Robot(maze1, 0, 0);
		robot.go("E");
		robot.go("E");
		robot.go("S");
		robot.go("S");
		robot.go("E");
		*/

		// Q2 - Automatic maze runner (single path)

		// Robot robot = new Robot(maze2, 0, 0);
		// MazeSolver.findBestPath(robot, maze2);
		
		// Robot robot = new Robot(maze3, 0, 0);
		// MazeSolver.findBestPath(robot, maze3);
		
		// Q3 - General maze solver (multiple paths)
		
		// Robot robot = new Robot(maze4, 0, 0);
		// MazeSolver.findBestPath(robot, maze4);

		Robot robot = new Robot(maze5, 0, 0);
		MazeSolver.findBestPath(robot, maze5);

	}
}