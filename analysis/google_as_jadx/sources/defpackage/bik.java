package defpackage;
/* compiled from: PG */
/* renamed from: bik  reason: default package */
/* loaded from: classes.dex */
public final class bik extends mnz implements mpl {
    public static final bik a;
    private static volatile mpr c;
    public moo b = emptyProtobufList();

    static {
        bik bikVar = new bik();
        a = bikVar;
        mnz.registerDefaultInstance(bik.class, bikVar);
    }

    private bik() {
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
                                mpr mprVar = c;
                                if (mprVar == null) {
                                    synchronized (bik.class) {
                                        mprVar = c;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            c = mprVar;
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
                return new bik();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"b", bij.class});
        }
        return (byte) 1;
    }
}
