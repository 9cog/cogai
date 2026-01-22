package defpackage;
/* compiled from: PG */
/* renamed from: hfe  reason: default package */
/* loaded from: classes.dex */
public final class hfe extends mnz implements mpl {
    public static final hfe a;
    private static volatile mpr d;
    public int b;
    public moo c = emptyProtobufList();
    private int e;

    static {
        hfe hfeVar = new hfe();
        a = hfeVar;
        mnz.registerDefaultInstance(hfe.class, hfeVar);
    }

    private hfe() {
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
                                    synchronized (hfe.class) {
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
                return new hfe();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u001b", new Object[]{"e", "b", "c", hfa.class});
        }
        return (byte) 1;
    }
}
