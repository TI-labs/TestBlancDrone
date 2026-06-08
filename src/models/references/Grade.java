package models.references;

public enum Grade {
    SERGENT("SGT","OR-5"),
    SERGENT_CHEF("SCH","OR-6"),
    ADJUDANT("ADJ","OR-7"),
    ADJUDANT_CHEF("ADC","OR-8"),
    MAJOR("MAJ","OR-9");

    private final String Trigramme;
    private final String Code_Otan;


    Grade(String trigramme, String CodeOtan) {
        this.Trigramme = trigramme;
        this.Code_Otan = CodeOtan;
    }
}
