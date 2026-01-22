package defpackage;
/* compiled from: PG */
/* renamed from: mgy  reason: default package */
/* loaded from: classes.dex */
public final class mgy extends mnz implements mpl {
    public static final mgy a;
    private static volatile mpr i;
    public int b;
    public String c = "";
    public int d;
    public int e;
    public int f;
    public int g;
    public mgz h;

    static {
        mgy mgyVar = new mgy();
        a = mgyVar;
        mnz.registerDefaultInstance(mgy.class, mgyVar);
    }

    private mgy() {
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
                                    synchronized (mgy.class) {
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
                return new mgy();
            }
            return newMessageInfo(a, "\u0004\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0003င\u0001\u0004င\u0002\u0005င\u0003\u0006င\u0004\u0007ဉ\u0005", new Object[]{"b", "c", "d", "e", "f", "g", "h"});
        }
        return (byte) 1;
    }
}
