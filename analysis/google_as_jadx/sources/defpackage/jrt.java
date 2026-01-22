package defpackage;
/* compiled from: PG */
/* renamed from: jrt  reason: default package */
/* loaded from: classes.dex */
public final class jrt extends mnz implements mpl {
    public static final jrt a;
    private static volatile mpr d;
    public int b;
    public int c;

    static {
        jrt jrtVar = new jrt();
        a = jrtVar;
        mnz.registerDefaultInstance(jrt.class, jrtVar);
    }

    private jrt() {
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
                                    synchronized (jrt.class) {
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
                return new jrt();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"b", "c", jrw.a});
        }
        return (byte) 1;
    }
}
