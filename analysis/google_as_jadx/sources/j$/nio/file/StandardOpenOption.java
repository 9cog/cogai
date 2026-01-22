package j$.nio.file;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class StandardOpenOption implements x {
    public static final StandardOpenOption APPEND;
    public static final StandardOpenOption CREATE;
    public static final StandardOpenOption CREATE_NEW;
    public static final StandardOpenOption DELETE_ON_CLOSE;
    public static final StandardOpenOption DSYNC;
    public static final StandardOpenOption READ;
    public static final StandardOpenOption SPARSE;
    public static final StandardOpenOption SYNC;
    public static final StandardOpenOption TRUNCATE_EXISTING;
    public static final StandardOpenOption WRITE;
    private static final /* synthetic */ StandardOpenOption[] a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [j$.nio.file.StandardOpenOption, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r11v1, types: [j$.nio.file.StandardOpenOption, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r12v1, types: [j$.nio.file.StandardOpenOption, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r13v1, types: [j$.nio.file.StandardOpenOption, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r14v1, types: [j$.nio.file.StandardOpenOption, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r15v1, types: [j$.nio.file.StandardOpenOption, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [j$.nio.file.StandardOpenOption, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [j$.nio.file.StandardOpenOption, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [j$.nio.file.StandardOpenOption, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v2, types: [j$.nio.file.StandardOpenOption, java.lang.Enum] */
    static {
        ?? r10 = new Enum("READ", 0);
        READ = r10;
        ?? r11 = new Enum("WRITE", 1);
        WRITE = r11;
        ?? r12 = new Enum("APPEND", 2);
        APPEND = r12;
        ?? r13 = new Enum("TRUNCATE_EXISTING", 3);
        TRUNCATE_EXISTING = r13;
        ?? r14 = new Enum("CREATE", 4);
        CREATE = r14;
        ?? r15 = new Enum("CREATE_NEW", 5);
        CREATE_NEW = r15;
        ?? r5 = new Enum("DELETE_ON_CLOSE", 6);
        DELETE_ON_CLOSE = r5;
        ?? r4 = new Enum("SPARSE", 7);
        SPARSE = r4;
        ?? r3 = new Enum("SYNC", 8);
        SYNC = r3;
        ?? r2 = new Enum("DSYNC", 9);
        DSYNC = r2;
        a = new StandardOpenOption[]{r10, r11, r12, r13, r14, r15, r5, r4, r3, r2};
    }

    public static StandardOpenOption valueOf(String str) {
        return (StandardOpenOption) Enum.valueOf(StandardOpenOption.class, str);
    }

    public static StandardOpenOption[] values() {
        return (StandardOpenOption[]) a.clone();
    }
}
