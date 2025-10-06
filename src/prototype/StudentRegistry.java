package prototype;

import java.util.HashMap;

public class StudentRegistry {

    private HashMap<String, Student> studentMap= new HashMap<>();

    public void register(String key,Student student){
        studentMap.put(key, student);
    }

    public Student getStudent(String key){
        return studentMap.get(key);
    }
}
