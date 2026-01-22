package i2;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final String f9686a;

    private b(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f9686a = str;
    }

    public static b b(String str) {
        return new b(str);
    }

    public String a() {
        return this.f9686a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return this.f9686a.equals(((b) obj).f9686a);
        }
        return false;
    }

    public int hashCode() {
        return this.f9686a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Encoding{name=\"" + this.f9686a + "\"}";
    }
}
