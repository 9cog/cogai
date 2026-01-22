package defpackage;
/* compiled from: PG */
/* renamed from: fol  reason: default package */
/* loaded from: classes.dex */
public final class fol extends mnz implements mpl {
    public static final fol a;
    private static volatile mpr h;
    public int b;
    public int c;
    public String d = "";
    public String e = "";
    public String f = "";
    public String g = "";

    static {
        fol folVar = new fol();
        a = folVar;
        mnz.registerDefaultInstance(fol.class, folVar);
    }

    private fol() {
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
                                mpr mprVar = h;
                                if (mprVar == null) {
                                    synchronized (fol.class) {
                                        mprVar = h;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            h = mprVar;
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
                return new fol();
            }
            return newMessageInfo(a, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဈ\u0003\u0006ဈ\u0004", new Object[]{"b", "c", fnx.k, "d", "e", "f", "g"});
        }
        return (byte) 1;
    }
}
