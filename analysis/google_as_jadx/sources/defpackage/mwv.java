package defpackage;
/* compiled from: PG */
/* renamed from: mwv  reason: default package */
/* loaded from: classes.dex */
public final class mwv extends mnz implements mpl {
    public static final mwv a;
    private static volatile mpr h;
    public int b;
    public int c;
    public mof d = emptyIntList();
    public String e = "";
    public String f = "";
    public moo g = emptyProtobufList();

    static {
        mwv mwvVar = new mwv();
        a = mwvVar;
        mnz.registerDefaultInstance(mwv.class, mwvVar);
    }

    private mwv() {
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
                                    synchronized (mwv.class) {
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
                return new mwv();
            }
            return newMessageInfo(a, "\u0004\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0002\u0000\u0001\f\u0002\u000b\u0003+\u0004Ȉ\u0005Ȉ\u0006\u001b", new Object[]{"b", "c", "d", "e", "f", "g", mwu.class});
        }
        return (byte) 1;
    }
}
