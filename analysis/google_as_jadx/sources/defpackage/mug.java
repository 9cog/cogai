package defpackage;
/* compiled from: PG */
/* renamed from: mug  reason: default package */
/* loaded from: classes.dex */
public final class mug extends mnz implements mpl {
    public static final mug a;
    private static volatile mpr j;
    public Object c;
    public int d;
    public int h;
    public boolean i;
    public int b = 0;
    public String e = "";
    public String f = "";
    public moo g = emptyProtobufList();

    static {
        mug mugVar = new mug();
        a = mugVar;
        mnz.registerDefaultInstance(mug.class, mugVar);
    }

    private mug() {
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
                                    synchronized (mug.class) {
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
                return new mug();
            }
            return newMessageInfo(a, "\u0004\n\u0001\u0000\u0001\n\n\u0000\u0001\u0000\u0001\u000b\u0002Ȉ\u0003\f\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b\u0007\tȈ\n\u001b", new Object[]{"c", "b", "d", "e", "h", mup.class, mua.class, muh.class, mub.class, "i", "f", "g", muv.class});
        }
        return (byte) 1;
    }
}
