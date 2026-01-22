package defpackage;
/* compiled from: PG */
/* renamed from: hhw  reason: default package */
/* loaded from: classes.dex */
public final class hhw extends mnz implements mpl {
    public static final hhw a;
    private static volatile mpr f;
    public int b;
    public String c = "";
    public moo d = emptyProtobufList();
    public int e;

    static {
        hhw hhwVar = new hhw();
        a = hhwVar;
        mnz.registerDefaultInstance(hhw.class, hhwVar);
    }

    private hhw() {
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
                                    synchronized (hhw.class) {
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
                return new hhw();
            }
            return newMessageInfo(a, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ለ\u0000\u0002\u001b\u0003ဌ\u0001", new Object[]{"b", "c", "d", hhs.class, "e"});
        }
        return (byte) 1;
    }
}
