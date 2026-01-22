package defpackage;
/* compiled from: PG */
/* renamed from: muz  reason: default package */
/* loaded from: classes.dex */
public final class muz extends mnz implements mpl {
    public static final muz a;
    private static volatile mpr h;
    public int b;
    public String c = "";
    public mtc d;
    public mtr e;
    public muy f;
    public mtz g;

    static {
        muz muzVar = new muz();
        a = muzVar;
        mnz.registerDefaultInstance(muz.class, muzVar);
    }

    private muz() {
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
                                mpr mprVar = h;
                                if (mprVar == null) {
                                    synchronized (muz.class) {
                                        mprVar = h;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            h = mprVar;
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
                return new muz();
            }
            return newMessageInfo(a, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000\u0003ဉ\u0001\u0004ဉ\u0002\u0005ဉ\u0003", new Object[]{"b", "c", "d", "e", "f", "g"});
        }
        return (byte) 1;
    }
}
