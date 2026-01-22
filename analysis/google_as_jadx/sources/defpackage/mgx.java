package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: mgx  reason: default package */
/* loaded from: classes.dex */
public final class mgx extends mnz implements mpl {
    public static final mgx a;
    private static volatile mpr c;
    private byte d = 2;
    public moo b = emptyProtobufList();

    static {
        mgx mgxVar = new mgx();
        a = mgxVar;
        mnz.registerDefaultInstance(mgx.class, mgxVar);
    }

    private mgx() {
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.d);
            case 1:
                if (obj == null) {
                    b = 0;
                } else {
                    b = 1;
                }
                this.d = b;
                return null;
            case 2:
                return newMessageInfo(a, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001Л", new Object[]{"b", mlu.class});
            case 3:
                return new mgx();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = c;
                if (mprVar == null) {
                    synchronized (mgx.class) {
                        mprVar = c;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            c = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
