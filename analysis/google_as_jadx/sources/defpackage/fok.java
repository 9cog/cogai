package defpackage;
/* compiled from: PG */
/* renamed from: fok  reason: default package */
/* loaded from: classes.dex */
public final class fok extends mnz implements mpl {
    public static final fok a;
    private static volatile mpr o;
    public int b;
    public int c;
    public foz d;
    public foj e;
    public int f;
    public int g;
    public fnq l;
    public int m;
    public String h = "";
    public String i = "";
    public String j = "";
    public String k = "";
    public String n = "";

    static {
        fok fokVar = new fok();
        a = fokVar;
        mnz.registerDefaultInstance(fok.class, fokVar);
    }

    private fok() {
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
                                mpr mprVar = o;
                                if (mprVar == null) {
                                    synchronized (fok.class) {
                                        mprVar = o;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            o = mprVar;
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
                return new fok();
            }
            return newMessageInfo(a, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004᠌\u0003\u0005င\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဈ\u0007\tဈ\b\nဉ\t\u000b᠌\n\fဈ\u000b", new Object[]{"b", "c", fnx.i, "d", "e", "f", fnx.h, "g", "h", "i", "j", "k", "l", "m", fpb.e, "n"});
        }
        return (byte) 1;
    }
}
