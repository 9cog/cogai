package j$.nio.file;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.nio.file.q  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class EnumC0026q {
    public static final EnumC0026q END_DIRECTORY;
    public static final EnumC0026q ENTRY;
    public static final EnumC0026q START_DIRECTORY;
    private static final /* synthetic */ EnumC0026q[] a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [j$.nio.file.q, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v1, types: [j$.nio.file.q, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v1, types: [j$.nio.file.q, java.lang.Enum] */
    static {
        ?? r3 = new Enum("START_DIRECTORY", 0);
        START_DIRECTORY = r3;
        ?? r4 = new Enum("END_DIRECTORY", 1);
        END_DIRECTORY = r4;
        ?? r5 = new Enum("ENTRY", 2);
        ENTRY = r5;
        a = new EnumC0026q[]{r3, r4, r5};
    }

    public static EnumC0026q valueOf(String str) {
        return (EnumC0026q) Enum.valueOf(EnumC0026q.class, str);
    }

    public static EnumC0026q[] values() {
        return (EnumC0026q[]) a.clone();
    }
}
