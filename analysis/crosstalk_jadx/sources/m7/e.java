package m7;
/* loaded from: classes.dex */
public final class e implements AutoCloseable {
    private e(String str) {
        a(str);
    }

    public static void a(String str) {
        y1.b.c(c(str));
    }

    public static void b(String str, int i10) {
        y1.b.a(c(str), i10);
    }

    private static String c(String str) {
        if (str.length() < 124) {
            return str;
        }
        return str.substring(0, 124) + "...";
    }

    public static void g() {
        y1.b.f();
    }

    public static void h(String str, int i10) {
        y1.b.d(c(str), i10);
    }

    public static e i(String str) {
        return new e(str);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        g();
    }
}
