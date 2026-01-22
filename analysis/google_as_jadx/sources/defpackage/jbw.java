package defpackage;
/* compiled from: PG */
/* renamed from: jbw  reason: default package */
/* loaded from: classes.dex */
public final class jbw extends mnz implements mpl {
    public static final jbw a;
    private static volatile mpr h;
    public int b;
    public jcn c;
    public long d;
    public String e = "";
    public String f = "";
    public String g = "";

    static {
        jbw jbwVar = new jbw();
        a = jbwVar;
        mnz.registerDefaultInstance(jbw.class, jbwVar);
    }

    private jbw() {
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
                                    synchronized (jbw.class) {
                                        mprVar = h;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            h = mprVar;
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
                return new jbw();
            }
            return newMessageInfo(a, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဃ\u0001\u0003ለ\u0002\u0004ለ\u0003\u0005ለ\u0004", new Object[]{"b", "c", "d", "e", "f", "g"});
        }
        return (byte) 1;
    }
}
