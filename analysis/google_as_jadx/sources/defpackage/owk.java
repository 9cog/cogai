package defpackage;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: owk  reason: default package */
/* loaded from: classes.dex */
public final class owk implements ouz {
    public static final List a = oty.n("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List b = oty.n("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    private final oup c;
    private final ovb d;
    private final owj e;
    private volatile owq f;
    private final otn g;
    private volatile boolean h;

    public owk(otm otmVar, oup oupVar, ovb ovbVar, owj owjVar) {
        otn otnVar;
        this.c = oupVar;
        this.d = ovbVar;
        this.e = owjVar;
        if (otmVar.r.contains(otn.e)) {
            otnVar = otn.e;
        } else {
            otnVar = otn.d;
        }
        this.g = otnVar;
    }

    @Override // defpackage.ouz
    public final long a(ots otsVar) {
        if (!ova.b(otsVar)) {
            return 0L;
        }
        return oty.i(otsVar);
    }

    @Override // defpackage.ouz
    public final otr b(boolean z) {
        owq owqVar = this.f;
        if (owqVar != null) {
            otn otnVar = this.g;
            oth a2 = owqVar.a();
            ogo.e(a2, "headerBlock");
            ogo.e(otnVar, "protocol");
            ftc ftcVar = new ftc(null, null);
            int a3 = a2.a();
            ove oveVar = null;
            for (int i = 0; i < a3; i++) {
                String c = a2.c(i);
                String d = a2.d(i);
                if (ogo.i(c, ":status")) {
                    oveVar = nxl.D("HTTP/1.1 ".concat(String.valueOf(d)));
                } else if (!b.contains(c)) {
                    ftcVar.U(c, d);
                }
            }
            if (oveVar != null) {
                otr otrVar = new otr();
                otrVar.e(otnVar);
                otrVar.a = oveVar.b;
                otrVar.d(oveVar.c);
                otrVar.c(ftcVar.T());
                if (z && otrVar.a == 100) {
                    return null;
                }
                return otrVar;
            }
            throw new ProtocolException("Expected ':status' header not present");
        }
        throw new IOException("stream wasn't created");
    }

    @Override // defpackage.ouz
    public final oup c() {
        return this.c;
    }

    @Override // defpackage.ouz
    public final ozg d(otp otpVar, long j) {
        ogo.e(otpVar, "request");
        owq owqVar = this.f;
        ogo.b(owqVar);
        return owqVar.c();
    }

    @Override // defpackage.ouz
    public final ozi e(ots otsVar) {
        owq owqVar = this.f;
        ogo.b(owqVar);
        return owqVar.g;
    }

    @Override // defpackage.ouz
    public final void f() {
        this.h = true;
        owq owqVar = this.f;
        if (owqVar != null) {
            owqVar.h(ovo.i);
        }
    }

    @Override // defpackage.ouz
    public final void g() {
        owq owqVar = this.f;
        ogo.b(owqVar);
        owqVar.c().close();
    }

    @Override // defpackage.ouz
    public final void h() {
        this.e.e();
    }

    @Override // defpackage.ouz
    public final void i(otp otpVar) {
        boolean z;
        int i;
        owq owqVar;
        ogo.e(otpVar, "request");
        if (this.f == null) {
            boolean z2 = false;
            if (otpVar.d != null) {
                z = true;
            } else {
                z = false;
            }
            ogo.e(otpVar, "request");
            oth othVar = otpVar.c;
            ArrayList arrayList = new ArrayList(othVar.a() + 4);
            arrayList.add(new ovp(ovp.c, otpVar.b));
            arrayList.add(new ovp(ovp.d, nxl.E(otpVar.a)));
            String a2 = otpVar.a("Host");
            if (a2 != null) {
                arrayList.add(new ovp(ovp.f, a2));
            }
            arrayList.add(new ovp(ovp.e, otpVar.a.b));
            int a3 = othVar.a();
            for (int i2 = 0; i2 < a3; i2++) {
                String c = othVar.c(i2);
                Locale locale = Locale.US;
                ogo.d(locale, "US");
                String lowerCase = c.toLowerCase(locale);
                ogo.d(lowerCase, "toLowerCase(...)");
                if (!a.contains(lowerCase) || (ogo.i(lowerCase, "te") && ogo.i(othVar.d(i2), "trailers"))) {
                    arrayList.add(new ovp(lowerCase, othVar.d(i2)));
                }
            }
            owj owjVar = this.e;
            boolean z3 = !z;
            synchronized (owjVar.u) {
                synchronized (owjVar) {
                    if (owjVar.f > 1073741823) {
                        owjVar.f(ovo.h);
                    }
                    if (!owjVar.g) {
                        i = owjVar.f;
                        owjVar.f = i + 2;
                        owqVar = new owq(i, owjVar, z3, false, null);
                        z2 = (!z || owjVar.s >= owjVar.t || owqVar.e >= owqVar.f) ? true : true;
                        if (owqVar.m()) {
                            owjVar.c.put(Integer.valueOf(i), owqVar);
                        }
                    } else {
                        throw new ovn();
                    }
                }
                owjVar.u.f(z3, i, arrayList);
            }
            if (z2) {
                owjVar.u.d();
            }
            this.f = owqVar;
            if (!this.h) {
                owq owqVar2 = this.f;
                ogo.b(owqVar2);
                owqVar2.i.n(this.d.d, TimeUnit.MILLISECONDS);
                owq owqVar3 = this.f;
                ogo.b(owqVar3);
                owqVar3.j.n(this.d.e, TimeUnit.MILLISECONDS);
                return;
            }
            owq owqVar4 = this.f;
            ogo.b(owqVar4);
            owqVar4.h(ovo.i);
            throw new IOException("Canceled");
        }
    }
}
