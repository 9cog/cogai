package defpackage;
/* compiled from: PG */
/* renamed from: kwx  reason: default package */
/* loaded from: classes.dex */
public final class kwx implements Runnable {
    final /* synthetic */ ogw a;
    final /* synthetic */ kwl b;
    final /* synthetic */ Runnable c;

    public kwx(ogw ogwVar, kwl kwlVar, Runnable runnable) {
        this.a = ogwVar;
        this.b = kwlVar;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (((kxb) this.a.a) == null) {
            kwl kwlVar = this.b;
            Runnable runnable = this.c;
            kwl f = kvr.f(kvr.e(), kwlVar);
            try {
                runnable.run();
            } finally {
            }
        } else {
            throw null;
        }
    }

    public final String toString() {
        return "propagating=[" + this.c + "]";
    }
}
