package defpackage;
/* compiled from: PG */
/* renamed from: bhc  reason: default package */
/* loaded from: classes.dex */
public final class bhc extends mnz implements mpl {
    public static final bhc a;
    private static volatile mpr l;
    public int b;
    public String c = "";
    public String d = "";
    public long e;
    public long f;
    public long g;
    public int h;
    public long i;
    public long j;
    public int k;

    static {
        bhc bhcVar = new bhc();
        a = bhcVar;
        mnz.registerDefaultInstance(bhc.class, bhcVar);
    }

    private bhc() {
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
                                mpr mprVar = l;
                                if (mprVar == null) {
                                    synchronized (bhc.class) {
                                        mprVar = l;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            l = mprVar;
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
                return new bhc();
            }
            return newMessageInfo(a, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006င\u0005\u0007ဂ\u0006\bဂ\u0007\tင\b", new Object[]{"b", "c", "d", "e", "f", "g", "h", "i", "j", "k"});
        }
        return (byte) 1;
    }
}
