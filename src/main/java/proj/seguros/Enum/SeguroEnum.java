package proj.seguros.Enum;

public enum SeguroEnum {
    BASICO("Basico"),
    MEDIO("Médio"),
    PRO("Pro");

    private final String displayName;

    SeguroEnum(String displayName){
        this.displayName = displayName;
    }

    public String getDisplayName(){
        return displayName;
    }
}
