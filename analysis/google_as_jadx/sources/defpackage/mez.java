package defpackage;
/* compiled from: PG */
/* renamed from: mez  reason: default package */
/* loaded from: classes.dex */
public final class mez implements mod {
    private final /* synthetic */ int d;
    public static final mod c = new mez(2);
    public static final mod b = new mez(1);
    public static final mod a = new mez(0);

    private mez(int i) {
        this.d = i;
    }

    @Override // defpackage.mod
    public final boolean a(int i) {
        int i2 = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (mfa.b(i) == null) {
                    return false;
                }
                return true;
            } else if (dor.G(i) == 0) {
                return false;
            } else {
                return true;
            }
        }
        return a.P(i);
    }
}
