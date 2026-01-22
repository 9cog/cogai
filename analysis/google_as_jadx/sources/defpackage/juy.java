package defpackage;
/* compiled from: PG */
/* renamed from: juy  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class juy implements Runnable {
    public final /* synthetic */ juz a;
    public final /* synthetic */ Runnable b;
    private final /* synthetic */ int c;

    public /* synthetic */ juy(juz juzVar, Runnable runnable, int i) {
        this.c = i;
        this.a = juzVar;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c != 0) {
            this.a.a(this.b);
            return;
        }
        this.a.a(this.b);
    }
}
