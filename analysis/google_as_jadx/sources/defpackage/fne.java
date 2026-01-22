package defpackage;
/* compiled from: PG */
/* renamed from: fne  reason: default package */
/* loaded from: classes.dex */
public final class fne extends mnz implements mpl {
    public static final fne a;
    private static volatile mpr c;
    public moo b = emptyProtobufList();

    static {
        fne fneVar = new fne();
        a = fneVar;
        mnz.registerDefaultInstance(fne.class, fneVar);
    }

    private fne() {
        emptyProtobufList();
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
                                mpr mprVar = c;
                                if (mprVar == null) {
                                    synchronized (fne.class) {
                                        mprVar = c;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            c = mprVar;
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
                return new fne();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"b", fmu.class});
        }
        return (byte) 1;
    }
}
