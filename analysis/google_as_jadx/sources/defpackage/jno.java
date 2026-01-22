package defpackage;
/* compiled from: PG */
/* renamed from: jno  reason: default package */
/* loaded from: classes.dex */
public final class jno extends mnz implements mpl {
    public static final mog a = new jnn();
    public static final jno b;
    private static volatile mpr h;
    public int c;
    public long e;
    public int f;
    public String d = "";
    public mof g = emptyIntList();

    static {
        jno jnoVar = new jno();
        b = jnoVar;
        mnz.registerDefaultInstance(jno.class, jnoVar);
    }

    private jno() {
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
                                mpr mprVar = h;
                                if (mprVar == null) {
                                    synchronized (jno.class) {
                                        mprVar = h;
                                        if (mprVar == null) {
                                            mprVar = new mnt(b);
                                            h = mprVar;
                                        }
                                    }
                                }
                                return mprVar;
                            }
                            throw null;
                        }
                        return b;
                    }
                    return new mns(b);
                }
                return new jno();
            }
            return newMessageInfo(b, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003᠌\u0002\u0004ࠬ", new Object[]{"c", "d", "e", "f", mxt.a, "g", msu.a});
        }
        return (byte) 1;
    }
}
