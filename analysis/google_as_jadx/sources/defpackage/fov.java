package defpackage;
/* compiled from: PG */
/* renamed from: fov  reason: default package */
/* loaded from: classes.dex */
public final class fov extends mnz implements mpl {
    public static final fov a;
    private static volatile mpr i;
    public int b;
    public fou e;
    public boolean g;
    public String c = "";
    public String d = "";
    public moo f = emptyProtobufList();
    public String h = "";

    static {
        fov fovVar = new fov();
        a = fovVar;
        mnz.registerDefaultInstance(fov.class, fovVar);
    }

    private fov() {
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
                                    synchronized (fov.class) {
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
                return new fov();
            }
            return newMessageInfo(a, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004\u001b\u0005ဇ\u0003\u0006ဈ\u0004", new Object[]{"b", "c", "d", "e", "f", fou.class, "g", "h"});
        }
        return (byte) 1;
    }
}
