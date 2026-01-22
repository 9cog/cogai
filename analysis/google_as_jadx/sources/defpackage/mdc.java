package defpackage;
/* compiled from: PG */
/* renamed from: mdc  reason: default package */
/* loaded from: classes.dex */
public final class mdc extends mnz implements mpl {
    public static final mdc b;
    private static volatile mpr m;
    public int c;
    public String e;
    public int f;
    public int g;
    public String h;
    public mof i;
    public moo j;
    public static final mog a = new mdd(1);
    public static final moj l = new moj(mxo.ah, mxo.NORMAL);
    public mpf k = mpf.a;
    public String d = "";

    static {
        mdc mdcVar = new mdc();
        b = mdcVar;
        mnz.registerDefaultInstance(mdc.class, mdcVar);
    }

    private mdc() {
        mnz.emptyProtobufList();
        this.e = "";
        emptyIntList();
        emptyProtobufList();
        this.h = "";
        this.i = emptyIntList();
        emptyIntList();
        this.j = emptyProtobufList();
        mnz.emptyProtobufList();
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
                                mpr mprVar = m;
                                if (mprVar == null) {
                                    synchronized (mdc.class) {
                                        mprVar = m;
                                        if (mprVar == null) {
                                            mprVar = new mnt(b);
                                            m = mprVar;
                                        }
                                    }
                                }
                                return mprVar;
                            }
                            throw null;
                        }
                        return b;
                    }
                    return new mns(b);
                }
                return new mdc();
            }
            return newMessageInfo(b, "\u0004\b\u0000\u0001\u0001\u0015\b\u0001\u0002\u0000\u0001ဈ\u0000\u0003ဈ\u0001\u0004င\u0002\u0005င\u0005\u000fࠞ\u0011ဈ\u000b\u0014\u001b\u0015࠲", new Object[]{"c", "d", "e", "f", "g", "i", mxt.a, "h", "j", mde.class, "k", mdb.a, mxn.a});
        }
        return (byte) 1;
    }
}
