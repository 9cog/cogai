package defpackage;

import java.io.Serializable;
/* compiled from: PG */
/* renamed from: llu  reason: default package */
/* loaded from: classes.dex */
public final class llu extends luy implements Serializable, kzk {
    public static final llu a = new llu(lew.a, leu.a);
    private static final long serialVersionUID = 0;
    final ley b;
    final ley c;

    public llu(ley leyVar, ley leyVar2) {
        this.b = leyVar;
        this.c = leyVar2;
        if (leyVar.compareTo(leyVar2) <= 0 && leyVar != leu.a && leyVar2 != lew.a) {
            return;
        }
        throw new IllegalArgumentException("Invalid range: ".concat(j(leyVar, leyVar2)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }

    public static llu c(Comparable comparable) {
        return new llu(new lex(comparable), leu.a);
    }

    public static llu d(Comparable comparable) {
        return new llu(lew.a, new lev(comparable));
    }

    private static String j(ley leyVar, ley leyVar2) {
        StringBuilder sb = new StringBuilder(16);
        leyVar.f(sb);
        sb.append("..");
        leyVar2.g(sb);
        return sb.toString();
    }

    public final llu e(llu lluVar) {
        ley leyVar;
        ley leyVar2;
        boolean z;
        int compareTo = this.b.compareTo(lluVar.b);
        int compareTo2 = this.c.compareTo(lluVar.c);
        if (compareTo >= 0 && compareTo2 <= 0) {
            return this;
        }
        if (compareTo <= 0 && compareTo2 >= 0) {
            return lluVar;
        }
        if (compareTo >= 0) {
            leyVar = this.b;
        } else {
            leyVar = lluVar.b;
        }
        if (compareTo2 <= 0) {
            leyVar2 = this.c;
        } else {
            leyVar2 = lluVar.c;
        }
        if (leyVar.compareTo(leyVar2) <= 0) {
            z = true;
        } else {
            z = false;
        }
        hgz.ak(z, "intersection is undefined for disconnected ranges %s and %s", this, lluVar);
        return new llu(leyVar, leyVar2);
    }

    @Override // defpackage.kzk
    public final boolean equals(Object obj) {
        if (obj instanceof llu) {
            llu lluVar = (llu) obj;
            if (this.b.equals(lluVar.b) && this.c.equals(lluVar.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.kzk
    /* renamed from: f */
    public final boolean a(Comparable comparable) {
        hgz.at(comparable);
        if (this.b.h(comparable) && !this.c.h(comparable)) {
            return true;
        }
        return false;
    }

    public final boolean g(llu lluVar) {
        if (this.b.compareTo(lluVar.c) <= 0 && lluVar.b.compareTo(this.c) <= 0) {
            return true;
        }
        return false;
    }

    public final boolean h() {
        return this.b.equals(this.c);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.c.hashCode();
    }

    Object readResolve() {
        llu lluVar = a;
        if (equals(lluVar)) {
            return lluVar;
        }
        return this;
    }

    public final String toString() {
        return j(this.b, this.c);
    }
}
