package Task2;

import java.util.ArrayList;

public class LogicStudent {
    ArrayList<Ourstudent>arr=new ArrayList<>();

    public void addStudent(Ourstudent st){
        arr.add(st);
    }

    public void removeStudent(int id){
        for(int i=0;i< arr.size();i++){
            if(arr.get(i).id==id){
                arr.remove(i);
            }
            break;

        }
    }


   public void displayOurStudent(){
        for(Ourstudent s: arr){
            System.out.println(s);
        }
   }



}
