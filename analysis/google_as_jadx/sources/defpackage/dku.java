package defpackage;
/* compiled from: PG */
/* renamed from: dku  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dku implements Runnable {
    public final /* synthetic */ dkw a;
    public final /* synthetic */ dkq b;
    private final /* synthetic */ int c;

    public /* synthetic */ dku(dkw dkwVar, dkq dkqVar, int i) {
        this.c = i;
        this.a = dkwVar;
        this.b = dkqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c != 0) {
            this.a.d.remove(this.b);
        } else {
            this.a.d.add(this.b);
        }
    }
}
