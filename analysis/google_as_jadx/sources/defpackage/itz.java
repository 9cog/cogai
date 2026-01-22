package defpackage;

import java.io.PrintWriter;
import java.util.Map;
/* compiled from: PG */
/* renamed from: itz  reason: default package */
/* loaded from: classes.dex */
public final class itz implements imj {
    final /* synthetic */ izc a;

    public itz(izc izcVar) {
        this.a = izcVar;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.imj
    public final void v(PrintWriter printWriter, boolean z) {
        imp a = imq.a();
        a.b('|');
        printWriter.println("## Active downloads");
        imo a2 = ina.a();
        a.a = "id";
        a2.b(a.a());
        a.a = "params";
        a2.b(a.a());
        a2.b = "-Empty-";
        for (Map.Entry entry : this.a.d.entrySet()) {
            a2.c(entry.getKey(), ((ity) entry.getValue()).b.toString());
        }
        a2.a().m(printWriter);
    }
}
