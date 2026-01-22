package defpackage;
/* compiled from: PG */
/* renamed from: fmr  reason: default package */
/* loaded from: classes.dex */
public final class fmr extends mnz implements mpl {
    public static final fmr a;
    private static volatile mpr n;
    public int b;
    public int c;
    public int d;
    public int e;
    public String f = "";
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public long m;

    static {
        fmr fmrVar = new fmr();
        a = fmrVar;
        mnz.registerDefaultInstance(fmr.class, fmrVar);
    }

    private fmr() {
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
                                mpr mprVar = n;
                                if (mprVar == null) {
                                    synchronized (fmr.class) {
                                        mprVar = n;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            n = mprVar;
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
                return new fmr();
            }
            mod modVar = fmq.c;
            mod modVar2 = fmq.d;
            return newMessageInfo(a, "\u0004\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004ဈ\u0003\u0005င\u0004\u0006᠌\u0005\u0007᠌\u0006\bင\u0007\tင\b\n᠌\t\u000bဂ\n", new Object[]{"b", "c", modVar, "d", modVar2, "e", modVar2, "f", "g", "h", fmq.e, "i", fmq.a, "j", "k", "l", fmq.b, "m"});
        }
        return (byte) 1;
    }
}
