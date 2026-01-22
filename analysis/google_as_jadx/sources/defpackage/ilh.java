package defpackage;

import java.io.PrintWriter;
import java.util.HashSet;
/* compiled from: PG */
/* renamed from: ilh  reason: default package */
/* loaded from: classes.dex */
public final class ilh implements imj {
    private static final hfc b = new hfc();
    public static final ilh a = new ilh();

    public ilh() {
        new HashSet();
    }

    public static void a() {
        a.b();
    }

    private final synchronized hfc b() {
        return b;
    }

    @Override // defpackage.imj
    public final synchronized void v(PrintWriter printWriter, boolean z) {
        printWriter.println("## History tracer");
        printWriter.printf("- enabled: %b\n", false);
    }
}
