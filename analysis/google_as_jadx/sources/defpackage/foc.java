package defpackage;
/* compiled from: PG */
/* renamed from: foc  reason: default package */
/* loaded from: classes.dex */
public final class foc extends mnz implements mpl {
    public static final foc a;
    private static volatile mpr i;
    public int b;
    public Object d;
    public long f;
    public int g;
    public foo h;
    public int c = 0;
    public String e = "";

    static {
        foc focVar = new foc();
        a = focVar;
        mnz.registerDefaultInstance(foc.class, focVar);
    }

    private foc() {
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
                                mpr mprVar = i;
                                if (mprVar == null) {
                                    synchronized (foc.class) {
                                        mprVar = i;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            i = mprVar;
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
                return new foc();
            }
            return newMessageInfo(a, "\u0001\u000b\u0001\u0001\u0001\f\u000b\u0000\u0000\u0000\u0001ဈ\u0000\u0003ဃ\u0001\u0004᠌\u0002\u0005ဉ\u0003\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000\n<\u0000\u000b<\u0000\f<\u0000", new Object[]{"d", "c", "b", "e", "f", "g", fnx.j, "h", fod.class, fok.class, fnw.class, fny.class, fol.class, fog.class, fob.class});
        }
        return (byte) 1;
    }
}
