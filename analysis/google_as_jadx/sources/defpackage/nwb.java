package defpackage;
/* compiled from: PG */
/* renamed from: nwb  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class nwb implements Runnable {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ nwb(nwc nwcVar, int i) {
        this.b = i;
        this.a = nwcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b != 0) {
            ((njj) this.a).d();
            return;
        }
        nwd nwdVar = ((nwc) this.a).a;
        nwdVar.c.b(new nwb(nwdVar, 1));
    }

    public nwb(nwd nwdVar, int i) {
        this.b = i;
        this.a = nwdVar;
    }
}
