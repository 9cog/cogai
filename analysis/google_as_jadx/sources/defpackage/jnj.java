package defpackage;
/* compiled from: PG */
/* renamed from: jnj  reason: default package */
/* loaded from: classes.dex */
public final class jnj extends mnz implements mpl {
    public static final jnj a;
    private static volatile mpr i;
    public int b;
    public long c;
    public long f;
    public String d = "";
    public String e = "";
    public String g = "";
    public moo h = emptyProtobufList();

    static {
        jnj jnjVar = new jnj();
        a = jnjVar;
        mnz.registerDefaultInstance(jnj.class, jnjVar);
    }

    private jnj() {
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
                                    synchronized (jnj.class) {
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
                return new jnj();
            }
            return newMessageInfo(a, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ဈ\u0004\u0006\u001b", new Object[]{"b", "c", "d", "e", "f", "g", "h", jnh.class});
        }
        return (byte) 1;
    }
}
