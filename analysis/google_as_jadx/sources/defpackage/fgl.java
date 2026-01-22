package defpackage;
/* compiled from: PG */
/* renamed from: fgl  reason: default package */
/* loaded from: classes.dex */
public final class fgl extends mnz implements mpl {
    public static final fgl a;
    private static volatile mpr h;
    public int b;
    public String c = "";
    public String d = "";
    public int e;
    public fgm f;
    public int g;

    static {
        fgl fglVar = new fgl();
        a = fglVar;
        mnz.registerDefaultInstance(fgl.class, fglVar);
    }

    private fgl() {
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
                                    synchronized (fgl.class) {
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
                return new fgl();
            }
            return newMessageInfo(a, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004ဉ\u0003\u0005င\u0004", new Object[]{"b", "c", "d", "e", "f", "g"});
        }
        return (byte) 1;
    }
}
