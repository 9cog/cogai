package defpackage;
/* compiled from: PG */
/* renamed from: amy  reason: default package */
/* loaded from: classes.dex */
public final class amy {
    private final amw a;
    private final amx b;
    private final amx c;
    private final amx d;

    public amy(amw amwVar, amx amxVar, amx amxVar2, amx amxVar3) {
        ogo.e(amwVar, "animationBackground");
        ogo.e(amxVar, "openAnimation");
        ogo.e(amxVar2, "closeAnimation");
        ogo.e(amxVar3, "changeAnimation");
        this.a = amwVar;
        this.b = amxVar;
        this.c = amxVar2;
        this.d = amxVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof amy)) {
            return false;
        }
        amy amyVar = (amy) obj;
        if (ogo.i(this.a, amyVar.a) && ogo.i(this.b, amyVar.b) && ogo.i(this.c, amyVar.c) && ogo.i(this.d, amyVar.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    public final String toString() {
        return "amy:{animationBackground=" + this.a + ", openAnimation=" + this.b + ", closeAnimation=" + this.c + ", changeAnimation=" + this.d + " }";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public amy() {
        this(r0, r1, r1, r1);
        amw amwVar = amw.a;
        amx amxVar = amx.a;
    }
}
