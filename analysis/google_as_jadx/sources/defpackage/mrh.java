package defpackage;
/* compiled from: PG */
/* renamed from: mrh  reason: default package */
/* loaded from: classes.dex */
final class mrh implements mod {
    private final /* synthetic */ int d;
    static final mod c = new mrh(2);
    static final mod b = new mrh(1);
    static final mod a = new mrh(0);

    private mrh(int i) {
        this.d = i;
    }

    @Override // defpackage.mod
    public final boolean a(int i) {
        int i2 = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                return a.N(i);
            }
            if (mic.P(i) == 0) {
                return false;
            }
            return true;
        } else if (mic.O(i) == 0) {
            return false;
        } else {
            return true;
        }
    }
}
