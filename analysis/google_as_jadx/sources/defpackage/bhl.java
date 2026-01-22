package defpackage;
/* compiled from: PG */
/* renamed from: bhl  reason: default package */
/* loaded from: classes.dex */
public final class bhl extends mnz implements mpl {
    public static final bhl a;
    private static volatile mpr i;
    public int b;
    public String c = "";
    public String d = "";
    public long e;
    public long f;
    public long g;
    public long h;

    static {
        bhl bhlVar = new bhl();
        a = bhlVar;
        mnz.registerDefaultInstance(bhl.class, bhlVar);
    }

    private bhl() {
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
                                    synchronized (bhl.class) {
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
                return new bhl();
            }
            return newMessageInfo(a, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005", new Object[]{"b", "c", "d", "e", "f", "g", "h"});
        }
        return (byte) 1;
    }
}
