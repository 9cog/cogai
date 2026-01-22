package defpackage;
/* compiled from: PG */
/* renamed from: lvs  reason: default package */
/* loaded from: classes.dex */
public final class lvs extends mnz implements mpl {
    public static final lvs a;
    private static volatile mpr f;
    public int b;
    public int c = 0;
    public Object d;
    public long e;

    static {
        lvs lvsVar = new lvs();
        a = lvsVar;
        mnz.registerDefaultInstance(lvs.class, lvsVar);
    }

    private lvs() {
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
                                    synchronized (lvs.class) {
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
                return new lvs();
            }
            return newMessageInfo(a, "\u0004\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဂ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"d", "c", "b", "e", lvq.class, lvr.class, lvp.class});
        }
        return (byte) 1;
    }
}
