package defpackage;
/* compiled from: PG */
/* renamed from: fnm  reason: default package */
/* loaded from: classes.dex */
public final class fnm extends mnz implements mpl {
    public static final fnm a;
    private static volatile mpr f;
    public int b;
    public String c = "";
    public fno d;
    public int e;

    static {
        fnm fnmVar = new fnm();
        a = fnmVar;
        mnz.registerDefaultInstance(fnm.class, fnmVar);
    }

    private fnm() {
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
                                    synchronized (fnm.class) {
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
                return new fnm();
            }
            return newMessageInfo(a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003᠌\u0002", new Object[]{"b", "c", "d", "e", fnn.a});
        }
        return (byte) 1;
    }
}
