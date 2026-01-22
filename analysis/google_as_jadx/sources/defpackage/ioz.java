package defpackage;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: ioz  reason: default package */
/* loaded from: classes.dex */
public final class ioz implements imj {
    private final iox a;

    public ioz(iox ioxVar) {
        this.a = ioxVar;
    }

    @Override // defpackage.imj
    public final void v(PrintWriter printWriter, final boolean z) {
        printWriter.println("## Selected packs table");
        imp a = imq.a();
        a.b('|');
        imo a2 = ina.a();
        a.a = "name";
        a.e(20);
        a2.b(a.a());
        a.a = "selected";
        a2.b(a.a());
        a2.b = "-Empty-";
        try {
            for (String str : this.a.b()) {
                a2.c(str, ina.h(this.a.c(str), new kza() { // from class: ioy
                    @Override // defpackage.kza
                    public final Object a(Object obj) {
                        ilz ilzVar = (ilz) obj;
                        if (z) {
                            return ilzVar.b().e();
                        }
                        return ilzVar.b().toString();
                    }
                }));
            }
            a2.a().m(printWriter);
        } catch (IOException e) {
            printWriter.printf(Locale.US, "Error reading selected packs table: %s\n", e);
        }
    }
}
