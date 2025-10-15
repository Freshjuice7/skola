import java.util.ArrayList;
public class DatabazeStudentu {
    ArrayList<Student> student = new ArrayList<Student>();

        public void pridej(int id, String name, double prumer) throws DuplicateStudentException{

            if(student.size() == 0){
                Student studenti = new Student(id, name, prumer);
                student.add(studenti);
            }
            else{
                for(int i = 0; i < student.size(); i++){
                    if(student.get(i).getId() == id){
                        throw new DuplicateStudentException("Duplicate student");
                    }
                }
                Student studenti = new Student(id, name, prumer);
                student.add(studenti);
            }

        }


        public void vypis(){
           for(Student student2 : student){
               System.out.println("ID: " +student2.getId());
               System.out.println("Jméno: " +student2.getName());
               System.out.println("Průměr: " +student2.getPrumer());
               System.out.println("--------------------");
           }
        }

        public void najdi(int id) throws StudentNotFoundException{
            boolean found = false;
            for(int i = 0; i < student.size(); i++){
                if(student.get(i).getId() == id){
                    System.out.println("student Nalezen");
                    found = true;
                }


                }
            if(found == false){
                throw new StudentNotFoundException("Student not found");
            }
        }

}
