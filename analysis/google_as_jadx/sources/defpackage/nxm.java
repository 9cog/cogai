package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: nxm  reason: default package */
/* loaded from: classes.dex */
public final class nxm implements Runnable {
    final /* synthetic */ nxn a;
    final /* synthetic */ nxo b;
    final /* synthetic */ Object c;
    final /* synthetic */ nxp d;

    public nxm(nxp nxpVar, nxn nxnVar, nxo nxoVar, Object obj) {
        this.a = nxnVar;
        this.b = nxoVar;
        this.c = obj;
        this.d = nxpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.d) {
            if (this.a.b == 0) {
                this.b.b(this.c);
                this.d.a.remove(this.b);
                if (this.d.a.isEmpty()) {
                    this.d.b.shutdown();
                    this.d.b = null;
                }
            }
        }
    }
}
