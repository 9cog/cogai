package defpackage;
/* compiled from: PG */
/* renamed from: gba  reason: default package */
/* loaded from: classes.dex */
public final class gba extends mnz implements mpl {
    public static final mog a = new gaz();
    public static final gba b;
    private static volatile mpr f;
    public int c;
    public mof d = emptyIntList();
    public int e;

    static {
        gba gbaVar = new gba();
        b = gbaVar;
        mnz.registerDefaultInstance(gba.class, gbaVar);
    }

    private gba() {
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
                                    synchronized (gba.class) {
                                        mprVar = f;
                                        if (mprVar == null) {
                                            mprVar = new mnt(b);
                                            f = mprVar;
                                        }
                                    }
                                }
                                return mprVar;
                            }
                            throw null;
                        }
                        return b;
                    }
                    return new mns(b);
                }
                return new gba();
            }
            return newMessageInfo(b, "\u0001\u0002\u0000\u0001\u0001\u0003\u0002\u0000\u0001\u0000\u0001ࠞ\u0003᠌\u0001", new Object[]{"c", "d", gbd.b, "e", gbd.c});
        }
        return (byte) 1;
    }
}
