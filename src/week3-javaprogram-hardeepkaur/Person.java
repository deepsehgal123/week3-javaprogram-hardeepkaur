package week6javahomework;

public class Person {

    // Fields (Instance Variables)
        private String firstName;
        private String lastName;
        private int age;

        // 1️⃣ Getter for firstName
        public String getFirstName() {
            return firstName;
        }

        // 2️⃣ Getter for lastName
        public String getLastName() {
            return lastName;
        }

        // 3️⃣ Getter for age
        public int getAge() {
            return age;
        }

        // 4️⃣ Setter for firstName
        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        // 5️⃣ Setter for lastName
        public void setLastName(String lastName) {
            this.lastName = lastName;
        }

        // 6️⃣ Setter for age (with validation)
        public void setAge(int age) {
            if (age < 0 || age > 100) {
                this.age = 0;
            } else {
                this.age = age;
            }
        }

        // 7️⃣ Method to check if person is a teen
        public boolean isTeen() {
            return (age > 12 && age < 20);
        }

        // 8️⃣ Method to get full name
        public String getFullName() {
            if (firstName.isEmpty() && lastName.isEmpty()) {
                return "";
            } else if (firstName.isEmpty()) {
                return lastName;
            } else if (lastName.isEmpty()) {
                return firstName;
            } else {
                return firstName + " " + lastName;
            }
        }

        // Main method for testing
        public static void main(String[] args) {
            Person person = new Person();

            person.setFirstName(""); // firstName is set to empty string
            person.setLastName("");  // lastName is set to empty string
            person.setAge(10);
            System.out.println("fullName= " + person.getFullName());
            System.out.println("teen= " + person.isTeen());

            person.setFirstName("John"); // firstName is set to John
            person.setAge(18);
            System.out.println("fullName= " + person.getFullName());
            System.out.println("teen= " + person.isTeen());

            person.setLastName("Smith"); // lastName is set to Smith
            System.out.println("fullName= " + person.getFullName());
        }
    }


