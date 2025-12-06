import java.util.*;

public class MazeSolver {
    // Takes in robot object, which includes the maze, and solves the maze with the most efficient path
    public static void findBestPath(Robot robot, String maze) {
        // Parse maze
        boolean[][] grid = parseMaze(maze);
        Point exit = findExit(grid);

        // BFS queue system to find shortest path (FIFO)
        List<Character> path = bfs(grid, new Point(0, 0), exit);

        // Execute the path using the robot
        for (char direction : path) {
            robot.go(direction);
        }
    }
    
    private static class Point {
        int x;
        int y;
    
        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    
        // Checks if two points are equal
        @Override
        public boolean equals(Object o) {
            if (this == o)
                return true;
            if (o == null || getClass() != o.getClass())
                return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }
        
        // Returns the hash code of the point
        @Override
        public int hashCode() {
            int result = x;
            result = 31 * result + y;
            return result;
        }
    }
    
    private static boolean[][] parseMaze(String maze) {
        String[] rows = maze.split("\n");
        int height = rows.length;
        int width = rows[0].length();
        
        boolean[][] grid = new boolean[width][height];
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width && j < rows[i].length(); j++) {
                grid[j][i] = rows[i].charAt(j) != ' ';
            }
        }
        return grid;
    }

    // Finds the exit of the maze, assuming its at the bottom right
    private static Point findExit(boolean[][] grid) {
        int width = grid.length;
        int height = grid[0].length;

        for (int i = width - 1; i >= 0; i--) {
            for (int j = height - 1; j >= 0; j--) {
                if (grid[i][j]) {
                    return new Point(i, j);
                }
            }
        }
        return null;
    }
    
    private static List<Character> bfs(boolean[][] grid, Point start, Point exit) {
        Queue<Point> queue = new LinkedList<>();
        Map<Point, Point> parent = new HashMap<>();
        Map<Point, Character> direction = new HashMap<>();
        Set<Point> visited = new HashSet<>();

        // Direction mappings
        int[] dx = {0, 1, 0, -1};
        int[] dy = {-1, 0, 1, 0};
        char[] dirs = {'N', 'E', 'S', 'W'};

        // Start BFS from starting point
        queue.add(start);
        visited.add(start);
        parent.put(start, null);

        // BFS main loop
        while (!queue.isEmpty()) {
            Point current = queue.poll();  // Get next point from queue

            // Exit found :)
            if (current.equals(exit)) {
                return reconstructPath(parent, direction, start, exit);
            }

            // Explore all 4 neighbors
            for (int i = 0; i < 4; i++) {
                int nx = current.x + dx[i];
                int ny = current.y + dy[i];
                Point next = new Point(nx, ny);

                // If valid room and not visited yet
                if (isValid(grid, nx, ny) && !visited.contains(next)) {
                    queue.add(next);
                    visited.add(next);
                    parent.put(next, current);
                    direction.put(next, dirs[i]);
                }
            }
        }

        return new ArrayList<>();  // No path found
    }

    // Check if position is valid (in bounds and not a wall)
    private static boolean isValid(boolean[][] grid, int x, int y) {
        return (
            x >= 0 && x < grid.length &&
            y >= 0 && y < grid[0].length &&
            grid[x][y]
        );
    }

    // Reconstruct path from parent pointers
    private static List<Character> reconstructPath(
        Map<Point, Point> parent,
        Map<Point, Character> direction,
        Point start,
        Point end
    ) {
        List<Character> path = new ArrayList<>();
        Point current = end;

        // Walk backwards from exit to start
        while (!current.equals(start)) {
            path.add(0, direction.get(current)); // Add to front
            current = parent.get(current);
        }

        return path;
    }
}
