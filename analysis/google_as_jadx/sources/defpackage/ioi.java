package defpackage;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: ioi  reason: default package */
/* loaded from: classes.dex */
public final class ioi implements imj {
    private final ioh a;
    private final pac b;

    public ioi(ioh iohVar, pac pacVar) {
        this.a = iohVar;
        this.b = pacVar;
    }

    @Override // defpackage.imj
    public final void v(PrintWriter printWriter, boolean z) {
        String ilyVar;
        String l;
        Integer valueOf;
        Object valueOf2;
        printWriter.println("## File metadata table");
        imp a = imq.a();
        a.b('|');
        imo a2 = ina.a();
        a.a = "name";
        a2.b(a.a());
        a.a = "gcp";
        a2.b(a.a());
        a.a = "state";
        a2.b(a.a());
        a.a = "last";
        a2.b(a.a());
        a.a = "source";
        a2.b(a.a());
        a.a = "superpack";
        a2.b(a.a());
        a.a = "val";
        a2.b(a.a());
        a.a = "res";
        a2.b(a.a());
        a2.b = "-There are no file metadata entries-";
        try {
            for (iog iogVar : ((ipa) this.a).d(null)) {
                long e = iogVar.e();
                String b = iogVar.f().b();
                String h = iogVar.h();
                if (h == null) {
                    h = "";
                }
                if (z) {
                    ilyVar = iogVar.f().e();
                } else {
                    ilyVar = iogVar.f().toString();
                }
                Integer valueOf3 = Integer.valueOf(iogVar.a());
                if (((ikf) this.b.a).e.s(iogVar.f().b())) {
                    l = "";
                } else {
                    l = ina.l(iogVar.b());
                }
                String e2 = ina.e(iogVar.d());
                if (z) {
                    h = ina.k(b, h);
                }
                if (iogVar.c() == 0) {
                    valueOf = "";
                } else {
                    valueOf = Integer.valueOf(iogVar.c());
                }
                if (z) {
                    valueOf2 = ina.j(b, Long.valueOf(e));
                } else {
                    valueOf2 = Long.valueOf(e);
                }
                a2.c(ilyVar, valueOf3, l, e2, h, b, valueOf, valueOf2);
            }
        } catch (IOException e3) {
            printWriter.printf(Locale.US, "Error reading metadata table: %s\n", e3);
        }
        a2.a().m(printWriter);
    }
}
