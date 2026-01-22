package f8;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class j {
    private static final /* synthetic */ s7.a $ENTRIES;
    private static final /* synthetic */ j[] $VALUES;
    public static final j PUBLIC = new j("PUBLIC", 0);
    public static final j PROTECTED = new j("PROTECTED", 1);
    public static final j INTERNAL = new j("INTERNAL", 2);
    public static final j PRIVATE = new j("PRIVATE", 3);

    static {
        j[] g10 = g();
        $VALUES = g10;
        $ENTRIES = s7.b.a(g10);
    }

    private j(String str, int i10) {
    }

    private static final /* synthetic */ j[] g() {
        return new j[]{PUBLIC, PROTECTED, INTERNAL, PRIVATE};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) $VALUES.clone();
    }
}
