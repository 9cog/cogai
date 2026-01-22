package defpackage;
/* compiled from: PG */
/* renamed from: muw  reason: default package */
/* loaded from: classes.dex */
public final class muw extends mnz implements mpl {
    public static final muw a;
    private static volatile mpr e;
    public String b = "";
    public moo c = mnz.emptyProtobufList();
    public boolean d;

    static {
        muw muwVar = new muw();
        a = muwVar;
        mnz.registerDefaultInstance(muw.class, muwVar);
    }

    private muw() {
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
                                    synchronized (muw.class) {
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
                return new muw();
            }
            return newMessageInfo(a, "\u0004\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002Ț\u0003\u0007", new Object[]{"b", "c", "d"});
        }
        return (byte) 1;
    }
}
