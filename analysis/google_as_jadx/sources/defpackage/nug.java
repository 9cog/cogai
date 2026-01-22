package defpackage;
/* compiled from: PG */
/* renamed from: nug  reason: default package */
/* loaded from: classes.dex */
public final class nug implements Runnable {
    final /* synthetic */ nun a;
    private final /* synthetic */ int b;

    public nug(nun nunVar, int i) {
        this.b = i;
        this.a = nunVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                this.a.d();
                return;
            }
            nun nunVar = this.a;
            nunVar.q = null;
            nunVar.i.c();
            this.a.d();
            return;
        }
        nun nunVar2 = this.a;
        nunVar2.p = null;
        if (nunVar2.i.e()) {
            this.a.d();
        }
    }

    public /* synthetic */ nug(nun nunVar, int i, char[] cArr) {
        this.b = i;
        this.a = nunVar;
    }
}
