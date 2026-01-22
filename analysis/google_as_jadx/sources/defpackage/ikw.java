package defpackage;
/* compiled from: PG */
/* renamed from: ikw  reason: default package */
/* loaded from: classes.dex */
public final class ikw extends inc {
    public final String a;
    public final int b;
    private volatile transient String c;

    public ikw(String str, int i) {
        if (str != null) {
            this.a = str;
            this.b = i;
            return;
        }
        throw new NullPointerException("Null name");
    }

    @Override // defpackage.inc
    public final int a() {
        return this.b;
    }

    @Override // defpackage.inc
    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof inc) {
            inc incVar = (inc) obj;
            if (this.a.equals(incVar.b()) && this.b == incVar.a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    @Override // defpackage.inc
    public final String toString() {
        if (this.c == null) {
            synchronized (this) {
                if (this.c == null) {
                    String str = this.a;
                    int i = this.b;
                    this.c = str + "." + i;
                    if (this.c == null) {
                        throw new NullPointerException("toString() cannot return null");
                    }
                }
            }
        }
        return this.c;
    }
}
