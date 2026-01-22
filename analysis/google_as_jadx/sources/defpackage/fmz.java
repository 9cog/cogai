package defpackage;
/* compiled from: PG */
/* renamed from: fmz  reason: default package */
/* loaded from: classes.dex */
public final class fmz extends mnz implements mpl {
    public static final fmz a;
    private static volatile mpr h;
    public int b;
    public Object d;
    public long f;
    public int c = 0;
    public String e = "";
    public String g = "";

    static {
        fmz fmzVar = new fmz();
        a = fmzVar;
        mnz.registerDefaultInstance(fmz.class, fmzVar);
    }

    private fmz() {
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
                                    synchronized (fmz.class) {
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
                return new fmz();
            }
            return newMessageInfo(a, "\u0004\u0014\u0001\u0001\u0002\u0015\u0014\u0000\u0000\u0000\u0002ဈ\u0001\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000\nဂ\u0002\u000b<\u0000\fဈ\u0003\r<\u0000\u000e<\u0000\u000f<\u0000\u0010<\u0000\u0011<\u0000\u0012<\u0000\u0013<\u0000\u0014<\u0000\u0015<\u0000", new Object[]{"d", "c", "b", "e", fmv.class, fnd.class, fmw.class, fne.class, fmp.class, fnc.class, lvh.class, "f", lwl.class, "g", gbq.class, fmo.class, fmr.class, fmy.class, fmt.class, fmn.class, fnh.class, fnb.class, fmm.class});
        }
        return (byte) 1;
    }
}
