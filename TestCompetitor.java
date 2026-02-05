package competitorapp;

public class TestCompetitor {
    
    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("PART 1: TESTING COMPETITOR CLASS");
        System.out.println("=".repeat(70));
        
        // Test 1: Create competitors with different data
        System.out.println("\nTest 1: Creating Competitors");
        System.out.println("-".repeat(70));
        
        Name name1 = new Name("Keith", "John", "Talbot");
        Competitor comp1 = new Competitor(100, name1, Competitor.BEGINNER, "UK");
        
        Name name2 = new Name("Sarah", "Michelle", "Johnson");
        Competitor comp2 = new Competitor(101, name2, Competitor.INTERMEDIATE, "USA");
        
        Name name3 = new Name("Michael", "Chen");
        Competitor comp3 = new Competitor(102, name3, Competitor.ADVANCED, "China");
        
        System.out.println("✓ Three competitors created successfully");
        
        // Test 2: Test getFullDetails method
        System.out.println("\nTest 2: Testing getFullDetails() method");
        System.out.println("-".repeat(70));
        System.out.println(comp1.getFullDetails());
        System.out.println();
        System.out.println(comp2.getFullDetails());
        System.out.println();
        System.out.println(comp3.getFullDetails());
        
        // Test 3: Test getShortDetails method
        System.out.println("\nTest 3: Testing getShortDetails() method");
        System.out.println("-".repeat(70));
        System.out.println(comp1.getShortDetails());
        System.out.println(comp2.getShortDetails());
        System.out.println(comp3.getShortDetails());
        
        // Test 4: Test Name class methods
        System.out.println("\nTest 4: Testing Name class");
        System.out.println("-".repeat(70));
        System.out.println("Full name: " + name1.getFullName());
        System.out.println("Initials: " + name1.getInitials());
        System.out.println("Full name: " + name2.getFullName());
        System.out.println("Initials: " + name2.getInitials());
        System.out.println("Full name: " + name3.getFullName());
        System.out.println("Initials: " + name3.getInitials());
        
        // Test 5: Test getters and setters
        System.out.println("\nTest 5: Testing Getters and Setters");
        System.out.println("-".repeat(70));
        System.out.println("Original ID: " + comp1.getCompetitorID());
        comp1.setCompetitorID(150);
        System.out.println("Modified ID: " + comp1.getCompetitorID());
        
        System.out.println("Original Level: " + comp2.getLevel());
        comp2.setLevel(Competitor.ADVANCED);
        System.out.println("Modified Level: " + comp2.getLevel());
        
        System.out.println("Original Country: " + comp3.getCountry());
        comp3.setCountry("Singapore");
        System.out.println("Modified Country: " + comp3.getCountry());
        
        // Test 6: Test getOverallScore (should return 5 in Part 1)
        System.out.println("\nTest 6: Testing getOverallScore() method");
        System.out.println("-".repeat(70));
        System.out.println("Competitor 1 overall score: " + comp1.getOverallScore());
        System.out.println("Competitor 2 overall score: " + comp2.getOverallScore());
        System.out.println("Competitor 3 overall score: " + comp3.getOverallScore());
        
        // Test 7: Test with scores (Part 2 functionality)
        System.out.println("\nTest 7: Testing with Scores (Part 2)");
        System.out.println("-".repeat(70));
        
        int[] scores1 = {4, 3, 5, 2, 4};
        int[] scores2 = {3, 4, 4, 5, 4};
        int[] scores3 = {5, 5, 4, 4, 5};
        
        Competitor compWithScores1 = new Competitor(200, name1, Competitor.BEGINNER, "UK", scores1);
        Competitor compWithScores2 = new Competitor(201, name2, Competitor.INTERMEDIATE, "USA", scores2);
        Competitor compWithScores3 = new Competitor(202, name3, Competitor.ADVANCED, "China", scores3);
        
        System.out.println(compWithScores1.getFullDetails());
        System.out.println();
        System.out.println(compWithScores2.getShortDetails());
        System.out.println();
        System.out.println(compWithScores3.getShortDetails());
        
        // Test 8: Test getScoreArray method
        System.out.println("\nTest 8: Testing getScoreArray() method");
        System.out.println("-".repeat(70));
        int[] retrievedScores = compWithScores1.getScoreArray();
        System.out.print("Scores for competitor 200: ");
        for (int score : retrievedScores) {
            System.out.print(score + " ");
        }
        System.out.println();
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("ALL TESTS COMPLETED SUCCESSFULLY");
        System.out.println("=".repeat(70));
    }
}
