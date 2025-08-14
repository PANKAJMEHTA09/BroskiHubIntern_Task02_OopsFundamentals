package Task2;

public class Ourstudent {

    int id;
    String name;
    int grade;

    public Ourstudent(int id, String name, int grade){
        this.id=id;
        this.name=name;
        this.grade=grade;

    }

    @Override
    public String toString(){
        return id+ name+ grade;
    }

}
