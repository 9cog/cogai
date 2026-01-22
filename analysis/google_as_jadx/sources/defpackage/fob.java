package defpackage;
/* compiled from: PG */
/* renamed from: fob  reason: default package */
/* loaded from: classes.dex */
public final class fob extends mnz implements mpl {
    public static final fob a;
    private static volatile mpr g;
    public int b;
    public int c;
    public int d;
    public String e = "";
    public moo f = emptyProtobufList();

    static {
        fob fobVar = new fob();
        a = fobVar;
        mnz.registerDefaultInstance(fob.class, fobVar);
    }

    private fob() {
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
                                    synchronized (fob.class) {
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
                return new fob();
            }
            return newMessageInfo(a, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002င\u0001\u0003ဈ\u0002\u0004\u001b", new Object[]{"b", "c", fnx.d, "d", "e", "f", foa.class});
        }
        return (byte) 1;
    }
}
