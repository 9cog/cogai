package defpackage;
/* compiled from: PG */
/* renamed from: fnw  reason: default package */
/* loaded from: classes.dex */
public final class fnw extends mnz implements mpl {
    public static final fnw a;
    private static volatile mpr r;
    public int b;
    public int c;
    public foz d;
    public fou f;
    public int g;
    public int h;
    public foj i;
    public fnz p;
    public int q;
    public moo e = emptyProtobufList();
    public String j = "";
    public String k = "";
    public String l = "";
    public String m = "";
    public String n = "";
    public moo o = emptyProtobufList();

    static {
        fnw fnwVar = new fnw();
        a = fnwVar;
        mnz.registerDefaultInstance(fnw.class, fnwVar);
    }

    private fnw() {
    }

    public final void a() {
        moo mooVar = this.e;
        if (!mooVar.c()) {
            this.e = mnz.mutableCopy(mooVar);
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
                                mpr mprVar = r;
                                if (mprVar == null) {
                                    synchronized (fnw.class) {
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
                return new fnw();
            }
            return newMessageInfo(a, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0002\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003\u001b\u0004ဉ\u0002\u0005᠌\u0003\u0006င\u0004\u0007ဉ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fဈ\n\r\u001b\u000eဉ\u000b\u000f᠌\f", new Object[]{"b", "c", fnx.i, "d", "e", fou.class, "f", "g", fnx.b, "h", "i", "j", "k", "l", "m", "n", "o", fnz.class, "p", "q", fpb.e});
        }
        return (byte) 1;
    }
}
