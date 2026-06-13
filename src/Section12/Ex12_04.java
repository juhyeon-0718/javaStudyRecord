package Section12;

public class Ex12_04 {
    public static void main(String[] args) {
        // Recipe recipe = new Recipe("최현석"); > 추상클래스라 객체 생성 불가함
        // recipe.info();

        StakeRecipe stakeRecipe = new StakeRecipe("이연복");
        stakeRecipe.info();
        stakeRecipe.grillStake();
    }
}
