class Student {
    private String name;
    private int rollNumber;
    private int marks;
    // Student(String name,int rollNumber,int marks){
    // this.name=name;
    // this.rollNumber=rollNumber;
    // this.marks=marks;

    // }

    void setName(String name) {
        this.name = name;
    }

    String getName() {
        return this.name;
    }

    void setRolll(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    int getRoll() {
        return this.rollNumber;
    }

    void setMarks(int marks) {
        this.marks = marks;
    }

    int getMarks() {
        return this.marks;
    }

    public static void main(String[] args) {
        Student ob = new Student();
        ob.setName("iswarya");
        ob.setRolll(22491);
        ob.setMarks(80);
        System.out.println(ob.getName());
        System.out.println(ob.getRoll());
        System.out.println(ob.getMarks());
    }

}
