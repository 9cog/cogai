package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: hug  reason: default package */
/* loaded from: classes.dex */
public final class hug extends mnz implements mpl {
    public static final hug a;
    private static volatile mpr o;
    public int b;
    public int f;
    public int g;
    public long i;
    public mmm l;
    public mmm m;
    private byte p = 2;
    public String c = "";
    public String d = "";
    public String e = "";
    public moo h = emptyProtobufList();
    public String j = "";
    public moo k = mnz.emptyProtobufList();
    public String n = "";

    static {
        hug hugVar = new hug();
        a = hugVar;
        mnz.registerDefaultInstance(hug.class, hugVar);
    }

    private hug() {
    }

    public final void a() {
        moo mooVar = this.h;
        if (!mooVar.c()) {
            this.h = mnz.mutableCopy(mooVar);
        }
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.p);
            case 1:
                if (obj == null) {
                    b = 0;
                } else {
                    b = 1;
                }
                this.p = b;
                return null;
            case 2:
                return newMessageInfo(a, "\u0001\f\u0000\u0001\u0001\u000f\f\u0000\u0002\u0001\u0001ဈ\u0000\u0002Л\u0003ဈ\u0001\u0004င\u0003\u0005᠌\u0004\u0006ဈ\u0002\bဂ\u0005\n\u001a\u000bဉ\u0007\fဈ\u0006\rဉ\b\u000fဈ\n", new Object[]{"b", "c", "h", hue.class, "d", "f", "g", huf.a, "e", "i", "k", "l", "j", "m", "n"});
            case 3:
                return new hug();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = o;
                if (mprVar == null) {
                    synchronized (hug.class) {
                        mprVar = o;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            o = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
