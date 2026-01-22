package defpackage;
/* compiled from: PG */
/* renamed from: ham  reason: default package */
/* loaded from: classes.dex */
final class ham {
    public final int a;
    private final int b;
    private final int c;
    private final hdg d;

    public ham() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ham) {
            ham hamVar = (ham) obj;
            if (this.d.equals(hamVar.d) && this.b == hamVar.b && this.c == hamVar.c && this.a == hamVar.a) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a ^ ((((((this.d.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c) * 1000003);
    }

    public final String toString() {
        String obj = this.d.toString();
        return "TextNodePattern{rootNode=" + obj + ", depth=" + this.b + ", depthToFullWidth=" + this.c + ", textSize=" + this.a + "}";
    }

    public ham(hdg hdgVar, int i, int i2, int i3) {
        this.d = hdgVar;
        this.b = i;
        this.c = i2;
        this.a = i3;
    }
}
