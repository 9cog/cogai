package defpackage;
/* compiled from: PG */
/* renamed from: hxa  reason: default package */
/* loaded from: classes.dex */
final class hxa implements maa {
    final /* synthetic */ hux a;

    public hxa(hux huxVar) {
        this.a = huxVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        this.a.b(th);
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        hug hugVar = (hug) obj;
        try {
            this.a.a(hugVar);
        } catch (Exception e) {
            iey.j(e, "%s: Listener onComplete failed for group %s", "MobileDataDownload", hugVar.c);
        }
    }
}
