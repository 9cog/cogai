package defpackage;
/* compiled from: PG */
/* renamed from: hhk  reason: default package */
/* loaded from: classes.dex */
public final class hhk extends mnz implements mpl {
    public static final hhk a;
    private static volatile mpr c;
    public int b;

    static {
        hhk hhkVar = new hhk();
        a = hhkVar;
        mnz.registerDefaultInstance(hhk.class, hhkVar);
    }

    private hhk() {
        emptyIntList();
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
                                    synchronized (hhk.class) {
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
                return new hhk();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0000\u0004\u0004\u0001\u0000\u0000\u0000\u0004\u0004", new Object[]{"b"});
        }
        return (byte) 1;
    }
}
