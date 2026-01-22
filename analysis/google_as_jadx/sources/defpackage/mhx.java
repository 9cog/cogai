package defpackage;
/* compiled from: PG */
/* renamed from: mhx  reason: default package */
/* loaded from: classes.dex */
public final class mhx extends mnz implements mpl {
    public static final mhx a;
    private static volatile mpr d;
    public int b;
    public kxi c;

    static {
        mhx mhxVar = new mhx();
        a = mhxVar;
        mnz.registerDefaultInstance(mhx.class, mhxVar);
    }

    private mhx() {
        emptyProtobufList();
        mmy mmyVar = mmy.b;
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
                                    synchronized (mhx.class) {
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
                return new mhx();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0001\u000b\u000b\u0001\u0000\u0000\u0000\u000bဉ\b", new Object[]{"b", "c"});
        }
        return (byte) 1;
    }
}
