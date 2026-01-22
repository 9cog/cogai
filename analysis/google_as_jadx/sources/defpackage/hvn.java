package defpackage;
/* compiled from: PG */
/* renamed from: hvn  reason: default package */
/* loaded from: classes.dex */
public final class hvn extends mnz implements mpl {
    public static final hvn a;
    private static volatile mpr i;
    public int b;
    public hvs c;
    public long d;
    public String e = "";
    public int f;
    public long g;
    public long h;

    static {
        hvn hvnVar = new hvn();
        a = hvnVar;
        mnz.registerDefaultInstance(hvn.class, hvnVar);
    }

    private hvn() {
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
                                    synchronized (hvn.class) {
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
                return new hvn();
            }
            return newMessageInfo(a, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001\u0003င\u0003\u0004ဂ\u0004\u0005ဂ\u0005\u0006ဈ\u0002", new Object[]{"b", "c", "d", "f", "g", "h", "e"});
        }
        return (byte) 1;
    }
}
