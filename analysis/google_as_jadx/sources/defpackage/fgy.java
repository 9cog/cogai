package defpackage;
/* compiled from: PG */
/* renamed from: fgy  reason: default package */
/* loaded from: classes.dex */
public final class fgy extends mnz implements mpl {
    public static final fgy a;
    private static volatile mpr i;
    public int b;
    public fgl c;
    public int d;
    public long e;
    public String f = "";
    public moo g = mnz.emptyProtobufList();
    public moo h = mnz.emptyProtobufList();

    static {
        fgy fgyVar = new fgy();
        a = fgyVar;
        mnz.registerDefaultInstance(fgy.class, fgyVar);
    }

    private fgy() {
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
                                mpr mprVar = i;
                                if (mprVar == null) {
                                    synchronized (fgy.class) {
                                        mprVar = i;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            i = mprVar;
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
                return new fgy();
            }
            return newMessageInfo(a, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဋ\u0001\u0003ဃ\u0002\u0004ဈ\u0003\u0005\u001a\u0006\u001a", new Object[]{"b", "c", "d", "e", "f", "g", "h"});
        }
        return (byte) 1;
    }
}
