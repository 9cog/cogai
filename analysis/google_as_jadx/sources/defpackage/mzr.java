package defpackage;
/* compiled from: PG */
/* renamed from: mzr  reason: default package */
/* loaded from: classes.dex */
final class mzr implements mod {
    private final /* synthetic */ int f;
    static final mod e = new mzr(4);
    static final mod d = new mzr(3);
    static final mod c = new mzr(2);
    static final mod b = new mzr(1);
    static final mod a = new mzr(0);

    private mzr(int i) {
        this.f = i;
    }

    @Override // defpackage.mod
    public final boolean a(int i) {
        int i2 = this.f;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        return a.L(i);
                    }
                    return a.O(i);
                }
                return a.O(i);
            }
            return a.O(i);
        }
        return a.N(i);
    }
}
