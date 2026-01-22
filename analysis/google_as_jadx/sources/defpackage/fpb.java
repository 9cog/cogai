package defpackage;
/* compiled from: PG */
/* renamed from: fpb  reason: default package */
/* loaded from: classes.dex */
final class fpb implements mod {
    private final /* synthetic */ int f;
    static final mod e = new fpb(4);
    static final mod d = new fpb(3);
    static final mod c = new fpb(2);
    static final mod b = new fpb(1);
    static final mod a = new fpb(0);

    private fpb(int i) {
        this.f = i;
    }

    @Override // defpackage.mod
    public final boolean a(int i) {
        int i2 = this.f;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (dor.ac(i) != 0) {
                            return true;
                        }
                        return false;
                    } else if (dor.G(i) != 0) {
                        return true;
                    } else {
                        return false;
                    }
                }
                return a.P(i);
            }
            return a.O(i);
        }
        return a.N(i);
    }
}
