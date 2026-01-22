package defpackage;
/* compiled from: PG */
/* renamed from: nkj  reason: default package */
/* loaded from: classes.dex */
final class nkj implements Runnable {
    final /* synthetic */ nkk a;
    final /* synthetic */ Runnable b;
    final /* synthetic */ nkl c;

    public nkj(nkl nklVar, nkk nkkVar, Runnable runnable) {
        this.a = nkkVar;
        this.b = runnable;
        this.c = nklVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.execute(this.a);
    }

    public final String toString() {
        return String.valueOf(this.b.toString()).concat("(scheduled in SynchronizationContext)");
    }
}
