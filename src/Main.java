//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        University u1 = new University();
        u1.setName("MANAS");
        u1.setAddress("OSH 123");
        u1.setSumContarakt(50000);

        University u2 = new University();
        u2.setName("KYRGYZ STATE");
        u2.setAddress("BISHKEK 45");
        u2.setSumContarakt(75000);

        University u3 = new University();
        u3.setName("Ala-Too");
        u3.setAddress("NARYN 7");
        u3.setSumContarakt(60000);

        University[] universities = { u1, u2, u3 };


        School s1 = new School();
        s1.setName("M.OROZBEKOV");
        s1.setAddress("Lenskaya 9");
        s1.setCountOFStudent(1130);

        School s2 = new School();
        s2.setName("SCHOOL #2");
        s2.setAddress("Frunze 21");
        s2.setCountOFStudent(860);

        School s3 = new School();
        s3.setName("SCHOOL #3");
        s3.setAddress("Toktogula 5");
        s3.setCountOFStudent(540);

        School[] schools = { s1, s2, s3 };


        CAR c1 = new CAR();
        c1.setModel("LADA");
        c1.setYear(2023);
        c1.setSell(1000000);

        CAR c2 = new CAR();
        c2.setModel("Toyota");
        c2.setYear(2018);
        c2.setSell(1500000);

        CAR c3 = new CAR();
        c3.setModel("BMW");
        c3.setYear(2020);
        c3.setSell(4000000);

        CAR[] cars = { c1, c2, c3 };


        Person p1 = new Person();
        p1.setName("MAHINA");
        p1.setLastname("AKRAMOVA");
        p1.setAge(15);

        Person p2 = new Person();
        p2.setName("AZIM");
        p2.setLastname("BEKTUR");
        p2.setAge(21);

        Person p3 = new Person();
        p3.setName("AINA");
        p3.setLastname("SADYR");
        p3.setAge(30);

        Person[] people = { p1, p2, p3 };


        System.out.println(" Universities:");
        for (int i = 0; i < universities.length; i++) {
            University u = universities[i];
            System.out.println((i+1) + ". Name: " + u.getName());
            System.out.println("   Address: " + u.getAddress());
            System.out.println("   Contract: " + u.getSumContarakt());
        }

        System.out.println("\n Schools: ");
        for (int i = 0; i < schools.length; i++) {
            School s = schools[i];
            System.out.println((i+1) + ". Name: " + s.getName());
            System.out.println("   Address: " + s.getAddress());
            System.out.println("   Students: " + s.getCountOFStudent());
        }

        System.out.println("\n Cars: ");
        for (int i = 0; i < cars.length; i++) {
            CAR c = cars[i];
            System.out.println((i+1) + ". Model: " + c.getModel());
            System.out.println("   Year: " + c.getYear());
            System.out.println("   Price: " + c.getSell());
        }

        System.out.println("\nPeople:");
        for (int i = 0; i < people.length; i++) {
            Person p = people[i];
            System.out.println((i+1) + ". Name: " + p.getName() + " " + p.getLastname());
            System.out.println("   Age: " + p.getAge());
        }
    }

    }
