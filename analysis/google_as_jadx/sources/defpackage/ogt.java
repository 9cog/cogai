package defpackage;
/* compiled from: PG */
/* renamed from: ogt  reason: default package */
/* loaded from: classes.dex */
public abstract class ogt extends ogh implements ohs {
    public ogt() {
        super(ogh.b, null, null, null, false);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ogt) {
            ogt ogtVar = (ogt) obj;
            if (d().equals(ogtVar.d()) && this.d.equals(ogtVar.d) && this.e.equals(ogtVar.e) && ogo.i(this.c, ogtVar.c)) {
                return true;
            }
            return false;
        } else if (!(obj instanceof ohs)) {
            return false;
        } else {
            return obj.equals(c());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final ohs h() {
        ohm c = c();
        if (c != this) {
            return (ohs) c;
        }
        throw new ofh();
    }

    public final int hashCode() {
        return (((d().hashCode() * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    public final String toString() {
        ohm c = c();
        if (c != this) {
            return c.toString();
        }
        String str = this.d;
        return "property " + str + " (Kotlin reflection is not available)";
    }

    public ogt(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, 1 == i);
    }
}
