package defpackage;
/* compiled from: PG */
/* renamed from: lvh  reason: default package */
/* loaded from: classes.dex */
public final class lvh extends mnz implements mpl {
    public static final lvh a;
    private static volatile mpr b;

    static {
        lvh lvhVar = new lvh();
        a = lvhVar;
        mnz.registerDefaultInstance(lvh.class, lvhVar);
    }

    private lvh() {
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
                                    synchronized (lvh.class) {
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
                return new lvh();
            }
            return newMessageInfo(a, "\u0000\u0000", null);
        }
        return (byte) 1;
    }
}
