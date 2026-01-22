package defpackage;
/* compiled from: PG */
/* renamed from: nbb  reason: default package */
/* loaded from: classes.dex */
final class nbb implements mod {
    private final /* synthetic */ int d;
    static final mod c = new nbb(2);
    static final mod b = new nbb(1);
    static final mod a = new nbb(0);

    private nbb(int i) {
        this.d = i;
    }

    @Override // defpackage.mod
    public final boolean a(int i) {
        int i2 = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                return a.M(i);
            }
            return a.N(i);
        }
        return a.M(i);
    }
}
