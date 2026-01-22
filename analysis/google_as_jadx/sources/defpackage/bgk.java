package defpackage;
/* compiled from: PG */
/* renamed from: bgk  reason: default package */
/* loaded from: classes.dex */
public final class bgk extends mnz implements mpl {
    public static final bgk a;
    private static volatile mpr i;
    public int b;
    public int c;
    public int d;
    public int e;
    public String f = "";
    public long g;
    public int h;

    static {
        bgk bgkVar = new bgk();
        a = bgkVar;
        mnz.registerDefaultInstance(bgk.class, bgkVar);
    }

    private bgk() {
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
                                    synchronized (bgk.class) {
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
                return new bgk();
            }
            return newMessageInfo(a, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004ဈ\u0003\u0005ဂ\u0004\u0006င\u0005", new Object[]{"b", "c", bgd.g, "d", mye.a, "e", gid.a, "f", "g", "h"});
        }
        return (byte) 1;
    }
}
