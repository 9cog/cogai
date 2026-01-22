package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: ipj  reason: default package */
/* loaded from: classes.dex */
public final class ipj extends ipx {
    private final ily a;
    private final long b;
    private final int c;
    private final int d;
    private final ikz e;
    private volatile transient int f;
    private volatile transient boolean g;
    private volatile transient String h;

    public ipj(ily ilyVar, long j, int i, int i2, ikz ikzVar) {
        this.a = ilyVar;
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = ikzVar;
    }

    @Override // defpackage.ipx
    public final int a() {
        return this.c;
    }

    @Override // defpackage.ipx
    public final int b() {
        return this.d;
    }

    @Override // defpackage.ipx
    public final long c() {
        return this.b;
    }

    @Override // defpackage.ipx
    public final ikz d() {
        return this.e;
    }

    @Override // defpackage.ipx
    public final ily e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ipx) {
            ipx ipxVar = (ipx) obj;
            if (this.a.equals(ipxVar.e()) && this.b == ipxVar.c() && this.c == ipxVar.a() && this.d == ipxVar.b() && this.e.equals(ipxVar.d())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ipx
    public final int f() {
        if (!this.g) {
            synchronized (this) {
                if (!this.g) {
                    this.f = this.e.c(this.c);
                    this.g = true;
                }
            }
        }
        return this.f;
    }

    public final int hashCode() {
        long j = this.b;
        ikz ikzVar = this.e;
        return ((this.d ^ ((((((this.a.hashCode() ^ 1000003) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ this.c) * 1000003)) * 1000003) ^ ikzVar.hashCode();
    }

    @Override // defpackage.ipx
    public final String toString() {
        if (this.h == null) {
            synchronized (this) {
                if (this.h == null) {
                    String obj = this.a.toString();
                    long j = this.b;
                    this.h = "{" + obj + ": " + j + " bytes}";
                    if (this.h == null) {
                        throw new NullPointerException("toString() cannot return null");
                    }
                }
            }
        }
        return this.h;
    }
}
