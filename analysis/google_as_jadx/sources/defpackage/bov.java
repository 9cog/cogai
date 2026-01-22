package defpackage;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Iterator;
/* compiled from: PG */
/* renamed from: bov  reason: default package */
/* loaded from: classes.dex */
public final class bov {
    private static final lph a = flb.a;
    private final ocz b = new ocz(null);

    public final synchronized void a(bou bouVar) {
        while (true) {
            ocz oczVar = this.b;
            if (oczVar.a < 10) {
                break;
            }
            oczVar.removeLast();
        }
        lph lphVar = a;
        if (lphVar.m().S()) {
            StringWriter stringWriter = new StringWriter();
            bouVar.a(new PrintWriter(stringWriter));
            lphVar.m().v("LocalRequestEvent: %s", stringWriter);
        }
        this.b.addFirst(bouVar);
    }

    public final synchronized void b(PrintWriter printWriter) {
        ogo.e(printWriter, "pw");
        printWriter.printf("Request history has [%d] records:\n", Integer.valueOf(this.b.a));
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((bou) it.next()).a(printWriter);
        }
        printWriter.println();
    }
}
