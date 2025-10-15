public class Student {
    private int id;
    private String name;
    private double prumer;



    Student(int id, String name, double prumer) {
        setId(id);
        setName(name);
        setPrumer(prumer);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("id cannot be negative");
        }
        else{
            this.id = id;
        }

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("name cannot be null");
        }
        else{
            this.name = name;
        }

    }

    public double getPrumer() {
        return prumer;
    }

    public void setPrumer(double prumer) {
        if (prumer < 0) {
            throw new IllegalArgumentException("prumer cannot be negative");
        } else if (prumer > 5) {
            throw new IllegalArgumentException("prumer cannot be greater than 5");
        }
        else {
            this.prumer = prumer;
        }

    }
}
