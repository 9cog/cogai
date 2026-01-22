package defpackage;
/* compiled from: PG */
/* renamed from: aoe  reason: default package */
/* loaded from: classes.dex */
public final class aoe {
    public static final aoe a = new aoe("expandContainers", 0.0f);
    public static final aoe b = xf.n(0.5f);
    public static final aoe c = new aoe("hinge", -1.0f);
    public final float d;
    private final String e;

    public aoe(String str, float f) {
        this.e = str;
        this.d = f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof aoe)) {
            return false;
        }
        aoe aoeVar = (aoe) obj;
        if (this.d == aoeVar.d && ogo.i(this.e, aoeVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + (Float.floatToIntBits(this.d) * 31);
    }

    public final String toString() {
        return this.e;
    }
}
