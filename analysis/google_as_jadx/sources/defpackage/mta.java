package defpackage;
/* compiled from: PG */
/* renamed from: mta  reason: default package */
/* loaded from: classes.dex */
public final class mta extends mnz implements mpl {
    public static final mta a;
    private static volatile mpr f;
    public int b;
    public String c = "";
    public mof d = emptyIntList();
    public int e;

    static {
        mta mtaVar = new mta();
        a = mtaVar;
        mnz.registerDefaultInstance(mta.class, mtaVar);
    }

    private mta() {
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
                                mpr mprVar = f;
                                if (mprVar == null) {
                                    synchronized (mta.class) {
                                        mprVar = f;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            f = mprVar;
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
                return new mta();
            }
            return newMessageInfo(a, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001\f\u0002Ȉ\u0003,\u0004\u0004", new Object[]{"b", "c", "d", "e"});
        }
        return (byte) 1;
    }
}
