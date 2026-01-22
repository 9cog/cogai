package defpackage;
/* compiled from: PG */
/* renamed from: mwq  reason: default package */
/* loaded from: classes.dex */
public final class mwq extends mnz implements mpl {
    public static final mwq a;
    private static volatile mpr d;
    public moo b = emptyProtobufList();
    public moo c = mnz.emptyProtobufList();

    static {
        mwq mwqVar = new mwq();
        a = mwqVar;
        mnz.registerDefaultInstance(mwq.class, mwqVar);
    }

    private mwq() {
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
                                    synchronized (mwq.class) {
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
                return new mwq();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002Ț", new Object[]{"b", mwp.class, "c"});
        }
        return (byte) 1;
    }
}
