package defpackage;
/* compiled from: PG */
/* renamed from: jbm  reason: default package */
/* loaded from: classes.dex */
public final class jbm extends mnz implements mpl {
    public static final jbm a;
    private static volatile mpr f;
    public int b;
    public mqg c;
    public mqg d;
    public moo e = mnz.emptyProtobufList();

    static {
        jbm jbmVar = new jbm();
        a = jbmVar;
        mnz.registerDefaultInstance(jbm.class, jbmVar);
    }

    private jbm() {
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
                                    synchronized (jbm.class) {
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
                return new jbm();
            }
            return newMessageInfo(a, "\u0004\u0003\u0000\u0001\u0002\u0004\u0003\u0000\u0001\u0000\u0002ဉ\u0000\u0003ဉ\u0001\u0004Ț", new Object[]{"b", "c", "d", "e"});
        }
        return (byte) 1;
    }
}
