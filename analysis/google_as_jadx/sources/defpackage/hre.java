package defpackage;
/* compiled from: PG */
/* renamed from: hre  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class hre implements Runnable {
    public final /* synthetic */ hrk a;
    public final /* synthetic */ mao b;
    private final /* synthetic */ int c;

    public /* synthetic */ hre(hrk hrkVar, mao maoVar, int i) {
        this.c = i;
        this.a = hrkVar;
        this.b = maoVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.c != 0) {
            this.a.execute(this.b);
            return;
        }
        this.a.execute(this.b);
    }
}
