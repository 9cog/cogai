package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hkq  reason: default package */
/* loaded from: classes.dex */
public final class hkq implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ hks b;

    public hkq(hks hksVar, int i) {
        this.a = i;
        this.b = hksVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.k(this.a);
    }
}
