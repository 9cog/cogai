package defpackage;
/* compiled from: PG */
/* renamed from: msr  reason: default package */
/* loaded from: classes.dex */
public final class msr implements mod {
    private final /* synthetic */ int d;
    public static final mod c = new msr(2);
    public static final mod b = new msr(1);
    public static final mod a = new msr(0);

    private msr(int i) {
        this.d = i;
    }

    @Override // defpackage.mod
    public final boolean a(int i) {
        int i2 = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (mst.b(i) == null) {
                    return false;
                }
                return true;
            } else if (msq.b(i) == null) {
                return false;
            } else {
                return true;
            }
        } else if (mss.b(i) == null) {
            return false;
        } else {
            return true;
        }
    }
}
