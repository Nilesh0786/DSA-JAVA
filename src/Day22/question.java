
package Day22;

public class question {

    interface Printable {
        void employee();
    }

    interface Showable {
        int Validate();
    }

    class demo implements Printable, Showable {

        int id, age;
        String name;

        demo(int id, int age, String name) {
            this.age = age;
            this.id = id;
            this.name = name;
        }

        public void employee() {
            if (Validate() == 1) {
                System.out.println("Status: Valid");
                System.out.println("Employee ID: " + id);
                System.out.println("Employee Name: " + name);
                System.out.println("Employee Age: " + age);
            } else {
                System.out.println("Invalid employee details");
            }
        }

        public int Validate() {
            if (age >= 18 && age <= 60 && id > 0) {
                {
                return 1;}
            } else {
                return 0;
            }
        }
    }

    public static void main(String[] args) {

        question q = new question();
        demo d = q.new demo(101, 18, "Nilesh123");

        Printable p = d;
        Showable s = d;

       // System.out.println("Validation: " + s.Validate());
        p.employee();
    }
}
