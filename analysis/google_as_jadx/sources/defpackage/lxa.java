package defpackage;
/* compiled from: PG */
/* renamed from: lxa  reason: default package */
/* loaded from: classes.dex */
public final class lxa extends mnz implements mpl {
    public static final lxa a;
    private static volatile mpr f;
    public int b;
    public moo c = emptyProtobufList();
    public long d;
    public long e;

    static {
        lxa lxaVar = new lxa();
        a = lxaVar;
        mnz.registerDefaultInstance(lxa.class, lxaVar);
    }

    private lxa() {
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
                                mpr mprVar = f;
                                if (mprVar == null) {
                                    synchronized (lxa.class) {
                                        mprVar = f;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            f = mprVar;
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
                return new lxa();
            }
            return newMessageInfo(a, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဃ\u0000\u0003ဃ\u0001", new Object[]{"b", "c", lwz.class, "d", "e"});
        }
        return (byte) 1;
    }
}
