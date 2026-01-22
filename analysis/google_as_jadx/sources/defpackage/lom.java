package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: lom  reason: default package */
/* loaded from: classes.dex */
public final class lom implements Runnable {
    final /* synthetic */ lol a;
    final /* synthetic */ lon b;

    public lom(lon lonVar, lol lolVar) {
        this.a = lolVar;
        this.b = lonVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.b.a.remove(this.a);
    }
}
