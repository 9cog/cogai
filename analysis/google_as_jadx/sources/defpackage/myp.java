package defpackage;
/* compiled from: PG */
/* renamed from: myp  reason: default package */
/* loaded from: classes.dex */
public final class myp implements mod {
    private final /* synthetic */ int f;
    static final mod e = new myp(4);
    public static final mod d = new myp(3);
    public static final mod c = new myp(2);
    static final mod b = new myp(1);
    static final mod a = new myp(0);

    private myp(int i) {
        this.f = i;
    }

    @Override // defpackage.mod
    public final boolean a(int i) {
        myy myyVar;
        int i2 = this.f;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i != 0) {
                            if (i != 1) {
                                myyVar = null;
                            } else {
                                myyVar = myy.OPTIMIZE_LATENCY;
                            }
                        } else {
                            myyVar = myy.DEFAULT_OPTIMIZE_QUALITY;
                        }
                        if (myyVar != null) {
                            return true;
                        }
                        return false;
                    }
                    return a.K(i);
                }
                return a.M(i);
            }
            return a.M(i);
        }
        return a.M(i);
    }
}
