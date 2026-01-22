package defpackage;
/* compiled from: PG */
/* renamed from: jhi  reason: default package */
/* loaded from: classes.dex */
public final class jhi extends mnz implements mpl {
    public static final jhi a;
    private static volatile mpr d;
    public int b;
    public long c;

    static {
        jhi jhiVar = new jhi();
        a = jhiVar;
        mnz.registerDefaultInstance(jhi.class, jhiVar);
    }

    private jhi() {
        mmy mmyVar = mmy.b;
        mnz.emptyProtobufList();
        mnz.emptyProtobufList();
        emptyIntList();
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
                                mpr mprVar = d;
                                if (mprVar == null) {
                                    synchronized (jhi.class) {
                                        mprVar = d;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            d = mprVar;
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
                return new jhi();
            }
            return newMessageInfo(a, "\u0004\u0001\u0000\u0001\u0004\u0004\u0001\u0000\u0000\u0000\u0004ဂ\u0003", new Object[]{"b", "c"});
        }
        return (byte) 1;
    }
}
