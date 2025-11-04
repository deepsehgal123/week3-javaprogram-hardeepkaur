package week6javahomework;

public class WallArea {


        // Fields (instance variables)
        private double width;
        private double height;

        // 1️⃣ No-argument constructor
        public WallArea() {
            this.width = 0;
            this.height = 0;
        }

        // 2️⃣ Constructor with width and height parameters
        public WallArea (double width, double height) {
            // Initialize width and height with validation
            if (width < 0) {
                this.width = 0;
            } else {
                this.width = width;
            }

            if (height < 0) {
                this.height = 0;
            } else {
                this.height = height;
            }
        }

        // 3️⃣ Getter for width
        public double getWidth() {
            return width;
        }

        // 4️⃣ Getter for height
        public double getHeight() {
            return height;
        }

        // 5️⃣ Setter for width
        public void setWidth(double width) {
            if (width < 0) {
                this.width = 0;
            } else {
                this.width = width;
            }
        }

        // 6️⃣ Setter for height
        public void setHeight(double height) {
            if (height < 0) {
                this.height = 0;
            } else {
                this.height = height;
            }
        }

        // 7️⃣ Method to calculate area
        public double getArea() {
            return width * height;
        }

        // Main method for testing
        public static void main(String[] args) {
            WallArea wall = new WallArea(5, 4);
            System.out.println("area= " + wall.getArea());

            wall.setHeight(-1.5);
            System.out.println("width= " + wall.getWidth());
            System.out.println("height= " + wall.getHeight());
            System.out.println("area= " + wall.getArea());
        }
    }


