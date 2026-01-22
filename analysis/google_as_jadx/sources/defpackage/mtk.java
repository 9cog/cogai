package defpackage;
/* compiled from: PG */
/* renamed from: mtk  reason: default package */
/* loaded from: classes.dex */
public final class mtk extends mnz implements mpl {
    public static final mtk a;
    private static volatile mpr e;
    public int b;
    public int c;
    public String d = "";

    static {
        mtk mtkVar = new mtk();
        a = mtkVar;
        mnz.registerDefaultInstance(mtk.class, mtkVar);
    }

    private mtk() {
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
                                mpr mprVar = e;
                                if (mprVar == null) {
                                    synchronized (mtk.class) {
                                        mprVar = e;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            e = mprVar;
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
                return new mtk();
            }
            return newMessageInfo(a, "\u0004\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\u000b\u0003Ȉ", new Object[]{"b", "c", "d"});
        }
        return (byte) 1;
    }
}
