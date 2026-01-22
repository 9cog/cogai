package defpackage;
/* compiled from: PG */
/* renamed from: gbf  reason: default package */
/* loaded from: classes.dex */
public final class gbf extends mnz implements mpl {
    public static final gbf a;
    private static volatile mpr e;
    public Object c;
    public int b = 0;
    public moo d = mnz.emptyProtobufList();

    static {
        gbf gbfVar = new gbf();
        a = gbfVar;
        mnz.registerDefaultInstance(gbf.class, gbfVar);
    }

    private gbf() {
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
                                    synchronized (gbf.class) {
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
                return new gbf();
            }
            return newMessageInfo(a, "\u0001\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001a\u0002<\u0000", new Object[]{"c", "b", "d", gbb.class});
        }
        return (byte) 1;
    }
}
