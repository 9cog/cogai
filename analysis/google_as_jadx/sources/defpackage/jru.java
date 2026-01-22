package defpackage;
/* compiled from: PG */
/* renamed from: jru  reason: default package */
/* loaded from: classes.dex */
public final class jru extends mnz implements mpl {
    public static final jru a;
    private static volatile mpr e;
    public int b;
    public long c;
    public int d;

    static {
        jru jruVar = new jru();
        a = jruVar;
        mnz.registerDefaultInstance(jru.class, jruVar);
    }

    private jru() {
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
                                    synchronized (jru.class) {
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
                return new jru();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001", new Object[]{"b", "c", "d", jrw.a});
        }
        return (byte) 1;
    }
}
