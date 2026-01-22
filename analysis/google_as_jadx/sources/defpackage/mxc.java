package defpackage;
/* compiled from: PG */
/* renamed from: mxc  reason: default package */
/* loaded from: classes.dex */
public final class mxc extends mnz implements mpl {
    public static final mxc a;
    private static volatile mpr d;
    public String b = "";
    public mmy c = mmy.b;

    static {
        mxc mxcVar = new mxc();
        a = mxcVar;
        mnz.registerDefaultInstance(mxc.class, mxcVar);
    }

    private mxc() {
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
                                    synchronized (mxc.class) {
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
                return new mxc();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\n", new Object[]{"b", "c"});
        }
        return (byte) 1;
    }
}
