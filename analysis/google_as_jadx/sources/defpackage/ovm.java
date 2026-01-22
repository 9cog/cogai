package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
/* compiled from: PG */
/* renamed from: ovm  reason: default package */
/* loaded from: classes.dex */
public final class ovm implements ouz {
    public final otm a;
    public final oup b;
    public final oyl c;
    public final oyk d;
    public int e;
    public final ovf f;
    public oth g;

    public ovm(otm otmVar, oup oupVar, oyl oylVar, oyk oykVar) {
        ogo.e(oylVar, "source");
        ogo.e(oykVar, "sink");
        this.a = otmVar;
        this.b = oupVar;
        this.c = oylVar;
        this.d = oykVar;
        this.f = new ovf(oylVar);
    }

    public static final void l(oyp oypVar) {
        ozk ozkVar = oypVar.a;
        oypVar.a = ozk.j;
        ozkVar.k();
        ozkVar.l();
    }

    private static final boolean m(ots otsVar) {
        return ogy.A("chunked", ots.a(otsVar, "Transfer-Encoding"));
    }

    @Override // defpackage.ouz
    public final long a(ots otsVar) {
        if (!ova.b(otsVar)) {
            return 0L;
        }
        if (m(otsVar)) {
            return -1L;
        }
        return oty.i(otsVar);
    }

    @Override // defpackage.ouz
    public final otr b(boolean z) {
        int i = this.e;
        if (i != 1 && i != 2 && i != 3) {
            throw new IllegalStateException(a.ak(i, "state: "));
        }
        try {
            ove D = nxl.D(this.f.a());
            otr otrVar = new otr();
            otrVar.e(D.a);
            otrVar.a = D.b;
            otrVar.d(D.c);
            otrVar.c(this.f.b());
            if (z && D.b == 100) {
                return null;
            }
            int i2 = D.b;
            if (i2 != 100 && (i2 < 102 || i2 >= 200)) {
                this.e = 4;
                return otrVar;
            }
            this.e = 3;
            return otrVar;
        } catch (EOFException e) {
            throw new IOException("unexpected end of stream on ".concat(this.b.a.a.i.e()), e);
        }
    }

    @Override // defpackage.ouz
    public final oup c() {
        return this.b;
    }

    @Override // defpackage.ouz
    public final ozg d(otp otpVar, long j) {
        ogo.e(otpVar, "request");
        otq otqVar = otpVar.d;
        if (ogy.A("chunked", otpVar.a("Transfer-Encoding"))) {
            int i = this.e;
            if (i == 1) {
                this.e = 2;
                return new ovh(this);
            }
            throw new IllegalStateException(a.ak(i, "state: "));
        } else if (j != -1) {
            int i2 = this.e;
            if (i2 == 1) {
                this.e = 2;
                return new ovk(this);
            }
            throw new IllegalStateException(a.ak(i2, "state: "));
        } else {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
    }

    @Override // defpackage.ouz
    public final ozi e(ots otsVar) {
        if (!ova.b(otsVar)) {
            return j(0L);
        }
        if (m(otsVar)) {
            otp otpVar = otsVar.a;
            int i = this.e;
            if (i == 4) {
                otj otjVar = otpVar.a;
                this.e = 5;
                return new ovi(this, otjVar);
            }
            throw new IllegalStateException(a.ak(i, "state: "));
        }
        long i2 = oty.i(otsVar);
        if (i2 != -1) {
            return j(i2);
        }
        int i3 = this.e;
        if (i3 == 4) {
            this.e = 5;
            this.b.e();
            return new ovl(this);
        }
        throw new IllegalStateException(a.ak(i3, "state: "));
    }

    @Override // defpackage.ouz
    public final void f() {
        this.b.b();
    }

    @Override // defpackage.ouz
    public final void g() {
        this.d.flush();
    }

    @Override // defpackage.ouz
    public final void h() {
        this.d.flush();
    }

    @Override // defpackage.ouz
    public final void i(otp otpVar) {
        ogo.e(otpVar, "request");
        Proxy.Type type = this.b.a.b.type();
        ogo.d(type, "type(...)");
        ogo.e(otpVar, "request");
        ogo.e(type, "proxyType");
        StringBuilder sb = new StringBuilder();
        sb.append(otpVar.b);
        sb.append(' ');
        if (!otpVar.a.e && type == Proxy.Type.HTTP) {
            sb.append(otpVar.a);
        } else {
            sb.append(nxl.E(otpVar.a));
        }
        sb.append(" HTTP/1.1");
        k(otpVar.c, sb.toString());
    }

    public final ozi j(long j) {
        int i = this.e;
        if (i == 4) {
            this.e = 5;
            return new ovj(this, j);
        }
        throw new IllegalStateException(a.ak(i, "state: "));
    }

    public final void k(oth othVar, String str) {
        int i = this.e;
        if (i == 0) {
            oyk oykVar = this.d;
            oykVar.S(str);
            oykVar.S("\r\n");
            int a = othVar.a();
            for (int i2 = 0; i2 < a; i2++) {
                oyk oykVar2 = this.d;
                oykVar2.S(othVar.c(i2));
                oykVar2.S(": ");
                oykVar2.S(othVar.d(i2));
                oykVar2.S("\r\n");
            }
            this.d.S("\r\n");
            this.e = 1;
            return;
        }
        throw new IllegalStateException(a.ak(i, "state: "));
    }
}
