package defpackage;
/* compiled from: PG */
/* renamed from: mrl  reason: default package */
/* loaded from: classes.dex */
public final class mrl extends mnz implements mpl {
    public static final mrl a;
    private static volatile mpr c;
    public mrp b;
    private int d;

    static {
        mrl mrlVar = new mrl();
        a = mrlVar;
        mnz.registerDefaultInstance(mrl.class, mrlVar);
    }

    private mrl() {
        emptyProtobufList();
        emptyProtobufList();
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
                                mpr mprVar = c;
                                if (mprVar == null) {
                                    synchronized (mrl.class) {
                                        mprVar = c;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            c = mprVar;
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
                return new mrl();
            }
            return newMessageInfo(a, "\u0001\u0001\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0000\u0002ဉ\u0000", new Object[]{"d", "b"});
        }
        return (byte) 1;
    }
}
