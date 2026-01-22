package defpackage;
/* compiled from: PG */
/* renamed from: myr  reason: default package */
/* loaded from: classes.dex */
public final class myr extends mnz implements mpl {
    public static final myr a;
    private static volatile mpr d;
    public int b = 0;
    public Object c;
    private int e;
    private nal f;

    static {
        myr myrVar = new myr();
        a = myrVar;
        mnz.registerDefaultInstance(myr.class, myrVar);
    }

    private myr() {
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
                                    synchronized (myr.class) {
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
                return new myr();
            }
            return newMessageInfo(a, "\u0001\u0004\u0001\u0001\u0002\u0006\u0004\u0000\u0000\u0000\u0002=\u0000\u0003ဉ\u0002\u0005;\u0000\u0006;\u0000", new Object[]{"c", "b", "e", "f"});
        }
        return (byte) 1;
    }
}
