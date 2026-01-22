package defpackage;
/* compiled from: PG */
/* renamed from: mhd  reason: default package */
/* loaded from: classes.dex */
public final class mhd extends mnz implements mpl {
    public static final mhd a;
    private static volatile mpr e;
    public int b;
    public moo c = emptyProtobufList();
    public String d = "";

    static {
        mhd mhdVar = new mhd();
        a = mhdVar;
        mnz.registerDefaultInstance(mhd.class, mhdVar);
    }

    private mhd() {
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
                                    synchronized (mhd.class) {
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
                return new mhd();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000", new Object[]{"b", "c", mhe.class, "d"});
        }
        return (byte) 1;
    }
}
