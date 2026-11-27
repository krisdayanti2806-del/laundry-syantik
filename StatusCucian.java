package model;

public enum StatusCucian {
    DITERIMA("Diterima"),
    DIPROSES("Diproses"),
    SELESAI("Selesai"),
    DIAMBIL("Diambil");

    private final String label;

    StatusCucian(String label) {
        this.label = label;
    }

    @Override
    public String toString() {
        return label;
    }
}
