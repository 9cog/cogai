package defpackage;
/* compiled from: PG */
/* renamed from: gav  reason: default package */
/* loaded from: classes.dex */
public final class gav extends mnz implements mpl {
    public static final gav a;
    private static volatile mpr i;
    public int b;
    public gaw c;
    public gba d;
    public gbh e;
    public moo f = mnz.emptyProtobufList();
    public gau g;
    public gbg h;

    static {
        gav gavVar = new gav();
        a = gavVar;
        mnz.registerDefaultInstance(gav.class, gavVar);
    }

    private gav() {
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
                                    synchronized (gav.class) {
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
                return new gav();
            }
            return newMessageInfo(a, "\u0001\u0006\u0000\u0001\u0001\b\u0006\u0000\u0001\u0000\u0001ဉ\u0000\u0003ဉ\u0002\u0005ဉ\u0004\u0006\u001a\u0007ဉ\u0005\bဉ\u0006", new Object[]{"b", "c", "d", "e", "f", "g", "h"});
        }
        return (byte) 1;
    }
}
