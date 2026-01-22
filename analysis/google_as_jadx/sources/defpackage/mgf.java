package defpackage;
/* compiled from: PG */
/* renamed from: mgf  reason: default package */
/* loaded from: classes.dex */
public final class mgf extends mnz implements mpl {
    public static final mgf a;
    private static volatile mpr b;

    static {
        mgf mgfVar = new mgf();
        a = mgfVar;
        mnz.registerDefaultInstance(mgf.class, mgfVar);
    }

    private mgf() {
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
                                mpr mprVar = b;
                                if (mprVar == null) {
                                    synchronized (mgf.class) {
                                        mprVar = b;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            b = mprVar;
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
                return new mgf();
            }
            return newMessageInfo(a, "\u0000\u0000", null);
        }
        return (byte) 1;
    }
}
