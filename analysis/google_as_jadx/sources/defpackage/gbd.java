package defpackage;
/* compiled from: PG */
/* renamed from: gbd  reason: default package */
/* loaded from: classes.dex */
public final class gbd implements mod {
    private final /* synthetic */ int d;
    static final mod c = new gbd(2);
    static final mod b = new gbd(1);
    public static final mod a = new gbd(0);

    private gbd(int i) {
        this.d = i;
    }

    @Override // defpackage.mod
    public final boolean a(int i) {
        int i2 = this.d;
        if (i2 != 0) {
            if (i2 != 1) {
                if (gbj.b(i) == null) {
                    return false;
                }
                return true;
            } else if (gax.b(i) == null) {
                return false;
            } else {
                return true;
            }
        } else if (gbe.b(i) == null) {
            return false;
        } else {
            return true;
        }
    }
}
