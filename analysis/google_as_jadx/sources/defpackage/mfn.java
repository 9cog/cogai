package defpackage;
/* compiled from: PG */
/* renamed from: mfn  reason: default package */
/* loaded from: classes.dex */
public final class mfn extends mnz implements mpl {
    public static final mfn a;
    private static volatile mpr g;
    public int b;
    public mfm c;
    public moo d = mnz.emptyProtobufList();
    public int e;
    public mfo f;

    static {
        mfn mfnVar = new mfn();
        a = mfnVar;
        mnz.registerDefaultInstance(mfn.class, mfnVar);
    }

    private mfn() {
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
                                mpr mprVar = g;
                                if (mprVar == null) {
                                    synchronized (mfn.class) {
                                        mprVar = g;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            g = mprVar;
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
                return new mfn();
            }
            return newMessageInfo(a, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001a\u0003᠌\u0001\u0004ဉ\u0002", new Object[]{"b", "c", "d", "e", mfd.d, "f"});
        }
        return (byte) 1;
    }
}
