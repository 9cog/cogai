package defpackage;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: iok  reason: default package */
/* loaded from: classes.dex */
public final class iok implements imj {
    private final ioj a;

    public iok(ioj iojVar) {
        this.a = iojVar;
    }

    @Override // defpackage.imj
    public final void v(PrintWriter printWriter, boolean z) {
        printWriter.println("## Manifest table");
        imp a = imq.a();
        a.b('|');
        imo a2 = ina.a();
        a.a = "name";
        a2.b(a.a());
        a.a = "sync version";
        a2.b(a.a());
        a2.b = "-Empty-";
        try {
            for (inc incVar : this.a.b()) {
                a2.c(incVar.b(), Integer.valueOf(incVar.a()));
            }
            a2.a().m(printWriter);
        } catch (IOException e) {
            printWriter.printf(Locale.US, "Error reading manifest data: %s\n", e);
        }
    }
}
