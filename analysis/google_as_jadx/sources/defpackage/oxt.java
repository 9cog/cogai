package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: oxt  reason: default package */
/* loaded from: classes.dex */
public final class oxt extends oxy {
    final oyj a;
    long b;

    public oxt(long j) {
        oyj oyjVar = new oyj();
        this.a = oyjVar;
        this.b = -1L;
        e(oyjVar, j);
    }

    @Override // defpackage.oxy, defpackage.otq
    public final long a() {
        return this.b;
    }

    @Override // defpackage.otq
    public final void b(oyk oykVar) {
        oyj oyjVar = this.a;
        oyjVar.D(((oza) oykVar).b, 0L, oyjVar.b);
    }

    @Override // defpackage.oxy
    public final otp d(otp otpVar) {
        if (otpVar.a("Content-Length") != null) {
            return otpVar;
        }
        this.e.close();
        this.b = this.a.b;
        oto otoVar = new oto(otpVar);
        otoVar.d("Transfer-Encoding");
        otoVar.b("Content-Length", Long.toString(this.a.b));
        return otoVar.a();
    }
}
