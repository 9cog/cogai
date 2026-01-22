package defpackage;
/* compiled from: PG */
/* renamed from: mxy  reason: default package */
/* loaded from: classes.dex */
public final class mxy extends mnz implements mpl {
    public static final mxy a;
    private static volatile mpr j;
    public int b;
    public int c;
    public int d;
    public int e;
    public String f = "";
    public String g = "";
    public String h = "";
    public String i = "";

    static {
        mxy mxyVar = new mxy();
        a = mxyVar;
        mnz.registerDefaultInstance(mxy.class, mxyVar);
    }

    private mxy() {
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
                                mpr mprVar = j;
                                if (mprVar == null) {
                                    synchronized (mxy.class) {
                                        mprVar = j;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            j = mprVar;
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
                return new mxy();
            }
            return newMessageInfo(a, "\u0004\u0007\u0000\u0001\u0002\n\u0007\u0000\u0000\u0000\u0002ဈ\u0004\u0003ဈ\u0005\u0004ဈ\u0006\u0006᠌\u0000\u0007ဈ\u0003\t᠌\u0001\n᠌\u0002", new Object[]{"b", "g", "h", "i", "c", myb.b, "f", "d", myb.a, "e", myb.c});
        }
        return (byte) 1;
    }
}
