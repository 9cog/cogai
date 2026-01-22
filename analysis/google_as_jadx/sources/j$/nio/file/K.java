package j$.nio.file;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class K implements InterfaceC0013d {
    public static final K ATOMIC_MOVE;
    public static final K COPY_ATTRIBUTES;
    public static final K REPLACE_EXISTING;
    private static final /* synthetic */ K[] a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Enum, j$.nio.file.K] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Enum, j$.nio.file.K] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Enum, j$.nio.file.K] */
    static {
        ?? r3 = new Enum("REPLACE_EXISTING", 0);
        REPLACE_EXISTING = r3;
        ?? r4 = new Enum("COPY_ATTRIBUTES", 1);
        COPY_ATTRIBUTES = r4;
        ?? r5 = new Enum("ATOMIC_MOVE", 2);
        ATOMIC_MOVE = r5;
        a = new K[]{r3, r4, r5};
    }

    public static K valueOf(String str) {
        return (K) Enum.valueOf(K.class, str);
    }

    public static K[] values() {
        return (K[]) a.clone();
    }
}
