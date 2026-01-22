package defpackage;
/* compiled from: PG */
/* renamed from: lwy  reason: default package */
/* loaded from: classes.dex */
public final class lwy extends mnz implements mpl {
    public static final lwy a;
    private static volatile mpr i;
    public int b;
    public lwo c;
    public int d;
    public long e;
    public long f;
    public String g = "";
    public int h;

    static {
        lwy lwyVar = new lwy();
        a = lwyVar;
        mnz.registerDefaultInstance(lwy.class, lwyVar);
    }

    private lwy() {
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
                                    synchronized (lwy.class) {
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
                return new lwy();
            }
            return newMessageInfo(a, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဈ\u0004\u0006င\u0005", new Object[]{"b", "c", "d", lxi.d, "e", "f", "g", "h"});
        }
        return (byte) 1;
    }
}
