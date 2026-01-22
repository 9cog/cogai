package defpackage;

import java.util.concurrent.TimeUnit;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: mef  reason: default package */
/* loaded from: classes.dex */
public final class mef {
    public final kzz a;
    public final kzz b;
    public long c;
    public long d;
    final /* synthetic */ mei e;

    public mef(mei meiVar, lai laiVar) {
        this.e = meiVar;
        this.a = kzz.b(laiVar);
        this.b = new kzz(laiVar);
    }

    public final void a(String str) {
        this.e.j.b("PIR download statistics: status=%s, %d bytes sent, %d bytes received, %3fs since creation, %3fs since start", str, Long.valueOf(this.c), Long.valueOf(this.d), Double.valueOf(this.a.a(TimeUnit.MILLISECONDS) * 0.001d), Double.valueOf(this.b.a(TimeUnit.MILLISECONDS) * 0.001d));
    }
}
