package main.java.com.algo.car;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Task {
    public static void main(String[] args) {
        List<ChildTask> tasks = Arrays.asList(
                new ChildTask("Paint Wing", 3),
                new ChildTask("Install Avionics", 1),
                new ChildTask("Attach Engine", 2),
                new ChildTask("Apply Decals", 3)
        );

        tasks = tasks.stream().sorted(Comparator.comparingInt(ChildTask::getDuration).thenComparing(ChildTask::getName)).toList();

        /*Collections.sort(tasks, (a,b) ->{
            if(a.getDuration() == b.getDuration()){
                return a.getName().compareTo(b.getName());
            }
            return a.getDuration() - b.getDuration();
        });*/

        tasks.forEach(System.out::println);
    }
}

class ChildTask {
    String name;
    int duration;
    ChildTask(String name, int duration ){
        this.name = name;
        this.duration = duration;
    }

    public String getName() {
        return name;
    }

    public int getDuration() {
        return duration;
    }
    @Override
    public String toString() {
        return "ChildTask{" +
                "name='" + name + '\'' +
                ", duration=" + duration +
                '}';
    }
}
