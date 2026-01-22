package defpackage;
/* compiled from: PG */
/* renamed from: mfl  reason: default package */
/* loaded from: classes.dex */
public final class mfl extends mnz implements mpl {
    public static final mfl a;
    private static volatile mpr g;
    public int b;
    public moo c = mnz.emptyProtobufList();
    public int d;
    public boolean e;
    public boolean f;

    static {
        mfl mflVar = new mfl();
        a = mflVar;
        mnz.registerDefaultInstance(mfl.class, mflVar);
    }

    private mfl() {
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
                                mpr mprVar = g;
                                if (mprVar == null) {
                                    synchronized (mfl.class) {
                                        mprVar = g;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            g = mprVar;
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
                return new mfl();
            }
            return newMessageInfo(a, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001a\u0002င\u0000\u0003ဇ\u0001\u0004ဇ\u0002", new Object[]{"b", "c", "d", "e", "f"});
        }
        return (byte) 1;
    }
}
