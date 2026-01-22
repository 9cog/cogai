package defpackage;
/* compiled from: PG */
/* renamed from: ikr  reason: default package */
/* loaded from: classes.dex */
public final class ikr extends ilz {
    private final ily b;
    private final int c;
    private volatile transient String d;

    public ikr(ily ilyVar, int i) {
        if (ilyVar != null) {
            this.b = ilyVar;
            this.c = i;
            return;
        }
        throw new NullPointerException("Null qualifiedName");
    }

    @Override // defpackage.ilz
    public final int a() {
        return this.c;
    }

    @Override // defpackage.ilz
    public final ily b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ilz) {
            ilz ilzVar = (ilz) obj;
            if (this.b.equals(ilzVar.b()) && this.c == ilzVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c ^ ((this.b.hashCode() ^ 1000003) * 1000003);
    }

    @Override // defpackage.ilz
    public final String toString() {
        if (this.d == null) {
            synchronized (this) {
                if (this.d == null) {
                    kzh kzhVar = new kzh("");
                    kzhVar.b("name", this.b);
                    kzhVar.e("version", this.c);
                    this.d = kzhVar.toString();
                    if (this.d == null) {
                        throw new NullPointerException("toString() cannot return null");
                    }
                }
            }
        }
        return this.d;
    }
}
