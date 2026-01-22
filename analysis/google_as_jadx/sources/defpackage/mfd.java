package defpackage;
/* compiled from: PG */
/* renamed from: mfd  reason: default package */
/* loaded from: classes.dex */
final class mfd implements mod {
    private final /* synthetic */ int f;
    static final mod e = new mfd(4);
    static final mod d = new mfd(3);
    static final mod c = new mfd(2);
    static final mod b = new mfd(1);
    static final mod a = new mfd(0);

    private mfd(int i) {
        this.f = i;
    }

    @Override // defpackage.mod
    public final boolean a(int i) {
        int i2 = this.f;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (mft.b(i) == null) {
                            return false;
                        }
                        return true;
                    }
                    return a.O(i);
                }
                return a.M(i);
            }
            return a.M(i);
        } else if (mfe.b(i) == null) {
            return false;
        } else {
            return true;
        }
    }
}
