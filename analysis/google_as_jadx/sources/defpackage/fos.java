package defpackage;
/* compiled from: PG */
/* renamed from: fos  reason: default package */
/* loaded from: classes.dex */
public final class fos extends mnz implements mpl {
    public static final fos a;
    private static volatile mpr ab;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public int I;
    public int J;
    public int K;
    public int L;
    public float M;
    public int N;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int V;
    public int b;
    public int c;
    public int d;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int n;
    public int o;
    public int p;
    public int r;
    public int s;
    public int t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;
    public moo e = emptyProtobufList();
    public String k = "";
    public String l = "";
    public String m = "";
    public String q = "";
    public String H = "";
    public mof O = emptyIntList();
    public mof P = emptyIntList();
    public String U = "";
    public moo W = mnz.emptyProtobufList();
    public String X = "";
    public moo Y = mnz.emptyProtobufList();
    public String Z = "";
    public String aa = "";

    static {
        fos fosVar = new fos();
        a = fosVar;
        mnz.registerDefaultInstance(fos.class, fosVar);
    }

    private fos() {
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
                                mpr mprVar = ab;
                                if (mprVar == null) {
                                    synchronized (fos.class) {
                                        mprVar = ab;
                                        if (mprVar == null) {
                                            mprVar = new mnt(a);
                                            ab = mprVar;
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
                return new fos();
            }
            return newMessageInfo(a, "\u00042\u0000\u0002\u000122\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003င\u0001\u0004င\u0002\u0005င\u0003\u0006င\u0004\u0007င\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bင\t\fင\n\rင\u000b\u000eဈ\f\u000fင\r\u0010င\u000e\u0011င\u000f\u0012ဇ\u0010\u0013ဇ\u0011\u0014ဇ\u0012\u0015ဇ\u0013\u0016ဇ\u0014\u0017ဇ\u0015\u0018ဇ\u0016\u0019ဇ\u0017\u001aဇ\u0018\u001bဇ\u0019\u001cဇ\u001a\u001dဇ\u001b\u001eဇ\u001c\u001fဈ\u001d င\u001e!င\u001f\"င #င!$ခ\"%င#&\u0016'\u0016(င$)င%*င&+င',ဈ(-င).\u001a/ဈ*0\u001a1ဈ+2ဈ,", new Object[]{"b", "c", "d", "e", fos.class, "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "aa"});
        }
        return (byte) 1;
    }
}
