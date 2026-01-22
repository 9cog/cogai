package defpackage;
/* compiled from: PG */
/* renamed from: ihi  reason: default package */
/* loaded from: classes.dex */
public final class ihi implements maa {
    final /* synthetic */ String a;
    final /* synthetic */ long b;
    final /* synthetic */ int c;
    final /* synthetic */ icq d;

    public ihi(icq icqVar, String str, long j, int i) {
        this.a = str;
        this.b = j;
        this.c = i;
        this.d = icqVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        iey.f("%s: Failed to update periodic tasks for MDD lib %s %d", "WorkManagerTaskScheduler", this.a, Long.valueOf(this.b));
        this.d.c(this.a, this.b, this.c, false);
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Void r1 = (Void) obj;
        int i = iey.a;
    }
}
