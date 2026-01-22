package defpackage;
/* compiled from: PG */
/* renamed from: htl  reason: default package */
/* loaded from: classes.dex */
public final class htl {
    public long a;
    public long b;
    public int c;
    public int d;
    public int e;
    public kzi f;
    public kzi g;
    public htj h;
    public pj i;
    public float j;
    public int k;
    public short l;
    public int m;

    public htl() {
        throw null;
    }

    public final void a(htj htjVar) {
        if (htjVar != null) {
            this.h = htjVar;
            return;
        }
        throw new NullPointerException("Null cameraType");
    }

    public final void b(long j) {
        this.a = j;
        this.l = (short) (this.l | 1);
    }

    public final void c(int i) {
        this.k = i;
        this.l = (short) (this.l | 256);
    }

    public htl(byte[] bArr) {
        kyi kyiVar = kyi.a;
        this.f = kyiVar;
        this.g = kyiVar;
    }
}
