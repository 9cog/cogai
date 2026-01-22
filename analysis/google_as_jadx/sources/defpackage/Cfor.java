package defpackage;
/* compiled from: PG */
/* renamed from: for  reason: invalid class name and default package */
/* loaded from: classes.dex */
public final class Cfor extends mnz implements mpl {
    public static final Cfor a;
    private static volatile mpr k;
    public int b;
    public long c;
    public long d;
    public boolean e;
    public boolean g;
    public foq j;
    public moo f = emptyProtobufList();
    public String h = "";
    public String i = "";

    static {
        Cfor cfor = new Cfor();
        a = cfor;
        mnz.registerDefaultInstance(Cfor.class, cfor);
    }

    private Cfor() {
    }

    public final void a() {
        moo mooVar = this.f;
        if (!mooVar.c()) {
            this.f = mnz.mutableCopy(mooVar);
        }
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
                                mpr mprVar = k;
                                if (mprVar == null) {
                                    synchronized (Cfor.class) {
                                        mprVar = k;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            k = mprVar;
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
                return new Cfor();
            }
            return newMessageInfo(a, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဇ\u0002\u0004\u001b\u0005ဇ\u0003\u0006ဈ\u0004\u0007ဈ\u0005\bဉ\u0006", new Object[]{"b", "c", "d", "e", "f", fot.class, "g", "h", "i", "j"});
        }
        return (byte) 1;
    }
}
