package defpackage;
/* compiled from: PG */
/* renamed from: mxr  reason: default package */
/* loaded from: classes.dex */
public final class mxr extends mnz implements mpl {
    public static final mxr a;
    public static final mnx b;
    private static volatile mpr d;
    public moo c = emptyProtobufList();

    static {
        mxr mxrVar = new mxr();
        a = mxrVar;
        mnz.registerDefaultInstance(mxr.class, mxrVar);
        b = mnz.newRepeatedGeneratedExtension(mzk.a, mxrVar, null, 386458583, mqr.MESSAGE, false, mxr.class);
    }

    private mxr() {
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
                                    synchronized (mxr.class) {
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
                return new mxr();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"c", mxq.class});
        }
        return (byte) 1;
    }
}
