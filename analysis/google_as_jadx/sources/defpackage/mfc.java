package defpackage;
/* compiled from: PG */
/* renamed from: mfc  reason: default package */
/* loaded from: classes.dex */
public final class mfc extends mnz implements mpl {
    public static final mfc a;
    private static volatile mpr h;
    public int b;
    public int d;
    public mfk g;
    public moo c = mnz.emptyProtobufList();
    public int e = 1;
    public moo f = emptyProtobufList();

    static {
        mfc mfcVar = new mfc();
        a = mfcVar;
        mnz.registerDefaultInstance(mfc.class, mfcVar);
    }

    private mfc() {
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
                                    synchronized (mfc.class) {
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
                return new mfc();
            }
            return newMessageInfo(a, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001a\u0003\u001b\u0004ဉ\u0002\u0005᠌\u0001", new Object[]{"b", "d", mfd.a, "c", "f", mfs.class, "g", "e", mfd.b});
        }
        return (byte) 1;
    }
}
