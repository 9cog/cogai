package defpackage;
/* compiled from: PG */
/* renamed from: cem  reason: default package */
/* loaded from: classes.dex */
public final class cem extends mnz implements mpl {
    public static final cem a;
    private static volatile mpr i;
    public int b;
    public int c;
    public boolean d;
    public int e;
    public boolean f;
    public int g;
    public boolean h;

    static {
        cem cemVar = new cem();
        a = cemVar;
        mnz.registerDefaultInstance(cem.class, cemVar);
    }

    private cem() {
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
                                    synchronized (cem.class) {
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
                return new cem();
            }
            return newMessageInfo(a, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001\u0003င\u0002\u0004ဇ\u0003\u0005င\u0004\u0006ဇ\u0005", new Object[]{"b", "c", "d", "e", "f", "g", "h"});
        }
        return (byte) 1;
    }
}
