package defpackage;
/* compiled from: PG */
/* renamed from: aof  reason: default package */
/* loaded from: classes.dex */
public final class aof {
    public static final String a = "aof";
    private final aoe b;
    private final aoc c;
    private final amy d;
    private final ams e;

    public aof(aoe aoeVar, aoc aocVar, amy amyVar, ams amsVar) {
        ogo.e(aoeVar, "splitType");
        ogo.e(aocVar, "layoutDirection");
        ogo.e(amyVar, "animationParams");
        ogo.e(amsVar, "dividerAttributes");
        this.b = aoeVar;
        this.c = aocVar;
        this.d = amyVar;
        this.e = amsVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aof)) {
            return false;
        }
        aof aofVar = (aof) obj;
        if (ogo.i(this.b, aofVar.b) && ogo.i(this.c, aofVar.c) && ogo.i(this.d, aofVar.d) && ogo.i(this.e, aofVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.b.hashCode() * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    public final String toString() {
        return "aof:{splitType=" + this.b + ", layoutDir=" + this.c + ", animationParams=" + this.d + ", dividerAttributes=" + this.e + " }";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public aof() {
        this(r0, r1, ann.e(r2, r3, r3, r3), ams.a);
        aoe aoeVar = aoe.b;
        aoc aocVar = aoc.a;
        amw amwVar = amw.a;
        amx amxVar = amx.a;
    }
}
