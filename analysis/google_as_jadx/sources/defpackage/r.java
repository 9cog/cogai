package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: r  reason: default package */
/* loaded from: classes.dex */
public final class r implements Runnable {
    final /* synthetic */ w a;

    public r(w wVar) {
        this.a = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w wVar = this.a;
        wVar.a.onDismiss(wVar.c);
    }
}
