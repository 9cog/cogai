package x;
/* loaded from: classes.dex */
public final class z {

    /* renamed from: c  reason: collision with root package name */
    public static final z f16055c = new z(0, 0);

    /* renamed from: d  reason: collision with root package name */
    public static final z f16056d = new z(1, 8);

    /* renamed from: e  reason: collision with root package name */
    public static final z f16057e = new z(2, 10);

    /* renamed from: f  reason: collision with root package name */
    public static final z f16058f = new z(3, 10);

    /* renamed from: g  reason: collision with root package name */
    public static final z f16059g = new z(4, 10);

    /* renamed from: h  reason: collision with root package name */
    public static final z f16060h = new z(5, 10);

    /* renamed from: i  reason: collision with root package name */
    public static final z f16061i = new z(6, 10);

    /* renamed from: j  reason: collision with root package name */
    public static final z f16062j = new z(6, 8);

    /* renamed from: a  reason: collision with root package name */
    private final int f16063a;

    /* renamed from: b  reason: collision with root package name */
    private final int f16064b;

    public z(int i10, int i11) {
        this.f16063a = i10;
        this.f16064b = i11;
    }

    private static String c(int i10) {
        switch (i10) {
            case 0:
                return "UNSPECIFIED";
            case 1:
                return "SDR";
            case 2:
                return "HDR_UNSPECIFIED";
            case 3:
                return "HLG";
            case 4:
                return "HDR10";
            case 5:
                return "HDR10_PLUS";
            case 6:
                return "DOLBY_VISION";
            default:
                return "<Unknown>";
        }
    }

    public int a() {
        return this.f16064b;
    }

    public int b() {
        return this.f16063a;
    }

    public boolean d() {
        return e() && b() != 1 && a() == 10;
    }

    public boolean e() {
        return (b() == 0 || b() == 2 || a() == 0) ? false : true;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z) {
            z zVar = (z) obj;
            return this.f16063a == zVar.b() && this.f16064b == zVar.a();
        }
        return false;
    }

    public int hashCode() {
        return ((this.f16063a ^ 1000003) * 1000003) ^ this.f16064b;
    }

    public String toString() {
        return "DynamicRange@" + Integer.toHexString(System.identityHashCode(this)) + "{encoding=" + c(this.f16063a) + ", bitDepth=" + this.f16064b + "}";
    }
}
