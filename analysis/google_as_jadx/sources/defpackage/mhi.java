package defpackage;
/* compiled from: PG */
/* renamed from: mhi  reason: default package */
/* loaded from: classes.dex */
public final class mhi extends mnz implements mpl {
    public static final mhi a;
    private static volatile mpr g;
    public int b;
    public float d;
    public long e;
    public String c = "";
    public mmy f = mmy.b;

    static {
        mhi mhiVar = new mhi();
        a = mhiVar;
        mnz.registerDefaultInstance(mhi.class, mhiVar);
    }

    private mhi() {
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
                                mpr mprVar = g;
                                if (mprVar == null) {
                                    synchronized (mhi.class) {
                                        mprVar = g;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            g = mprVar;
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
                return new mhi();
            }
            return newMessageInfo(a, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ခ\u0001\u0003ဂ\u0002\u0004ည\u0003", new Object[]{"b", "c", "d", "e", "f"});
        }
        return (byte) 1;
    }
}
