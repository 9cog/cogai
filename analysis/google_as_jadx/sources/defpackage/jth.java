package defpackage;
/* compiled from: PG */
/* renamed from: jth  reason: default package */
/* loaded from: classes.dex */
public final class jth extends mnz implements mpl {
    public static final jth a;
    private static volatile mpr i;
    public int b;
    public int c;
    public moo d = mnz.emptyProtobufList();
    public int e;
    public int f;
    public int g;
    public boolean h;

    static {
        jth jthVar = new jth();
        a = jthVar;
        mnz.registerDefaultInstance(jth.class, jthVar);
    }

    private jth() {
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
                                mpr mprVar = i;
                                if (mprVar == null) {
                                    synchronized (jth.class) {
                                        mprVar = i;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            i = mprVar;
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
                return new jth();
            }
            return newMessageInfo(a, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001a\u0003င\u0001\u0004င\u0002\u0005᠌\u0003\u0006ဇ\u0004", new Object[]{"b", "c", myp.c, "d", "e", "f", "g", myp.d, "h"});
        }
        return (byte) 1;
    }
}
