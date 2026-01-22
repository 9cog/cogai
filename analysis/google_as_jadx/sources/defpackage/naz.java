package defpackage;
/* compiled from: PG */
/* renamed from: naz  reason: default package */
/* loaded from: classes.dex */
public final class naz extends mnz implements mpl {
    public static final naz a;
    private static volatile mpr b;

    static {
        naz nazVar = new naz();
        a = nazVar;
        mnz.registerDefaultInstance(naz.class, nazVar);
    }

    private naz() {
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
                                    synchronized (naz.class) {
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
                return new naz();
            }
            return newMessageInfo(a, "\u0001\u0000", null);
        }
        return (byte) 1;
    }
}
