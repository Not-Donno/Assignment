import java.io.*;
import java.util.*;

public class ChildList {
    private Child[] children;
    private int count;

    public ChildList(int size) {
        if (size <= 0) {
            size = 50;
        }
        children = new Child[size];
        count = 0;
    }


    public boolean addChild(Child child) {
        if (count >= children.length || getChild(child.getChildName()) != null) {
            return false;
        }
        children[count++] = child;
        return true;
    }

    public Child getChild(String name) {
        for (int i = 0; i < count; i++) {
            if (children[i].getChildName().equalsIgnoreCase(name)) {
                return children[i];
            }
        }
        return null;
    }

    public String showAllChildren() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(children[i].toString()).append("\n");
        }
        return sb.toString();
    }

    public String showAllChildren(int level) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            if (children[i].getLevel() == level) {
                sb.append(children[i].toString()).append("\n");
            }
        }
        return sb.toString();
    }

   public double getAverageScore(int level) {
        double total = 0;
        int found = 0;
        for (int i = 0; i < count; i++) {
            if (children[i].getLevel() == level && children[i].hasTakenQuiz()) {
                total += children[i].getScore();
                found++;
            }
        }
        return found > 0 ? total / found : 0.0;
    }

    public String getChildrenNeedingTutors(double cutoff) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            if (children[i].needsTutor(cutoff)) {
                sb.append(children[i].toString()).append("\n");
            }
        }
        return sb.toString();
    }


    public boolean removeChild(String name) {
        for (int i = 0; i < count; i++) {
           if (children[i].getChildName().equalsIgnoreCase(name)) {
                for (int j = i; j < count - 1; j++) {
                    children[j] = children[j + 1];
                }
                children[--count] = null;
                return true;
            }
        }
        return false;
    }
   public String getTopScorersPerLevel() {
        Map<Integer, Double> topScores = new HashMap<>();
        Map<Integer, List<String>> topScorers = new HashMap<>();

        for (int i = 0; i < count; i++) {
            int level = children[i].getLevel();
            if (children[i].hasTakenQuiz()) {
                double score = children[i].getScore();
                if (!topScores.containsKey(level) || score > topScores.get(level)) {
                    topScores.put(level, score);
                    topScorers.put(level, new ArrayList<>(List.of(children[i].toString())));
                } else if (score == topScores.get(level)) {
                    topScorers.get(level).add(children[i].toString());
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int level : topScorers.keySet()) {
            sb.append("Level ").append(level).append(" Top Scorer(s):\n");
            for (String childInfo : topScorers.get(level)) {
                sb.append(" - ").append(childInfo).append("\n");
            }
        }
        return sb.toString();
    }

    public void saveToFile(String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (int i = 0; i < count; i++) {
                Child c = children[i];
                writer.println(c.getChildName() + "," + c.getLevel() + "," + c.hasTakenQuiz()
                        + "," + c.getScore() + "," + c.getTutorName());
            }
            System.out.println("Data saved to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
    public void loadFromFile(String filename) {
        try (Scanner scanner = new Scanner(new File(filename))) {
            count = 0;
            while (scanner.hasNextLine()) {
                String[] data = scanner.nextLine().split(",");
                if (data.length == 5) {
                    Child child = new Child(data[0], Integer.parseInt(data[1]));
                    if (Boolean.parseBoolean(data[2])) {
                        child.recordScore(Double.parseDouble(data[3]));
                    }
                    child.setTutorName(data[4]);
                    addChild(child);
                }
            }
            System.out.println("Data loaded from " + filename);
        } catch (IOException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }
}

