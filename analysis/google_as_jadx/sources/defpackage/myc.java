package defpackage;
/* compiled from: PG */
/* renamed from: myc  reason: default package */
/* loaded from: classes.dex */
public final class myc extends mnz implements mpl {
    public static final myc a;
    private static volatile mpr b;

    static {
        myc mycVar = new myc();
        a = mycVar;
        mnz.registerDefaultInstance(myc.class, mycVar);
    }

    private myc() {
        emptyProtobufList();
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
                                mpr mprVar = b;
                                if (mprVar == null) {
                                    synchronized (myc.class) {
                                        mprVar = b;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            b = mprVar;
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
                return new myc();
            }
            return newMessageInfo(a, "\u0001\u0000", null);
        }
        return (byte) 1;
    }
}
