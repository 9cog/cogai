package defpackage;
/* compiled from: PG */
/* renamed from: hip  reason: default package */
/* loaded from: classes.dex */
public final class hip extends mnz implements mpl {
    public static final hip a;
    private static volatile mpr b;

    static {
        hip hipVar = new hip();
        a = hipVar;
        mnz.registerDefaultInstance(hip.class, hipVar);
    }

    private hip() {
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
                                    synchronized (hip.class) {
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
                return new hip();
            }
            return newMessageInfo(a, "\u0004\u0000", null);
        }
        return (byte) 1;
    }
}
