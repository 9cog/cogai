package defpackage;
/* compiled from: PG */
/* renamed from: mvk  reason: default package */
/* loaded from: classes.dex */
public final class mvk extends mnz implements mpl {
    public static final mvk a;
    private static volatile mpr h;
    public int b;
    public int c;
    public int d;
    public String e = "";
    public boolean f;
    public mvm g;

    static {
        mvk mvkVar = new mvk();
        a = mvkVar;
        mnz.registerDefaultInstance(mvk.class, mvkVar);
    }

    private mvk() {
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
                                mpr mprVar = h;
                                if (mprVar == null) {
                                    synchronized (mvk.class) {
                                        mprVar = h;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            h = mprVar;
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
                return new mvk();
            }
            return newMessageInfo(a, "\u0004\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0000\u0000\u0001\f\u0002\u000b\u0003Ȉ\u0004\u0007\u0006ဉ\u0000", new Object[]{"b", "c", "d", "e", "f", "g"});
        }
        return (byte) 1;
    }
}
