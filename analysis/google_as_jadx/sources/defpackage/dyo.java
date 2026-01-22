package defpackage;
/* compiled from: PG */
/* renamed from: dyo  reason: default package */
/* loaded from: classes.dex */
public final class dyo implements maa {
    final /* synthetic */ lph a;
    final /* synthetic */ man b;

    public dyo(lph lphVar, man manVar) {
        this.a = lphVar;
        this.b = manVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((lpe) ((lpe) this.a.h()).j("com/google/android/apps/miphone/aiai/common/FutureUtils$1", "onFailure", 57, "FutureUtils.java")).v("ListenableFuture failed with exception: %s", th.getClass().getSimpleName());
        ((lpe) ((lpe) this.a.l().i(th)).j("com/google/android/apps/miphone/aiai/common/FutureUtils$1", "onFailure", 59, "FutureUtils.java")).v("ListenableFuture did not complete: %s", this.b);
    }

    @Override // defpackage.maa
    public final void b(Object obj) {
    }
}
