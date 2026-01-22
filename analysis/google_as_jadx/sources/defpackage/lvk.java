package defpackage;
/* compiled from: PG */
/* renamed from: lvk  reason: default package */
/* loaded from: classes.dex */
public final class lvk extends mnz implements mpl {
    public static final lvk a;
    private static volatile mpr c;
    public moo b = emptyProtobufList();

    static {
        lvk lvkVar = new lvk();
        a = lvkVar;
        mnz.registerDefaultInstance(lvk.class, lvkVar);
    }

    private lvk() {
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
                                    synchronized (lvk.class) {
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
                return new lvk();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"b", lvj.class});
        }
        return (byte) 1;
    }
}
