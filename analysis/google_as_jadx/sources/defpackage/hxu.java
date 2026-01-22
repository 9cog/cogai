package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hxu  reason: default package */
/* loaded from: classes.dex */
public final class hxu implements Runnable {
    final /* synthetic */ hxv a;
    private final Runnable b;

    public hxu(hxv hxvVar, Runnable runnable) {
        this.a = hxvVar;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.b.run();
        } finally {
            this.a.a();
        }
    }
}
