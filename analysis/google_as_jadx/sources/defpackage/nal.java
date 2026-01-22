package defpackage;
/* compiled from: PG */
/* renamed from: nal  reason: default package */
/* loaded from: classes.dex */
public final class nal extends mnz implements mpl {
    public static final nal a;
    private static volatile mpr b;
    private mpf c = mpf.a;

    static {
        nal nalVar = new nal();
        a = nalVar;
        mnz.registerDefaultInstance(nal.class, nalVar);
    }

    private nal() {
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
                                    synchronized (nal.class) {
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
                return new nal();
            }
            return newMessageInfo(a, "\u0001\u0001\u0000\u0000\u0003\u0003\u0001\u0001\u0000\u0000\u00032", new Object[]{"c", nak.a});
        }
        return (byte) 1;
    }
}
