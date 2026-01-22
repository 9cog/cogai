package defpackage;
/* compiled from: PG */
/* renamed from: fgk  reason: default package */
/* loaded from: classes.dex */
public final class fgk extends mnz implements mpl {
    public static final fgk a;
    private static volatile mpr h;
    public int b;
    public int c;
    public fgl d;
    public String e = "";
    public long f;
    public int g;

    static {
        fgk fgkVar = new fgk();
        a = fgkVar;
        mnz.registerDefaultInstance(fgk.class, fgkVar);
    }

    private fgk() {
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
                                    synchronized (fgk.class) {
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
                return new fgk();
            }
            return newMessageInfo(a, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဈ\u0002\u0004ဃ\u0003\u0005ဋ\u0004", new Object[]{"b", "c", "d", "e", "f", "g"});
        }
        return (byte) 1;
    }
}
