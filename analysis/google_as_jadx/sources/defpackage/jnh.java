package defpackage;
/* compiled from: PG */
/* renamed from: jnh  reason: default package */
/* loaded from: classes.dex */
public final class jnh extends mnz implements mpl {
    public static final jnh a;
    private static volatile mpr d;
    public String b = "";
    public moi c = emptyLongList();
    private int e;

    static {
        jnh jnhVar = new jnh();
        a = jnhVar;
        mnz.registerDefaultInstance(jnh.class, jnhVar);
    }

    private jnh() {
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
                                    synchronized (jnh.class) {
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
                return new jnh();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002%", new Object[]{"e", "b", "c"});
        }
        return (byte) 1;
    }
}
