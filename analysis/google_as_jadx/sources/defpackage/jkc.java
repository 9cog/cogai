package defpackage;
/* compiled from: PG */
/* renamed from: jkc  reason: default package */
/* loaded from: classes.dex */
public final class jkc extends mnz implements mpl {
    public static final jkc a;
    private static volatile mpr g;
    public int b;
    public int c = 16000;
    public int d = 1;
    public int e = 2;
    public jkb f;

    static {
        jkc jkcVar = new jkc();
        a = jkcVar;
        mnz.registerDefaultInstance(jkc.class, jkcVar);
    }

    private jkc() {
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
                                    synchronized (jkc.class) {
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
                return new jkc();
            }
            return newMessageInfo(a, "\u0004\u0004\u0000\u0001\u0002\f\u0004\u0000\u0000\u0000\u0002ဋ\u0001\u0003ဋ\u0002\u0004ဋ\u0003\fဉ\b", new Object[]{"b", "c", "d", "e", "f"});
        }
        return (byte) 1;
    }
}
