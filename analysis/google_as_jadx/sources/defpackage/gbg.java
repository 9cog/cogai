package defpackage;
/* compiled from: PG */
/* renamed from: gbg  reason: default package */
/* loaded from: classes.dex */
public final class gbg extends mnz implements mpl {
    public static final gbg a;
    private static volatile mpr f;
    public int b;
    public moo c;
    public int d;
    public moo e;

    static {
        gbg gbgVar = new gbg();
        a = gbgVar;
        mnz.registerDefaultInstance(gbg.class, gbgVar);
    }

    private gbg() {
        emptyProtobufList();
        this.c = emptyProtobufList();
        mnz.emptyProtobufList();
        this.e = emptyProtobufList();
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
                                    synchronized (gbg.class) {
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
                return new gbg();
            }
            return newMessageInfo(a, "\u0001\u0003\u0000\u0001\u0002\u0005\u0003\u0000\u0002\u0000\u0002င\u0000\u0004\u001b\u0005\u001b", new Object[]{"b", "d", "c", gbc.class, "e", gbf.class});
        }
        return (byte) 1;
    }
}
