package defpackage;
/* compiled from: PG */
/* renamed from: bif  reason: default package */
/* loaded from: classes.dex */
public final class bif extends mnz implements mpl {
    public static final bif a;
    private static volatile mpr f;
    public int b;
    public String c = "";
    public String d = "";
    public int e;

    static {
        bif bifVar = new bif();
        a = bifVar;
        mnz.registerDefaultInstance(bif.class, bifVar);
    }

    private bif() {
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
                                    synchronized (bif.class) {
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
                return new bif();
            }
            return newMessageInfo(a, "\u0004\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0004᠌\u0003", new Object[]{"b", "c", "d", "e", mru.j});
        }
        return (byte) 1;
    }
}
