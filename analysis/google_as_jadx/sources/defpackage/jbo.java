package defpackage;
/* compiled from: PG */
/* renamed from: jbo  reason: default package */
/* loaded from: classes.dex */
public final class jbo extends mnz implements mpl {
    public static final jbo a;
    private static volatile mpr e;
    public int b;
    public String c = "";
    public long d;

    static {
        jbo jboVar = new jbo();
        a = jboVar;
        mnz.registerDefaultInstance(jbo.class, jboVar);
    }

    private jbo() {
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
                                    synchronized (jbo.class) {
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
                return new jbo();
            }
            return newMessageInfo(a, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ለ\u0000\u0002ဃ\u0001", new Object[]{"b", "c", "d"});
        }
        return (byte) 1;
    }
}
