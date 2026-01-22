package defpackage;
/* compiled from: PG */
/* renamed from: nar  reason: default package */
/* loaded from: classes.dex */
public final class nar extends mnz implements mpl {
    public static final nar a;
    private static volatile mpr e;
    public int b;
    public int c;
    public String d = "";

    static {
        nar narVar = new nar();
        a = narVar;
        mnz.registerDefaultInstance(nar.class, narVar);
    }

    private nar() {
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
                                mpr mprVar = e;
                                if (mprVar == null) {
                                    synchronized (nar.class) {
                                        mprVar = e;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            e = mprVar;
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
                return new nar();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"b", "c", nas.a, "d"});
        }
        return (byte) 1;
    }
}
