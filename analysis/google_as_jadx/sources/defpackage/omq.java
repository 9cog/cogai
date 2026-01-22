package defpackage;
/* compiled from: PG */
/* renamed from: omq  reason: default package */
/* loaded from: classes.dex */
final class omq extends ogp implements oft {
    final /* synthetic */ omr a;
    final /* synthetic */ Runnable b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public omq(omr omrVar, Runnable runnable) {
        super(1);
        this.a = omrVar;
        this.b = runnable;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        Throwable th = (Throwable) obj;
        this.a.a.removeCallbacks(this.b);
        return ocn.a;
    }
}
