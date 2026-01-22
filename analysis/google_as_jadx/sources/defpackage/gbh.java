package defpackage;
/* compiled from: PG */
/* renamed from: gbh  reason: default package */
/* loaded from: classes.dex */
public final class gbh extends mnz implements mpl {
    public static final gbh a;
    private static volatile mpr k;
    public int b;
    public int d;
    public int e;
    public float f;
    public int g;
    public boolean h;
    public boolean j;
    public moo c = emptyProtobufList();
    public moo i = mnz.emptyProtobufList();

    static {
        gbh gbhVar = new gbh();
        a = gbhVar;
        mnz.registerDefaultInstance(gbh.class, gbhVar);
    }

    private gbh() {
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
                                mpr mprVar = k;
                                if (mprVar == null) {
                                    synchronized (gbh.class) {
                                        mprVar = k;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            k = mprVar;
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
                return new gbh();
            }
            return newMessageInfo(a, "\u0001\b\u0000\u0001\u0001\n\b\u0000\u0002\u0000\u0001\u001b\u0002င\u0000\u0003င\u0001\u0004ခ\u0002\u0007᠌\u0005\bဇ\u0006\t\u001a\nဇ\u0007", new Object[]{"b", "c", gay.class, "d", "e", "f", "g", gbd.c, "h", "i", "j"});
        }
        return (byte) 1;
    }
}
