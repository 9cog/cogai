package defpackage;
/* compiled from: PG */
/* renamed from: myu  reason: default package */
/* loaded from: classes.dex */
public final class myu extends mnz implements mpl {
    public static final myu a;
    private static volatile mpr c;
    public moo b = mnz.emptyProtobufList();

    static {
        myu myuVar = new myu();
        a = myuVar;
        mnz.registerDefaultInstance(myu.class, myuVar);
    }

    private myu() {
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
                                    synchronized (myu.class) {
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
                return new myu();
            }
            return newMessageInfo(a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"b"});
        }
        return (byte) 1;
    }
}
