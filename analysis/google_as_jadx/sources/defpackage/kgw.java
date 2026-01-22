package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: kgw  reason: default package */
/* loaded from: classes.dex */
public final class kgw extends mnv implements mpl {
    public static final kgw a;
    private static volatile mpr f;
    public int b;
    public kha c;
    public kgx d;
    public kgi e;
    private byte g = 2;

    static {
        kgw kgwVar = new kgw();
        a = kgwVar;
        mnz.registerDefaultInstance(kgw.class, kgwVar);
    }

    private kgw() {
        emptyProtobufList();
        emptyProtobufList();
        emptyProtobufList();
        emptyProtobufList();
        emptyProtobufList();
        emptyProtobufList();
        emptyProtobufList();
        emptyProtobufList();
        mnz.emptyProtobufList();
        emptyProtobufList();
        emptyProtobufList();
        mnz.emptyProtobufList();
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.g);
            case 1:
                if (obj == null) {
                    b = 0;
                } else {
                    b = 1;
                }
                this.g = b;
                return null;
            case 2:
                return newMessageInfo(a, "\u0004\u0003\u0000\u0001\b&\u0003\u0000\u0000\u0001\bဉ\u000f\u000fဉ\u001f&ᐉ\b", new Object[]{"b", "d", "e", "c"});
            case 3:
                return new kgw();
            case 4:
                return new mnu(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = f;
                if (mprVar == null) {
                    synchronized (kgw.class) {
                        mprVar = f;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            f = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
