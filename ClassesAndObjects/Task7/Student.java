public class Student {
    private String name;
    private int mathScore;
    private int physicsScore;
    private int chemistryScore;

    public Student(String name, int mathScore, int physicsScore, int chemistryScore) {
        this.name = name;
        this.mathScore = mathScore;
        this.physicsScore = physicsScore;
        this.chemistryScore = chemistryScore;
    }

    public String getName() {
        return name;
    }

    public double average() {
        return (mathScore + physicsScore + chemistryScore) / 3.0;
    }

    // passed only if every score is at least 50
    public boolean hasPassed() {
        return mathScore >= 50 && physicsScore >= 50 && chemistryScore >= 50;
    }
}
