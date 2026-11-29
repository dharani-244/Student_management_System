class main{
    public static void main(String[] args) {
        StudentDAO dao=new StudentDAO();

        Student s1=new Student(117,"dharani",20,"ece");
        Student s2=new Student(119, "pranay", 21, "ces");

        dao.insertStudent(s1);
        dao.insertStudent(s2);

        dao.displayStudents();
    }
}