package defpackage;
/* compiled from: PG */
/* renamed from: mxz  reason: default package */
/* loaded from: classes.dex */
public final class mxz extends mnz implements mpl {
    public static final mxz a;
    private static volatile mpr d;
    public int b = 0;
    public Object c;

    static {
        mxz mxzVar = new mxz();
        a = mxzVar;
        mnz.registerDefaultInstance(mxz.class, mxzVar);
    }

    private mxz() {
        mnz.emptyProtobufList();
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        int ordinal = mnyVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal != 4) {
                        if (ordinal != 5) {
                            if (ordinal == 6) {
                                mpr mprVar = d;
                                if (mprVar == null) {
                                    synchronized (mxz.class) {
                                        mprVar = d;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            d = mprVar;
                                        }
                                    }
                                }
                                return mprVar;
                            }
                            throw null;
                        }
                        return a;
                    }
                    return new mns(a);
                }
                return new mxz();
            }
            return newMessageInfo(a, "\u0001\u0002\u0001\u0000\b\t\u0002\u0000\u0000\u0000\b;\u0000\t\u083f\u0000", new Object[]{"c", "b", myi.a});
        }
        return (byte) 1;
    }
}
