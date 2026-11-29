class Student{
    private int student_id;
    private String student_name;
    private int age;
    private String department;
    Student(int student_id,String student_name,int age ,String department){
        this.student_id=student_id;
        this.student_name=student_name;
        this.age=age;
        this.department=department;

    }
    public int getstudentid(){
        return student_id;
    }
    public void setstudentid(int id){
        student_id=id;
    }

    public String getstudentname(){
        return student_name;

    }
    public void setstudentname(String name){
        student_name=name;
    }
    public int getAge(){
        return age;
    }
    public void setAge(int a){
        age=a;
    }

    public String getdepartment(){
        return department;
    }
    public void setdepartment(String dep){
        department=dep;
    }
}