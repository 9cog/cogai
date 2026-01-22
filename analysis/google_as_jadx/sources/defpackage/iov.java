package defpackage;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: iov  reason: default package */
/* loaded from: classes.dex */
public final class iov implements imj {
    private final iot a;

    public iov(iot iotVar) {
        this.a = iotVar;
    }

    @Override // defpackage.imj
    public final void v(PrintWriter printWriter, final boolean z) {
        printWriter.println("## Pending packs table");
        imp a = imq.a();
        a.b('|');
        imo a2 = ina.a();
        a.a = "parent id";
        a2.b(a.a());
        a.a = "pending";
        a2.b(a.a());
        a2.b = "-Empty-";
        try {
            for (String str : this.a.a()) {
                a2.c(str, ina.h(this.a.b(str), new kza() { // from class: iou
                    @Override // defpackage.kza
                    public final Object a(Object obj) {
                        ios iosVar = (ios) obj;
                        if (z) {
                            return iosVar.a.e();
                        }
                        return iosVar.a.toString();
                    }
                }));
            }
        } catch (IOException e) {
            printWriter.printf(Locale.US, "Failed to query pending packs table: %s\n", e);
        }
        a2.a().m(printWriter);
    }
}
