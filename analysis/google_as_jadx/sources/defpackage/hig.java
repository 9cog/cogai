package defpackage;
/* compiled from: PG */
/* renamed from: hig  reason: default package */
/* loaded from: classes.dex */
public final class hig extends mnz implements mpl {
    public static final hig a;
    private static volatile mpr d;
    public String b = "";
    public boolean c;

    static {
        hig higVar = new hig();
        a = higVar;
        mnz.registerDefaultInstance(hig.class, higVar);
    }

    private hig() {
        mnz.emptyProtobufList();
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
                                    synchronized (hig.class) {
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
                return new hig();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0000\u0000\u0001Ȉ\u0003\u0007", new Object[]{"b", "c"});
        }
        return (byte) 1;
    }
}
