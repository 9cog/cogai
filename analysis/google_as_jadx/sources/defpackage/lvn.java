package defpackage;
/* compiled from: PG */
/* renamed from: lvn  reason: default package */
/* loaded from: classes.dex */
public final class lvn extends mnz implements mpl {
    public static final lvn a;
    private static volatile mpr f;
    public int b;
    public int c = 0;
    public Object d;
    public long e;

    static {
        lvn lvnVar = new lvn();
        a = lvnVar;
        mnz.registerDefaultInstance(lvn.class, lvnVar);
    }

    private lvn() {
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
                                    synchronized (lvn.class) {
                                        mprVar = f;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            f = mprVar;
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
                return new lvn();
            }
            return newMessageInfo(a, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဂ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000", new Object[]{"d", "c", "b", "e", lvl.class, lvm.class, lvk.class, lvi.class});
        }
        return (byte) 1;
    }
}
