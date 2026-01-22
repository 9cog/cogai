package defpackage;
/* compiled from: PG */
/* renamed from: mli  reason: default package */
/* loaded from: classes.dex */
public final class mli extends mnz implements mpl {
    public static final mli a;
    private static volatile mpr b;
    private mpf c = mpf.a;

    static {
        mli mliVar = new mli();
        a = mliVar;
        mnz.registerDefaultInstance(mli.class, mliVar);
    }

    private mli() {
        mnz.emptyProtobufList();
        mnz.emptyProtobufList();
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
                                    synchronized (mli.class) {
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
                return new mli();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"c", mlh.a});
        }
        return (byte) 1;
    }
}
