package defpackage;
/* compiled from: PG */
/* renamed from: fpf  reason: default package */
/* loaded from: classes.dex */
public final class fpf extends mnz implements mpl {
    public static final fpf a;
    private static volatile mpr l;
    public int b;
    public int d;
    public int f;
    public float g;
    public long h;
    public boolean i;
    public fpe j;
    public String c = "";
    public String e = "";
    public String k = "";

    static {
        fpf fpfVar = new fpf();
        a = fpfVar;
        mnz.registerDefaultInstance(fpf.class, fpfVar);
    }

    private fpf() {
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
                                mpr mprVar = l;
                                if (mprVar == null) {
                                    synchronized (fpf.class) {
                                        mprVar = l;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            l = mprVar;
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
                return new fpf();
            }
            return newMessageInfo(a, "\u0001\t\u0000\u0001\u0001\n\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ခ\u0004\u0005ဂ\u0005\u0006ဉ\u0007\u0007᠌\u0001\tဈ\b\nဇ\u0006", new Object[]{"b", "c", "e", "f", "g", "h", "j", "d", fpb.c, "k", "i"});
        }
        return (byte) 1;
    }
}
