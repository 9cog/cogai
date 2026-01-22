package defpackage;
/* compiled from: PG */
/* renamed from: huh  reason: default package */
/* loaded from: classes.dex */
public final class huh extends mnz implements mpl {
    public static final huh a;
    public static final mnx b;
    private static volatile mpr f;
    public int c;
    public long d;
    public long e;

    static {
        huh huhVar = new huh();
        a = huhVar;
        mnz.registerDefaultInstance(huh.class, huhVar);
        b = mnz.newSingularGeneratedExtension(hue.a, huhVar, huhVar, null, 1000, mqr.MESSAGE, huh.class);
    }

    private huh() {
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
                                    synchronized (huh.class) {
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
                return new huh();
            }
            return newMessageInfo(a, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"c", "d", "e"});
        }
        return (byte) 1;
    }
}
