package defpackage;
/* compiled from: PG */
/* renamed from: kgl  reason: default package */
/* loaded from: classes.dex */
public final class kgl extends mnz implements mpl {
    public static final kgl a;
    public static final mnx b;
    private static volatile mpr e;
    public int c;
    public kgy d;

    static {
        kgl kglVar = new kgl();
        a = kglVar;
        mnz.registerDefaultInstance(kgl.class, kglVar);
        b = mnz.newSingularGeneratedExtension(kgu.a, kglVar, kglVar, null, 246049257, mqr.MESSAGE, kgl.class);
    }

    private kgl() {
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
                                    synchronized (kgl.class) {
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
                return new kgl();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"c", "d"});
        }
        return (byte) 1;
    }
}
