package defpackage;
/* compiled from: PG */
/* renamed from: ikq  reason: default package */
/* loaded from: classes.dex */
public final class ikq extends ily {
    public final String a;
    public final String b;
    private volatile transient String d;

    public ikq(String str, String str2) {
        if (str != null) {
            this.a = str;
            if (str2 != null) {
                this.b = str2;
                return;
            }
            throw new NullPointerException("Null name");
        }
        throw new NullPointerException("Null namespace");
    }

    @Override // defpackage.ily
    public final String a() {
        return this.b;
    }

    @Override // defpackage.ily
    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ily) {
            ily ilyVar = (ily) obj;
            if (this.a.equals(ilyVar.b()) && this.b.equals(ilyVar.a())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    @Override // defpackage.ily
    public final String toString() {
        if (this.d == null) {
            synchronized (this) {
                if (this.d == null) {
                    this.d = ily.g(this.a, this.b);
                    if (this.d == null) {
                        throw new NullPointerException("toString() cannot return null");
                    }
                }
            }
        }
        return this.d;
    }
}
