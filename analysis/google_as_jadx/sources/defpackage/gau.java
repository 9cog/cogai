package defpackage;
/* compiled from: PG */
/* renamed from: gau  reason: default package */
/* loaded from: classes.dex */
public final class gau extends mnz implements mpl {
    public static final gau a;
    private static volatile mpr h;
    public int b;
    public int d;
    public int e;
    public moo c = emptyProtobufList();
    public moo f = mnz.emptyProtobufList();
    public mof g = emptyIntList();

    static {
        gau gauVar = new gau();
        a = gauVar;
        mnz.registerDefaultInstance(gau.class, gauVar);
    }

    private gau() {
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
                                    synchronized (gau.class) {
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
                return new gau();
            }
            return newMessageInfo(a, "\u0001\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0003\u0000\u0001\u001b\u0002င\u0000\u0003င\u0001\u0005\u001a\u0006'", new Object[]{"b", "c", gay.class, "d", "e", "f", "g"});
        }
        return (byte) 1;
    }
}
