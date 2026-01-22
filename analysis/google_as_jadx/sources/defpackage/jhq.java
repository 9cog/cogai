package defpackage;
/* compiled from: PG */
/* renamed from: jhq  reason: default package */
/* loaded from: classes.dex */
public final class jhq extends mnz implements mpl {
    public static final jhq a;
    private static volatile mpr c;
    public mpf b = mpf.a;

    static {
        jhq jhqVar = new jhq();
        a = jhqVar;
        mnz.registerDefaultInstance(jhq.class, jhqVar);
    }

    private jhq() {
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
                                    synchronized (jhq.class) {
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
                return new jhq();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0000\u0002\u0002\u0001\u0001\u0000\u0000\u00022", new Object[]{"b", jhp.a});
        }
        return (byte) 1;
    }
}
