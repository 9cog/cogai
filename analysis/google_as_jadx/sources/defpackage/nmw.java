package defpackage;
/* compiled from: PG */
/* renamed from: nmw  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class nmw implements Runnable {
    public final /* synthetic */ nmy a;
    public final /* synthetic */ nkf b;
    private final /* synthetic */ int c;

    public /* synthetic */ nmw(nmy nmyVar, nkf nkfVar, int i) {
        this.c = i;
        this.a = nmyVar;
        this.b = nkfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c != 0) {
            this.a.b(this.b);
            return;
        }
        this.a.b(this.b);
    }
}
