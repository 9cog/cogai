package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: abg  reason: default package */
/* loaded from: classes.dex */
public final class abg implements Runnable {
    final /* synthetic */ abk a;

    public abg(abk abkVar) {
        this.a = abkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        synchronized (this.a.b) {
            obj = this.a.g;
            this.a.g = abk.a;
        }
        this.a.h(obj);
    }
}
