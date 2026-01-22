package defpackage;
/* compiled from: PG */
/* renamed from: khc  reason: default package */
/* loaded from: classes.dex */
public final class khc extends mnz implements mpl {
    public static final khc a;
    private static volatile mpr e;
    public int b;
    public String c = "";
    public moo d = emptyProtobufList();
    private int f;

    static {
        khc khcVar = new khc();
        a = khcVar;
        mnz.registerDefaultInstance(khc.class, khcVar);
    }

    private khc() {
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
                                mpr mprVar = e;
                                if (mprVar == null) {
                                    synchronized (khc.class) {
                                        mprVar = e;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            e = mprVar;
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
                return new khc();
            }
            return newMessageInfo(a, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b", new Object[]{"f", "b", "c", "d", kgm.class});
        }
        return (byte) 1;
    }
}
