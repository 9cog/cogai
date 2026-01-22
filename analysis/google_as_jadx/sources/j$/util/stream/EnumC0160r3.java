package j$.util.stream;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.util.stream.r3  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
final class EnumC0160r3 {
    public static final EnumC0160r3 OP;
    public static final EnumC0160r3 SPLITERATOR;
    public static final EnumC0160r3 STREAM;
    public static final EnumC0160r3 TERMINAL_OP;
    public static final EnumC0160r3 UPSTREAM_TERMINAL_OP;
    private static final /* synthetic */ EnumC0160r3[] a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Enum, j$.util.stream.r3] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Enum, j$.util.stream.r3] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Enum, j$.util.stream.r3] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Enum, j$.util.stream.r3] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Enum, j$.util.stream.r3] */
    static {
        ?? r5 = new Enum("SPLITERATOR", 0);
        SPLITERATOR = r5;
        ?? r6 = new Enum("STREAM", 1);
        STREAM = r6;
        ?? r7 = new Enum("OP", 2);
        OP = r7;
        ?? r8 = new Enum("TERMINAL_OP", 3);
        TERMINAL_OP = r8;
        ?? r9 = new Enum("UPSTREAM_TERMINAL_OP", 4);
        UPSTREAM_TERMINAL_OP = r9;
        a = new EnumC0160r3[]{r5, r6, r7, r8, r9};
    }

    public static EnumC0160r3 valueOf(String str) {
        return (EnumC0160r3) Enum.valueOf(EnumC0160r3.class, str);
    }

    public static EnumC0160r3[] values() {
        return (EnumC0160r3[]) a.clone();
    }
}
