package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: hum  reason: default package */
/* loaded from: classes.dex */
public final class hum extends mnz implements mpl {
    public static final hum a;
    private static volatile mpr k;
    public int b;
    public int e;
    public long f;
    public huq g;
    public long i;
    public String j;
    private byte l = 2;
    public String c = "";
    public String d = "";
    public moo h = emptyProtobufList();

    static {
        hum humVar = new hum();
        a = humVar;
        mnz.registerDefaultInstance(hum.class, humVar);
    }

    private hum() {
        emptyProtobufList();
        this.j = "";
        mnz.emptyProtobufList();
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.l);
            case 1:
                if (obj == null) {
                    b = 0;
                } else {
                    b = 1;
                }
                this.l = b;
                return null;
            case 2:
                return newMessageInfo(a, "\u0001\b\u0000\u0001\u0001\u001a\b\u0000\u0001\u0001\u0001ဈ\u0000\u0002Л\u0003ဂ\t\u0006ဈ\u0001\nင\u0002\rဉ\u000b\u0017ဂ\u000f\u001aဈ\u0010", new Object[]{"b", "c", "h", hul.class, "f", "d", "e", "g", "i", "j"});
            case 3:
                return new hum();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = k;
                if (mprVar == null) {
                    synchronized (hum.class) {
                        mprVar = k;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            k = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
