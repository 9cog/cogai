package defpackage;
/* compiled from: PG */
/* renamed from: ace  reason: default package */
/* loaded from: classes.dex */
public class ace {
    public final acr h = new acr();

    public final void f() {
        acr acrVar = this.h;
        if (!acrVar.c) {
            acrVar.c = true;
            synchronized (acrVar.d) {
                for (AutoCloseable autoCloseable : acrVar.a.values()) {
                    acr.a(autoCloseable);
                }
                for (AutoCloseable autoCloseable2 : acrVar.b) {
                    acr.a(autoCloseable2);
                }
                acrVar.b.clear();
            }
        }
        c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c() {
    }
}
