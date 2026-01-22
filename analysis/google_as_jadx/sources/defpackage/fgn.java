package defpackage;
/* compiled from: PG */
/* renamed from: fgn  reason: default package */
/* loaded from: classes.dex */
public final class fgn extends mnz implements mpl {
    public static final fgn a;
    private static volatile mpr f;
    public int b;
    public boolean c;
    public String d = "";
    public long e;

    static {
        fgn fgnVar = new fgn();
        a = fgnVar;
        mnz.registerDefaultInstance(fgn.class, fgnVar);
    }

    private fgn() {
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
                                    synchronized (fgn.class) {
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
                return new fgn();
            }
            return newMessageInfo(a, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဈ\u0001\u0003ဃ\u0002", new Object[]{"b", "c", "d", "e"});
        }
        return (byte) 1;
    }
}
