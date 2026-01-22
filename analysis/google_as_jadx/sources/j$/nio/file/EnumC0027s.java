package j$.nio.file;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.nio.file.s  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC0027s {
    public static final EnumC0027s FOLLOW_LINKS;
    private static final /* synthetic */ EnumC0027s[] a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [j$.nio.file.s, java.lang.Enum] */
    static {
        ?? r1 = new Enum("FOLLOW_LINKS", 0);
        FOLLOW_LINKS = r1;
        a = new EnumC0027s[]{r1};
    }

    public static EnumC0027s valueOf(String str) {
        return (EnumC0027s) Enum.valueOf(EnumC0027s.class, str);
    }

    public static EnumC0027s[] values() {
        return (EnumC0027s[]) a.clone();
    }
}
