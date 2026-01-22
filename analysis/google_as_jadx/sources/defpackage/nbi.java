package defpackage;
/* compiled from: PG */
/* renamed from: nbi  reason: default package */
/* loaded from: classes.dex */
public final class nbi extends mnz implements mpl {
    public static final nbi a;
    private static volatile mpr f;
    public int b;
    public Object d;
    public int c = 0;
    public String e = "";

    static {
        nbi nbiVar = new nbi();
        a = nbiVar;
        mnz.registerDefaultInstance(nbi.class, nbiVar);
    }

    private nbi() {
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
                                    synchronized (nbi.class) {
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
                return new nbi();
            }
            return newMessageInfo(a, "\u0004\u0003\u0001\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"d", "c", "b", "e", nbh.class, nbf.class});
        }
        return (byte) 1;
    }
}
