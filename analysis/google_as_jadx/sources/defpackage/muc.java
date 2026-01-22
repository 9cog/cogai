package defpackage;
/* compiled from: PG */
/* renamed from: muc  reason: default package */
/* loaded from: classes.dex */
public final class muc extends mnz implements mpl {
    public static final muc a;
    private static volatile mpr i;
    public int b;
    public mts c;
    public mtd d;
    public mtf e;
    public mud f;
    public moo g = emptyProtobufList();
    public mof h = emptyIntList();

    static {
        muc mucVar = new muc();
        a = mucVar;
        mnz.registerDefaultInstance(muc.class, mucVar);
    }

    private muc() {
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
                                    synchronized (muc.class) {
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
                return new muc();
            }
            return newMessageInfo(a, "\u0004\u0006\u0000\u0001\u0001\u0007\u0006\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005\u001b\u0007,", new Object[]{"b", "c", "d", "e", "f", "g", mug.class, "h"});
        }
        return (byte) 1;
    }
}
