class Student {
    private int id;
    private String name;
    private int age;
    private String course;

    public Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public int getId() { return id; }

    public String toFileString() {
        return id + "," + name + "," + age + "," + course;
    }

    public static Student fromFileString(String line) {
        String[] data = line.split(",");
        return new Student(
            Integer.parseInt(data[0]),
            data[1],
            Integer.parseInt(data[2]),
            data[3]
        );
    }

    public void display() {
        System.out.println(
            "ID: " + id +
            ", Name: " + name +
            ", Age: " + age +
            ", Course: " + course
        );
    }
}