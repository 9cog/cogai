package defpackage;
/* compiled from: PG */
/* renamed from: hoz  reason: default package */
/* loaded from: classes.dex */
final class hoz implements Runnable {
    final /* synthetic */ hpd a;
    final /* synthetic */ hpa b;

    public hoz(hpa hpaVar, hpd hpdVar) {
        this.a = hpdVar;
        this.b = hpaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b.a) {
            this.b.b.a(this.a);
        }
    }
}
