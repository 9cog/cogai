package defpackage;
/* compiled from: PG */
/* renamed from: lwk  reason: default package */
/* loaded from: classes.dex */
public final class lwk extends mnz implements mpl {
    public static final lwk a;
    private static volatile mpr j;
    public int b;
    public Object d;
    public long g;
    public long h;
    public long i;
    public int c = 0;
    public String e = "";
    public String f = "";

    static {
        lwk lwkVar = new lwk();
        a = lwkVar;
        mnz.registerDefaultInstance(lwk.class, lwkVar);
    }

    private lwk() {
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
                                    synchronized (lwk.class) {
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
                return new lwk();
            }
            return newMessageInfo(a, "\u0004\n\u0001\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000\n<\u0000", new Object[]{"d", "c", "b", "e", "f", "g", "h", "i", lwj.class, lwi.class, lwe.class, lvz.class, lvv.class});
        }
        return (byte) 1;
    }
}
