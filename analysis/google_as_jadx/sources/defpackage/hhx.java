package defpackage;
/* compiled from: PG */
/* renamed from: hhx  reason: default package */
/* loaded from: classes.dex */
public final class hhx extends mnz implements mpl {
    public static final hhx a;
    private static volatile mpr j;
    public int b;
    public String c = "";
    public moo d = emptyProtobufList();
    public int e;
    public boolean f;
    public int g;
    public int h;
    public int i;

    static {
        hhx hhxVar = new hhx();
        a = hhxVar;
        mnz.registerDefaultInstance(hhx.class, hhxVar);
    }

    private hhx() {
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
                                mpr mprVar = j;
                                if (mprVar == null) {
                                    synchronized (hhx.class) {
                                        mprVar = j;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            j = mprVar;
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
                return new hhx();
            }
            return newMessageInfo(a, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001ለ\u0000\u0002\u001b\u0003ဌ\u0001\u0004ဇ\u0002\u0005င\u0003\u0006င\u0004\u0007ဌ\u0005", new Object[]{"b", "c", "d", hhs.class, "e", "f", "g", "h", "i"});
        }
        return (byte) 1;
    }
}
