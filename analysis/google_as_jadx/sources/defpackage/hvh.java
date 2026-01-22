package defpackage;
/* compiled from: PG */
/* renamed from: hvh  reason: default package */
/* loaded from: classes.dex */
public final class hvh extends mnz implements mpl {
    public static final hvh a;
    private static volatile mpr r;
    public int b;
    public long e;
    public int f;
    public ncm h;
    public long j;
    public ncm k;
    public int m;
    public int n;
    public mmm q;
    public String c = "";
    public String d = "";
    public String g = "";
    public String i = "";
    public moo l = emptyProtobufList();
    public String o = "";
    public String p = "";

    static {
        hvh hvhVar = new hvh();
        a = hvhVar;
        mnz.registerDefaultInstance(hvh.class, hvhVar);
    }

    private hvh() {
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
                                mpr mprVar = r;
                                if (mprVar == null) {
                                    synchronized (hvh.class) {
                                        mprVar = r;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            r = mprVar;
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
                return new hvh();
            }
            return newMessageInfo(a, "\u0001\u000f\u0000\u0001\u0002\u0015\u000f\u0000\u0001\u0000\u0002ဈ\u0001\u0004ဂ\u0002\u0005ဈ\u0004\u0007ဈ\u0000\u000bဉ\u0005\fဉ\b\r\u001b\u000eဈ\u0006\u000f᠌\u0003\u0010ဂ\u0007\u0011᠌\t\u0012᠌\n\u0013ဈ\u000b\u0014ဈ\f\u0015ဉ\r", new Object[]{"b", "d", "e", "g", "c", "h", "k", "l", hvk.class, "i", "f", hvg.c, "j", "m", hvg.a, "n", hvg.b, "o", "p", "q"});
        }
        return (byte) 1;
    }
}
