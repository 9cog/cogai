package defpackage;
/* compiled from: PG */
/* renamed from: ouv  reason: default package */
/* loaded from: classes.dex */
public final class ouv implements otk {
    private final osz a;

    public ouv(osz oszVar) {
        this.a = oszVar;
    }

    @Override // defpackage.otk
    public final ots a(ovb ovbVar) {
        otu otuVar;
        otp otpVar = ovbVar.b;
        oto otoVar = new oto(otpVar);
        otq otqVar = otpVar.d;
        if (otqVar != null) {
            long a = otqVar.a();
            if (a != -1) {
                otoVar.b("Content-Length", String.valueOf(a));
                otoVar.d("Transfer-Encoding");
            } else {
                otoVar.b("Transfer-Encoding", "chunked");
                otoVar.d("Content-Length");
            }
        }
        boolean z = false;
        if (otpVar.a("Host") == null) {
            otoVar.b("Host", oty.l(otpVar.a, false));
        }
        if (otpVar.a("Connection") == null) {
            otoVar.b("Connection", "Keep-Alive");
        }
        if (otpVar.a("Accept-Encoding") == null && otpVar.a("Range") == null) {
            otoVar.b("Accept-Encoding", "gzip");
            z = true;
        }
        otj otjVar = otpVar.a;
        if (otpVar.a("User-Agent") == null) {
            otoVar.b("User-Agent", "okhttp/4.12.0");
        }
        ots a2 = ovbVar.a(otoVar.a());
        ova.a(this.a, otpVar.a, a2.f);
        otr otrVar = new otr(a2);
        otrVar.f(otpVar);
        if (z && ogy.A("gzip", ots.a(a2, "Content-Encoding")) && ova.b(a2) && (otuVar = a2.g) != null) {
            oyq oyqVar = new oyq(otuVar.b());
            ftc e = a2.f.e();
            e.X("Content-Encoding");
            e.X("Content-Length");
            otrVar.c(e.T());
            ots.a(a2, "Content-Type");
            otrVar.c = new ovc(-1L, new ozc(oyqVar));
        }
        return otrVar.a();
    }
}
