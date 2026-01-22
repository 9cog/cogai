package defpackage;
/* compiled from: PG */
/* renamed from: bgt  reason: default package */
/* loaded from: classes.dex */
public final class bgt extends mnz implements mpl {
    public static final bgt a;
    private static volatile mpr f;
    public int b;
    public String c = "";
    public int d;
    public int e;

    static {
        bgt bgtVar = new bgt();
        a = bgtVar;
        mnz.registerDefaultInstance(bgt.class, bgtVar);
    }

    private bgt() {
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
                                    synchronized (bgt.class) {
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
                return new bgt();
            }
            mod modVar = msd.h;
            return newMessageInfo(a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"b", "c", "d", modVar, "e", modVar});
        }
        return (byte) 1;
    }
}
