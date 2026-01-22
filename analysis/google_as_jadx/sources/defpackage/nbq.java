package defpackage;
/* compiled from: PG */
/* renamed from: nbq  reason: default package */
/* loaded from: classes.dex */
public final class nbq extends mnz implements mpl {
    public static final nbq a;
    private static volatile mpr g;
    public int b;
    public int d;
    public boolean f;
    public String c = "";
    public moo e = mnz.emptyProtobufList();

    static {
        nbq nbqVar = new nbq();
        a = nbqVar;
        mnz.registerDefaultInstance(nbq.class, nbqVar);
    }

    private nbq() {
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
                                    synchronized (nbq.class) {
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
                return new nbq();
            }
            return newMessageInfo(a, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003\u001a\u0004ဇ\u0002", new Object[]{"b", "c", "d", nas.a, "e", "f"});
        }
        return (byte) 1;
    }
}
