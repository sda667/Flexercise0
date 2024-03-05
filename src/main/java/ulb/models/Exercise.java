package ulb.models;

public class Exercise {
    private String name;
    private String description;
    private String difficulty;

    public Exercise(String name, String description, String difficulty){
        this.name = name;
        this.description = description;
        this.difficulty = difficulty;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
}
