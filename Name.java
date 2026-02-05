package competitorapp;

public class Name {
    private String firstName;
    private String middleName;
    private String lastName;
    
    /**
     * Constructor for Name with all three components
     * @param firstName The first name
     * @param middleName The middle name (can be empty)
     * @param lastName The last name
     */
    public Name(String firstName, String middleName, String lastName) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
    }
    
    /**
     * Constructor for Name with only first and last name
     * @param firstName The first name
     * @param lastName The last name
     */
    public Name(String firstName, String lastName) {
        this(firstName, "", lastName);
    }
    
    /**
     * Get the full name as a string
     * @return Full name formatted as "FirstName MiddleName LastName"
     */
    public String getFullName() {
        if (middleName == null || middleName.trim().isEmpty()) {
            return firstName + " " + lastName;
        }
        return firstName + " " + middleName + " " + lastName;
    }
    
    /**
     * Get initials from the name
     * @return Initials in uppercase (e.g., "KJT" for Keith John Talbot)
     */
    public String getInitials() {
        StringBuilder initials = new StringBuilder();
        initials.append(firstName.charAt(0));
        if (middleName != null && !middleName.trim().isEmpty()) {
            initials.append(middleName.charAt(0));
        }
        initials.append(lastName.charAt(0));
        return initials.toString().toUpperCase();
    }
    
    // Getters and Setters
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getMiddleName() {
        return middleName;
    }
    
    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}
