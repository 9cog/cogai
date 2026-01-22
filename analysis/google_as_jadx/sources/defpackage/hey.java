package defpackage;
/* compiled from: PG */
/* renamed from: hey  reason: default package */
/* loaded from: classes.dex */
public final class hey extends mnz implements mpl {
    public static final hey a;
    private static volatile mpr e;
    public int b;
    public String c = "";
    public moo d = emptyProtobufList();

    static {
        hey heyVar = new hey();
        a = heyVar;
        mnz.registerDefaultInstance(hey.class, heyVar);
    }

    private hey() {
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
                                mpr mprVar = e;
                                if (mprVar == null) {
                                    synchronized (hey.class) {
                                        mprVar = e;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            e = mprVar;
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
                return new hey();
            }
            return newMessageInfo(a, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"b", "c", "d", hfa.class});
        }
        return (byte) 1;
    }
}
