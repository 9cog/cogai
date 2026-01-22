package defpackage;
/* compiled from: PG */
/* renamed from: dyu  reason: default package */
/* loaded from: classes.dex */
public final class dyu extends dyt {
    private volatile transient int c;
    private volatile transient boolean d;

    public dyu(Class cls, String str) {
        super(cls, str);
    }

    @Override // defpackage.dyt
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof dyu) && hashCode() == obj.hashCode()) {
            if (this != obj) {
                if (obj instanceof dyt) {
                    dyt dytVar = (dyt) obj;
                    if (!this.a.equals(dytVar.a) || !this.b.equals(dytVar.b)) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.dyt
    public final int hashCode() {
        if (!this.d) {
            synchronized (this) {
                if (!this.d) {
                    this.c = ((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode();
                    this.d = true;
                }
            }
        }
        return this.c;
    }
}
