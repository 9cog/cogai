package defpackage;
/* compiled from: PG */
/* renamed from: mty  reason: default package */
/* loaded from: classes.dex */
public final class mty extends mnz implements mpl {
    public static final mty a;
    private static volatile mpr e;
    public String b = "";
    public boolean c;
    public boolean d;

    static {
        mty mtyVar = new mty();
        a = mtyVar;
        mnz.registerDefaultInstance(mty.class, mtyVar);
    }

    private mty() {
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
                                    synchronized (mty.class) {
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
                return new mty();
            }
            return newMessageInfo(a, "\u0004\u0003\u0000\u0000\u0001\u0004\u0003\u0000\u0000\u0000\u0001Ȉ\u0003\u0007\u0004\u0007", new Object[]{"b", "c", "d"});
        }
        return (byte) 1;
    }
}
