package defpackage;
/* compiled from: PG */
/* renamed from: lwa  reason: default package */
/* loaded from: classes.dex */
final class lwa implements mod {
    private final /* synthetic */ int d;
    static final mod c = new lwa(2);
    static final mod b = new lwa(1);
    static final mod a = new lwa(0);

    private lwa(int i) {
        this.d = i;
    }

    @Override // defpackage.mod
    public final boolean a(int i) {
        int i2 = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (lwf.b(i) == null) {
                    return false;
                }
                return true;
            } else if (lvt.b(i) == null) {
                return false;
            } else {
                return true;
            }
        } else if (lwb.b(i) == null) {
            return false;
        } else {
            return true;
        }
    }
}
