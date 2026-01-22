package defpackage;
/* compiled from: PG */
/* renamed from: jsz  reason: default package */
/* loaded from: classes.dex */
public final class jsz extends mnz implements mpl {
    public static final jsz a;
    private static volatile mpr h;
    public int b;
    public moo c = mnz.emptyProtobufList();
    public moe d = emptyFloatList();
    public moo e = emptyProtobufList();
    public String f = "";
    public moo g = emptyProtobufList();

    static {
        jsz jszVar = new jsz();
        a = jszVar;
        mnz.registerDefaultInstance(jsz.class, jszVar);
    }

    private jsz() {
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
                                    synchronized (jsz.class) {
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
                return new jsz();
            }
            return newMessageInfo(a, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001a\u0002\u0013\u0003\u001b\u0004ဈ\u0000\u0005\u001b", new Object[]{"b", "c", "d", "e", mxr.class, "f", "g", jtq.class});
        }
        return (byte) 1;
    }
}
