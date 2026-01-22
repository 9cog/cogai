package defpackage;
/* compiled from: PG */
/* renamed from: nwm  reason: default package */
/* loaded from: classes.dex */
final class nwm implements Runnable {
    private final ngm a;
    private final Throwable b;

    public nwm(ngm ngmVar, Throwable th) {
        this.a = ngmVar;
        this.b = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.j(this.b);
    }
}
