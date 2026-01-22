package defpackage;
/* compiled from: PG */
/* renamed from: ncn  reason: default package */
/* loaded from: classes.dex */
public final class ncn extends mnz implements mpl {
    public static final ncn a;
    private static volatile mpr d;
    public int b;
    public String c = "";

    static {
        ncn ncnVar = new ncn();
        a = ncnVar;
        mnz.registerDefaultInstance(ncn.class, ncnVar);
    }

    private ncn() {
    }

    public static /* synthetic */ void a(ncn ncnVar) {
        ncnVar.b |= 1;
        ncnVar.c = "*";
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
                                    synchronized (ncn.class) {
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
                return new ncn();
            }
            return newMessageInfo(a, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"b", "c"});
        }
        return (byte) 1;
    }
}
