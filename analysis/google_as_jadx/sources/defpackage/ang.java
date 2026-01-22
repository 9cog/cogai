package defpackage;

import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: ang  reason: default package */
/* loaded from: classes.dex */
public final class ang {
    public static final ang a = new ang(anc.b, anf.b, anf.b);
    public final anc b;
    public final anf c;
    public final anf d;

    static {
        new ang(anc.b, anf.b, anf.c);
        new ang(anc.a, anf.c, anf.b);
        new ang(anc.d, anf.b, anf.c);
        new ang(anc.c, anf.c, anf.b);
    }

    public ang(anc ancVar, anf anfVar, anf anfVar2) {
        ogo.e(ancVar, "alignment");
        ogo.e(anfVar, "width");
        ogo.e(anfVar2, "height");
        this.b = ancVar;
        this.c = anfVar;
        this.d = anfVar2;
    }

    public static final aok c(aol aolVar) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : aolVar.a) {
            if (obj instanceof aok) {
                arrayList.add(obj);
            }
        }
        if (arrayList.size() == 1) {
            return (aok) arrayList.get(0);
        }
        return null;
    }

    public final boolean a(aol aolVar) {
        if (!ogo.i(this.d, anf.c)) {
            return false;
        }
        aok c = c(aolVar);
        if (c != null && ogo.i(c.b(), aoh.b) && !obr.P(anc.a, anc.c).contains(this.b)) {
            return false;
        }
        return true;
    }

    public final boolean b(aol aolVar) {
        if (!ogo.i(this.c, anf.c)) {
            return false;
        }
        aok c = c(aolVar);
        if (c != null && ogo.i(c.b(), aoh.a) && !obr.P(anc.b, anc.d).contains(this.b)) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ang)) {
            return false;
        }
        ang angVar = (ang) obj;
        if (ogo.i(this.b, angVar.b) && ogo.i(this.c, angVar.c) && ogo.i(this.d, angVar.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((this.b.e * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    public final String toString() {
        return "Bounds:{alignment=" + this.b + ", width=" + this.c + ", height=" + this.d + '}';
    }
}
