public class ScoreUtil {
    // 及格分数线常量
    public static final int PASS_SCORE = 60;

    public static void main(String[] args) {
        int chineseScore = 90;
        int mathScore = 80;
        // 计算两门科目总成绩
        int totalScore = chineseScore + mathScore;
        System.out.println(totalScore);
    }
}