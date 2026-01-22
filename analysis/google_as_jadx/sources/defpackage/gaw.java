package defpackage;
/* compiled from: PG */
/* renamed from: gaw  reason: default package */
/* loaded from: classes.dex */
public final class gaw extends mnz implements mpl {
    public static final gaw a;
    private static volatile mpr h;
    public int b;
    public mnj d;
    public gbi e;
    public int g;
    public moo c = emptyProtobufList();
    public moo f = mnz.emptyProtobufList();

    static {
        gaw gawVar = new gaw();
        a = gawVar;
        mnz.registerDefaultInstance(gaw.class, gawVar);
    }

    private gaw() {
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
                                    synchronized (gaw.class) {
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
                return new gaw();
            }
            return newMessageInfo(a, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0002\u0000\u0001\u001b\u0002ဉ\u0000\u0003ဉ\u0001\u0005\u001a\u0006င\u0002", new Object[]{"b", "c", gbc.class, "d", "e", "f", "g"});
        }
        return (byte) 1;
    }
}
