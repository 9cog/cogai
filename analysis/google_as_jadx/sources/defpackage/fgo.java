package defpackage;
/* compiled from: PG */
/* renamed from: fgo  reason: default package */
/* loaded from: classes.dex */
public final class fgo extends mnz implements mpl {
    public static final fgo a;
    private static volatile mpr e;
    public int b;
    public fgl c;
    public long d;

    static {
        fgo fgoVar = new fgo();
        a = fgoVar;
        mnz.registerDefaultInstance(fgo.class, fgoVar);
    }

    private fgo() {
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
                                mpr mprVar = e;
                                if (mprVar == null) {
                                    synchronized (fgo.class) {
                                        mprVar = e;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            e = mprVar;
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
                return new fgo();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဃ\u0001", new Object[]{"b", "c", "d"});
        }
        return (byte) 1;
    }
}
