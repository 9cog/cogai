package defpackage;
/* compiled from: PG */
/* renamed from: jcn  reason: default package */
/* loaded from: classes.dex */
public final class jcn extends mnz implements mpl {
    public static final jcn a;
    private static volatile mpr f;
    public int b;
    public String c = "";
    public String d = "";
    public String e = "";

    static {
        jcn jcnVar = new jcn();
        a = jcnVar;
        mnz.registerDefaultInstance(jcn.class, jcnVar);
    }

    private jcn() {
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
                                    synchronized (jcn.class) {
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
                return new jcn();
            }
            return newMessageInfo(a, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ለ\u0000\u0002ለ\u0001\u0003ለ\u0002", new Object[]{"b", "c", "d", "e"});
        }
        return (byte) 1;
    }
}
