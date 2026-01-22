package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: jd  reason: default package */
/* loaded from: classes.dex */
public final class jd implements Runnable {
    final /* synthetic */ je a;

    public jd(je jeVar) {
        this.a = jeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        je jeVar = this.a;
        jeVar.b = null;
        jeVar.drawableStateChanged();
    }
}
