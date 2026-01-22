package defpackage;
/* compiled from: PG */
/* renamed from: mtr  reason: default package */
/* loaded from: classes.dex */
public final class mtr extends mnz implements mpl {
    public static final mtr a;
    private static volatile mpr f;
    public Object c;
    public Object e;
    public int b = 0;
    public int d = 0;

    static {
        mtr mtrVar = new mtr();
        a = mtrVar;
        mnz.registerDefaultInstance(mtr.class, mtrVar);
    }

    private mtr() {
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
                                    synchronized (mtr.class) {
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
                return new mtr();
            }
            return newMessageInfo(a, "\u0004\u0004\u0002\u0000\u0002\u0005\u0004\u0000\u0000\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0001\u0005<\u0001", new Object[]{"c", "b", "e", "d", mus.class, muq.class, mut.class, mur.class});
        }
        return (byte) 1;
    }
}
