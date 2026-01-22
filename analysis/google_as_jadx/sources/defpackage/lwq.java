package defpackage;
/* compiled from: PG */
/* renamed from: lwq  reason: default package */
/* loaded from: classes.dex */
public final class lwq extends mnz implements mpl {
    public static final lwq a;
    private static volatile mpr y;
    public int b;
    public int c;
    public int d;
    public lwo e;
    public long f;
    public lxh g;
    public lww h;
    public lwp i;
    public lxe j;
    public lwv k;
    public lxa l;
    public lwn m;
    public lwy n;
    public lwu o;
    public lxc p;
    public lwr q;
    public lwt r;
    public lwx s;
    public lxg t;
    public lxd u;
    public lxb v;
    public lxf w;
    public lws x;

    static {
        lwq lwqVar = new lwq();
        a = lwqVar;
        mnz.registerDefaultInstance(lwq.class, lwqVar);
    }

    private lwq() {
        emptyProtobufList();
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
                                mpr mprVar = y;
                                if (mprVar == null) {
                                    synchronized (lwq.class) {
                                        mprVar = y;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            y = mprVar;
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
                return new lwq();
            }
            return newMessageInfo(a, "\u0001\u0014\u0000\u0003\nQ\u0014\u0000\u0000\u0000\nဉ\b\u0015ဂ\u0013 ဉ\u001f(ဉ'.ဉ-0ဉ/1ဉ03ဉ36ဉ6?ဉ?@ဉ@BဉBCဉCGဉHHဉ\u0014KဉIMဉKNဉLPဉNQဉO", new Object[]{"b", "c", "d", "e", "f", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "g", "t", "u", "v", "w", "x"});
        }
        return (byte) 1;
    }
}
