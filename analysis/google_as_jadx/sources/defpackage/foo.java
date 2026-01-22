package defpackage;
/* compiled from: PG */
/* renamed from: foo  reason: default package */
/* loaded from: classes.dex */
public final class foo extends mnz implements mpl {
    public static final foo a;
    private static volatile mpr p;
    public int b;
    public long c;
    public fpg d;
    public boolean e;
    public int f;
    public fnq g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;
    public moo m = emptyProtobufList();
    public int n;
    public boolean o;

    static {
        foo fooVar = new foo();
        a = fooVar;
        mnz.registerDefaultInstance(foo.class, fooVar);
    }

    private foo() {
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
                                mpr mprVar = p;
                                if (mprVar == null) {
                                    synchronized (foo.class) {
                                        mprVar = p;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            p = mprVar;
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
                return new foo();
            }
            return newMessageInfo(a, "\u0001\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဉ\u0001\u0002ဇ\u0002\u0003ဉ\u0004\u0004ဇ\u0005\u0005ဇ\u0006\u0006ဇ\u0007\u0007င\u0003\bဂ\u0000\tဇ\b\nင\t\u000b\u001b\f᠌\n\rဇ\u000b", new Object[]{"b", "d", "e", "g", "h", "i", "j", "f", "c", "k", "l", "m", fop.class, "n", fpb.e, "o"});
        }
        return (byte) 1;
    }
}
