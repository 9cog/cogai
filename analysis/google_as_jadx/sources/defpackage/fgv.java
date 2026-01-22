package defpackage;
/* compiled from: PG */
/* renamed from: fgv  reason: default package */
/* loaded from: classes.dex */
public final class fgv extends mnz implements mpl {
    public static final fgv a;
    private static volatile mpr i;
    public int b;
    public fgl c;
    public long d;
    public int e;
    public int f;
    public int g;
    public fgu h;

    static {
        fgv fgvVar = new fgv();
        a = fgvVar;
        mnz.registerDefaultInstance(fgv.class, fgvVar);
    }

    private fgv() {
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
                                    synchronized (fgv.class) {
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
                return new fgv();
            }
            return newMessageInfo(a, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဃ\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006ဉ\u0005", new Object[]{"b", "c", "d", "e", "f", "g", "h"});
        }
        return (byte) 1;
    }
}
