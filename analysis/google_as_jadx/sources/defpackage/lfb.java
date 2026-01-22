package defpackage;
/* compiled from: PG */
/* renamed from: lfb  reason: default package */
/* loaded from: classes.dex */
final class lfb extends lct {
    final /* synthetic */ lfc a;
    private int b = -1;
    private final int c;

    public lfb(lfc lfcVar) {
        this.a = lfcVar;
        this.c = ((lmh) lfcVar.a()).c;
    }

    @Override // defpackage.lct
    protected final /* bridge */ /* synthetic */ Object a() {
        this.b++;
        while (true) {
            int i = this.b;
            if (i < this.c) {
                Object b = this.a.b(i);
                if (b != null) {
                    return new lgi(this.a.a().keySet().w().get(this.b), b);
                }
                this.b++;
            } else {
                b();
                return null;
            }
        }
    }
}
