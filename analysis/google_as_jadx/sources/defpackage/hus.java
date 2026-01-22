package defpackage;
/* compiled from: PG */
/* renamed from: hus  reason: default package */
/* loaded from: classes.dex */
public final class hus extends mnz implements mpl {
    public static final hus a;
    public static final mnx b;
    private static volatile mpr e;
    public long c;
    public long d;
    private int f;

    static {
        hus husVar = new hus();
        a = husVar;
        mnz.registerDefaultInstance(hus.class, husVar);
        b = mnz.newSingularGeneratedExtension(hul.a, husVar, husVar, null, 1000, mqr.MESSAGE, hus.class);
    }

    private hus() {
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
                                    synchronized (hus.class) {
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
                return new hus();
            }
            return newMessageInfo(a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"f", "c", "d"});
        }
        return (byte) 1;
    }
}
