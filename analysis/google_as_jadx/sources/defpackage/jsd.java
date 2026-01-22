package defpackage;
/* compiled from: PG */
/* renamed from: jsd  reason: default package */
/* loaded from: classes.dex */
public final class jsd {
    public final int a;
    public final int b;

    public jsd() {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static jsc a() {
        jsc jscVar = new jsc();
        jscVar.b(-1);
        return jscVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jsd)) {
            return false;
        }
        jsd jsdVar = (jsd) obj;
        int i = this.b;
        int i2 = jsdVar.b;
        if (i != 0) {
            if (i == i2 && this.a == jsdVar.a) {
                return true;
            }
            return false;
        }
        throw null;
    }

    public final int hashCode() {
        int i = this.b;
        a.Q(i);
        return this.a ^ ((i ^ 1000003) * 1000003);
    }

    public final String toString() {
        String str;
        int i = this.b;
        if (i != 0) {
            str = Integer.toString(a.z(i));
        } else {
            str = "null";
        }
        return "AppflowStatus{errorType=" + str + ", errorCode=" + this.a + "}";
    }

    public jsd(int i, int i2) {
        this.b = i;
        this.a = i2;
    }
}
