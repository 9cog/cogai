package defpackage;
/* compiled from: PG */
/* renamed from: mym  reason: default package */
/* loaded from: classes.dex */
public final class mym extends mnz implements mpl {
    public static final mym a;
    public static final mnx b;
    private static volatile mpr f;
    public int c;
    public int d;
    public boolean e = true;

    static {
        mym mymVar = new mym();
        a = mymVar;
        mnz.registerDefaultInstance(mym.class, mymVar);
        b = mnz.newSingularGeneratedExtension(myq.a, mymVar, mymVar, null, 462237659, mqr.MESSAGE, mym.class);
    }

    private mym() {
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
                                    synchronized (mym.class) {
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
                return new mym();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001", new Object[]{"c", "d", myl.a, "e"});
        }
        return (byte) 1;
    }
}
