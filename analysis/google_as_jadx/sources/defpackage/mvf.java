package defpackage;
/* compiled from: PG */
/* renamed from: mvf  reason: default package */
/* loaded from: classes.dex */
public final class mvf extends mnz implements mpl {
    public static final mvf a;
    private static volatile mpr e;
    public int b;
    public String c = "";
    public moo d = emptyProtobufList();

    static {
        mvf mvfVar = new mvf();
        a = mvfVar;
        mnz.registerDefaultInstance(mvf.class, mvfVar);
    }

    private mvf() {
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
                                    synchronized (mvf.class) {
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
                return new mvf();
            }
            return newMessageInfo(a, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u0004\u0002Ȉ\u0003\u001b", new Object[]{"b", "c", "d", mmm.class});
        }
        return (byte) 1;
    }
}
