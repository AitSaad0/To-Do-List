package todolist;

enum TaskState{
    DONE("DONE"), INPROGRESS("IN_PROGRESS"), NOTYET("NOT_YET");
    String name;
    TaskState(String name){
        this.name = name;
    }

    String getName(){
        return name;
    }
    
}


class Task{
    private String name; 
    private String description; 
    private TaskState state = TaskState.NOTYET;

    Task(String name, String description, TaskState state){
        this.name = name; 
        this.description = description;
        this.state = state; 
    }
    
    Task(String name, String description){
        this.name = name; 
        this.description = description;
        this.state = TaskState.NOTYET;
    }
    Task(String name){
        this.name = name; 
        this.description = "No description for this task :)";
        this.state = TaskState.NOTYET;
    }

    Task(){
        this.name = "empty ;)";
        this.description = "No description for this task :)";
        this.state = TaskState.NOTYET;
    }

    void setName(String name){
        this.name = name;
    }

    String getName(){
        return name; 
    }

    void setDescription(String description){
        this.description = description; 

    }


    String getDescription(){
        return description; 
    }

    String getState(){
        return state.getName();
    }

    void setState(TaskState state){
        this.state = state;
    }

}