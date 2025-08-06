public class Child {
    private String childName;
    private int level;
    private boolean hasTakenQuiz;
    private double score;
    private String tutorName;

    public Child() {
        this.childName = "unknown";
        this.level = 0;
        this.hasTakenQuiz = false;
        this.score = 0.0;
        this.tutorName = "unassigned";
    }

    public Child(String name, int level) {
        if (name != null && !name.trim().isEmpty()) {
            this.childName = name;
        } else {
            this.childName = "unknown";
        }

        if (level >= 1 && level <= 6) {
            this.level = level;
        } else {
            this.level = 0;
        }

        this.hasTakenQuiz = false;
        this.score = 0.0;
        this.tutorName = "unassigned";
    }

    public String getChildName() {
        return childName;
    }

    public int getLevel() {
        return level;
    }

    public boolean hasTakenQuiz() {
        return hasTakenQuiz;
    }

    public double getScore() {
        return score;
    }

    public String getTutorName() {
        return tutorName;
    }

    public void setChildName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.childName = name;
        }
    }

    public void setLevel(int level) {
        if (level >= 1 && level <= 6) {
            this.level = level;
        }
    }

    public void setTutorName(String tutorName) {
        if (tutorName != null && !tutorName.trim().isEmpty()) {
            this.tutorName = tutorName;
        }
    }

    private void setScore(double score) {
        if (score >= 0 && score <= 100) {
            this.score = score;
        }
    }

    private void setHasTakenQuiz(boolean status) {
        this.hasTakenQuiz = status;
    }

    public void recordScore(double score) {
        if (score >= 0 && score <= 100) {
            setScore(score);
            setHasTakenQuiz(true);
        }
    }

    public boolean needsTutor(double cutoff) {
        return hasTakenQuiz && score < cutoff && tutorName.equalsIgnoreCase("unassigned");
    }

    public void upgrade() {
        if (level < 6) {
            level++;
            score = 0.0;
            hasTakenQuiz = false;
        }
    }

    @Override
    public String toString() {
        if (hasTakenQuiz) {
            return childName + ": Level " + level + " with score " + score + ", tutor is " + tutorName;
        } else {
            return childName + ": Level " + level + " has not taken the quiz yet";
        }
    }
}
