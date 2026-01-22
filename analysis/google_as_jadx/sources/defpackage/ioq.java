package defpackage;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: ioq  reason: default package */
/* loaded from: classes.dex */
public final class ioq implements imj {
    private final idq a;

    public ioq(idq idqVar) {
        this.a = idqVar;
    }

    @Override // defpackage.imj
    public final void v(PrintWriter printWriter, final boolean z) {
        String str;
        Long valueOf;
        String e;
        printWriter.println("## Pending download queue:");
        imp a = imq.a();
        a.b('|');
        imo a2 = ina.a();
        a.a = "id";
        a.d(30);
        a2.b(a.a());
        a.a = "p";
        a2.b(a.a());
        a.d(40);
        a.a = "urls";
        a2.b(a.a());
        a.a = "start";
        a2.b(a.a());
        a.a = "constr.";
        a2.b(a.a());
        a.a = "flags";
        a2.b(a.a());
        a.d(40);
        a.a = "path";
        a2.b(a.a());
        a.d(40);
        a.a = "failure";
        a2.b(a.a());
        a.a = "next retry";
        a2.b(a.a());
        a.a = "retry #";
        a2.b(a.a());
        a.a = "exp";
        a2.b(a.a());
        a2.b = "-There are no pending downloads-";
        try {
            Iterator it = this.a.b(true).iterator();
            while (it.hasNext()) {
                iom iomVar = (iom) it.next();
                long j = iomVar.e;
                final String str2 = ((ikq) iomVar.f()).a;
                String l = iomVar.l();
                String g = ina.g(new File(iomVar.k()));
                if (z) {
                    l = ina.k(str2, l);
                }
                String str3 = l;
                Integer valueOf2 = Integer.valueOf(iomVar.a());
                String h = ina.h(iomVar.i(), new kza() { // from class: iop
                    @Override // defpackage.kza
                    public final Object a(Object obj) {
                        String str4 = (String) obj;
                        if (z) {
                            return ina.k(str2, str4);
                        }
                        return str4;
                    }
                });
                String e2 = ina.e(iomVar.c());
                Iterator it2 = it;
                String c = ina.c(iomVar.q(), iomVar.o(), iomVar.p(), iomVar.n());
                String m = ina.m(iomVar.b());
                if (z) {
                    g = ina.k(str2, g);
                }
                String str4 = g;
                String str5 = iomVar.d;
                if (j == 0) {
                    str = "";
                } else {
                    str = ina.e(j);
                }
                long j2 = iomVar.f;
                if (j2 == 0) {
                    valueOf = "";
                } else {
                    valueOf = Long.valueOf(j2);
                }
                if (iomVar.d() == 0) {
                    e = "never";
                } else {
                    e = ina.e(iomVar.c() + iomVar.d());
                }
                a2.c(str3, valueOf2, h, e2, c, m, str4, str5, str, valueOf, e);
                it = it2;
            }
            a2.a().m(printWriter);
        } catch (IOException e3) {
            printWriter.printf(Locale.US, "Error reading selected packs table: %s\n", e3);
        }
    }
}
