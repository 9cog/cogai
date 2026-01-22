package defpackage;
/* compiled from: PG */
/* renamed from: otr  reason: default package */
/* loaded from: classes.dex */
public final class otr {
    public int a;
    public otg b;
    public otu c;
    public ots d;
    public ots e;
    public ots f;
    public long g;
    public long h;
    public oyz i;
    public ftc j;
    private otp k;
    private otn l;
    private String m;

    public otr() {
        this.a = -1;
        this.j = new ftc(null, null);
    }

    public static final void b(String str, ots otsVar) {
        if (otsVar != null) {
            if (otsVar.g == null) {
                if (otsVar.h == null) {
                    if (otsVar.i == null) {
                        if (otsVar.j != null) {
                            throw new IllegalArgumentException(str.concat(".priorResponse != null"));
                        }
                        return;
                    }
                    throw new IllegalArgumentException(str.concat(".cacheResponse != null"));
                }
                throw new IllegalArgumentException(str.concat(".networkResponse != null"));
            }
            throw new IllegalArgumentException(str.concat(".body != null"));
        }
    }

    public final ots a() {
        int i = this.a;
        if (i >= 0) {
            otp otpVar = this.k;
            if (otpVar != null) {
                otn otnVar = this.l;
                if (otnVar != null) {
                    String str = this.m;
                    if (str != null) {
                        return new ots(otpVar, otnVar, str, i, this.b, this.j.T(), this.c, this.d, this.e, this.f, this.g, this.h, this.i);
                    }
                    throw new IllegalStateException("message == null");
                }
                throw new IllegalStateException("protocol == null");
            }
            throw new IllegalStateException("request == null");
        }
        throw new IllegalStateException(a.ak(i, "code < 0: "));
    }

    public final void c(oth othVar) {
        this.j = othVar.e();
    }

    public final void d(String str) {
        ogo.e(str, "message");
        this.m = str;
    }

    public final void e(otn otnVar) {
        ogo.e(otnVar, "protocol");
        this.l = otnVar;
    }

    public final void f(otp otpVar) {
        ogo.e(otpVar, "request");
        this.k = otpVar;
    }

    public otr(ots otsVar) {
        this.a = -1;
        this.k = otsVar.a;
        this.l = otsVar.b;
        this.a = otsVar.d;
        this.m = otsVar.c;
        this.b = otsVar.e;
        this.j = otsVar.f.e();
        this.c = otsVar.g;
        this.d = otsVar.h;
        this.e = otsVar.i;
        this.f = otsVar.j;
        this.g = otsVar.k;
        this.h = otsVar.l;
        this.i = otsVar.m;
    }
}
