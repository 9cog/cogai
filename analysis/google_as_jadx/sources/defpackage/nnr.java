package defpackage;
/* compiled from: PG */
/* renamed from: nnr  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class nnr implements Runnable {
    public final /* synthetic */ nns a;
    public final /* synthetic */ nkf b;
    public final /* synthetic */ niy c;
    private final /* synthetic */ int d;

    public /* synthetic */ nnr(nns nnsVar, nkf nkfVar, niy niyVar, int i) {
        this.d = i;
        this.a = nnsVar;
        this.b = nkfVar;
        this.c = niyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d != 0) {
            this.a.b.a(this.b, npc.PROCESSED, this.c);
            return;
        }
        this.a.b.a(this.b, npc.PROCESSED, this.c);
    }
}
