package defpackage;
/* compiled from: PG */
/* renamed from: jhf  reason: default package */
/* loaded from: classes.dex */
public final class jhf extends mnz implements mpl {
    public static final jhf a;
    private static volatile mpr f;
    public int b;
    public Object d;
    public int c = 0;
    public String e = "";

    static {
        jhf jhfVar = new jhf();
        a = jhfVar;
        mnz.registerDefaultInstance(jhf.class, jhfVar);
    }

    private jhf() {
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
                                    synchronized (jhf.class) {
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
                return new jhf();
            }
            return newMessageInfo(a, "\u0004\u0006\u0001\u0001\u0001\n\u0006\u0000\u0000\u0000\u00018\u0000\u0002:\u0000\u00033\u0000\u0004;\u0000\u0005=\u0000\nဈ\u0000", new Object[]{"d", "c", "b", "e"});
        }
        return (byte) 1;
    }
}
