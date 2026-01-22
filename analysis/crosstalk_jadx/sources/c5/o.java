package c5;
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f5893a;

    /* renamed from: b  reason: collision with root package name */
    private final int f5894b;

    /* renamed from: c  reason: collision with root package name */
    private final int f5895c;

    private o(Class<?> cls, int i10, int i11) {
        this.f5893a = (Class) a0.c(cls, "Null dependency anInterface.");
        this.f5894b = i10;
        this.f5895c = i11;
    }

    private static String a(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    return "deferred";
                }
                throw new AssertionError("Unsupported injection: " + i10);
            }
            return "provider";
        }
        return "direct";
    }

    public static o g(Class<?> cls) {
        return new o(cls, 1, 0);
    }

    public static o h(Class<?> cls) {
        return new o(cls, 1, 1);
    }

    public static o i(Class<?> cls) {
        return new o(cls, 2, 0);
    }

    public Class<?> b() {
        return this.f5893a;
    }

    public boolean c() {
        return this.f5895c == 2;
    }

    public boolean d() {
        return this.f5895c == 0;
    }

    public boolean e() {
        return this.f5894b == 1;
    }

    public boolean equals(Object obj) {
        if (obj instanceof o) {
            o oVar = (o) obj;
            return this.f5893a == oVar.f5893a && this.f5894b == oVar.f5894b && this.f5895c == oVar.f5895c;
        }
        return false;
    }

    public boolean f() {
        return this.f5894b == 2;
    }

    public int hashCode() {
        return ((((this.f5893a.hashCode() ^ 1000003) * 1000003) ^ this.f5894b) * 1000003) ^ this.f5895c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f5893a);
        sb.append(", type=");
        int i10 = this.f5894b;
        sb.append(i10 == 1 ? "required" : i10 == 0 ? "optional" : "set");
        sb.append(", injection=");
        sb.append(a(this.f5895c));
        sb.append("}");
        return sb.toString();
    }
}
