package defpackage;
/* compiled from: PG */
/* renamed from: mbs  reason: default package */
/* loaded from: classes.dex */
public final class mbs extends mnz implements mpl {
    public static final mbs a;
    private static volatile mpr c;
    public moo b = emptyProtobufList();

    static {
        mbs mbsVar = new mbs();
        a = mbsVar;
        mnz.registerDefaultInstance(mbs.class, mbsVar);
    }

    private mbs() {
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
                                    synchronized (mbs.class) {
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
                return new mbs();
            }
            return newMessageInfo(a, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"b", mbr.class});
        }
        return (byte) 1;
    }
}
