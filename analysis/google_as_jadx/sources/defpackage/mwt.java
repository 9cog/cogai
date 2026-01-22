package defpackage;
/* compiled from: PG */
/* renamed from: mwt  reason: default package */
/* loaded from: classes.dex */
public final class mwt extends mnz implements mpl {
    public static final mwt a;
    private static volatile mpr l;
    public int b;
    public Object d;
    public int e;
    public int i;
    public boolean j;
    public mws k;
    public int c = 0;
    public String f = "";
    public String g = "";
    public moo h = emptyProtobufList();

    static {
        mwt mwtVar = new mwt();
        a = mwtVar;
        mnz.registerDefaultInstance(mwt.class, mwtVar);
    }

    private mwt() {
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
                                mpr mprVar = l;
                                if (mprVar == null) {
                                    synchronized (mwt.class) {
                                        mprVar = l;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            l = mprVar;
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
                return new mwt();
            }
            return newMessageInfo(a, "\u0004\u000b\u0001\u0001\u0001\u000b\u000b\u0000\u0001\u0000\u0001\u000b\u0002Ȉ\u0003\f\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b\u0007\tȈ\n\u001b\u000bဉ\u0000", new Object[]{"d", "c", "b", "e", "f", "i", mxd.class, mwl.class, mwv.class, mwm.class, "j", "g", "h", mxf.class, "k"});
        }
        return (byte) 1;
    }
}
