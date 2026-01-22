package defpackage;
/* compiled from: PG */
/* renamed from: lvl  reason: default package */
/* loaded from: classes.dex */
public final class lvl extends mnz implements mpl {
    public static final lvl a;
    private static volatile mpr b;

    static {
        lvl lvlVar = new lvl();
        a = lvlVar;
        mnz.registerDefaultInstance(lvl.class, lvlVar);
    }

    private lvl() {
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
                                mpr mprVar = b;
                                if (mprVar == null) {
                                    synchronized (lvl.class) {
                                        mprVar = b;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            b = mprVar;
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
                return new lvl();
            }
            return newMessageInfo(a, "\u0004\u0000", null);
        }
        return (byte) 1;
    }
}
