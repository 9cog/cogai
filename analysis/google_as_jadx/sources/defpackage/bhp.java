package defpackage;
/* compiled from: PG */
/* renamed from: bhp  reason: default package */
/* loaded from: classes.dex */
public final class bhp extends mnz implements mpl {
    public static final bhp a;
    private static volatile mpr j;
    public int b;
    public String c = "";
    public String d = "";
    public long e;
    public long f;
    public long g;
    public int h;
    public long i;

    static {
        bhp bhpVar = new bhp();
        a = bhpVar;
        mnz.registerDefaultInstance(bhp.class, bhpVar);
    }

    private bhp() {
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
                                    synchronized (bhp.class) {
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
                return new bhp();
            }
            return newMessageInfo(a, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006᠌\u0005\u0007ဂ\u0006", new Object[]{"b", "c", "d", "e", "f", "g", "h", msr.a, "i"});
        }
        return (byte) 1;
    }
}
