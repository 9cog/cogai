package defpackage;
/* compiled from: PG */
/* renamed from: mgi  reason: default package */
/* loaded from: classes.dex */
public final class mgi extends mnz implements mpl {
    public static final mgi a;
    private static volatile mpr d;
    public int b;
    public moo c = emptyProtobufList();

    static {
        mgi mgiVar = new mgi();
        a = mgiVar;
        mnz.registerDefaultInstance(mgi.class, mgiVar);
    }

    private mgi() {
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
                                mpr mprVar = d;
                                if (mprVar == null) {
                                    synchronized (mgi.class) {
                                        mprVar = d;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            d = mprVar;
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
                return new mgi();
            }
            return newMessageInfo(a, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"b", "c", met.class});
        }
        return (byte) 1;
    }
}
