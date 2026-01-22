package defpackage;
/* compiled from: PG */
/* renamed from: jdr  reason: default package */
/* loaded from: classes.dex */
public final class jdr extends mnz implements mpl {
    public static final jdr a;
    private static volatile mpr b;

    static {
        jdr jdrVar = new jdr();
        a = jdrVar;
        mnz.registerDefaultInstance(jdr.class, jdrVar);
    }

    private jdr() {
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
                                    synchronized (jdr.class) {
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
                return new jdr();
            }
            return newMessageInfo(a, "\u0000\u0000", null);
        }
        return (byte) 1;
    }
}
