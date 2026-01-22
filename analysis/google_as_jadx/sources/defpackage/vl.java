package defpackage;
/* compiled from: PG */
/* renamed from: vl  reason: default package */
/* loaded from: classes.dex */
final class vl implements Runnable {
    final /* synthetic */ vp a;
    final /* synthetic */ Object b;

    public vl(vp vpVar, Object obj) {
        this.a = vpVar;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a(this.b);
    }
}
