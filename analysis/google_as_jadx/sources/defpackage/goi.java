package defpackage;
/* compiled from: PG */
/* renamed from: goi  reason: default package */
/* loaded from: classes.dex */
public final class goi extends mnz implements mpl {
    public static final goi a;
    private static volatile mpr j;
    public goj f;
    public int h;
    public boolean i;
    private int k;
    public moo b = emptyProtobufList();
    public String c = "";
    public String d = "";
    public String e = "";
    public String g = "";

    static {
        goi goiVar = new goi();
        a = goiVar;
        mnz.registerDefaultInstance(goi.class, goiVar);
    }

    private goi() {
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
                                    synchronized (goi.class) {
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
                return new goi();
            }
            return newMessageInfo(a, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဉ\u0003\u0006ဈ\u0004\u0007င\u0005\bဇ\u0006", new Object[]{"k", "b", goh.class, "c", "d", "e", "f", "g", "h", "i"});
        }
        return (byte) 1;
    }
}
