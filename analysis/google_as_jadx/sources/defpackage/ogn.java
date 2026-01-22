package defpackage;
/* compiled from: PG */
/* renamed from: ogn  reason: default package */
/* loaded from: classes.dex */
public class ogn extends ogh implements ogm, ohp {
    private final int a;
    private final int f;

    public ogn(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, 1 == i2);
        this.a = i;
        this.f = 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ogn) {
            ogn ognVar = (ogn) obj;
            if (this.d.equals(ognVar.d) && this.e.equals(ognVar.e)) {
                int i = ognVar.f;
                if (this.a == ognVar.a && ogo.i(this.c, ognVar.c) && ogo.i(d(), ognVar.d())) {
                    return true;
                }
            }
            return false;
        } else if (!(obj instanceof ohp)) {
            return false;
        } else {
            return obj.equals(c());
        }
    }

    @Override // defpackage.ogh
    protected final void f() {
        int i = ogx.a;
    }

    public final int hashCode() {
        int hashCode;
        if (d() == null) {
            hashCode = 0;
        } else {
            hashCode = d().hashCode() * 31;
        }
        return ((hashCode + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    @Override // defpackage.ogm
    public final int i() {
        return this.a;
    }

    public final String toString() {
        ohm c = c();
        if (c != this) {
            return c.toString();
        }
        if ("<init>".equals(this.d)) {
            return "constructor (Kotlin reflection is not available)";
        }
        String str = this.d;
        return "function " + str + " (Kotlin reflection is not available)";
    }

    public ogn(int i, Class cls, String str, String str2, int i2) {
        this(i, b, cls, str, str2, i2);
    }

    public ogn(int i, Object obj, Class cls, String str, String str2) {
        this(i, obj, cls, str, str2, 0);
    }
}
