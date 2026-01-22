package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: hur  reason: default package */
/* loaded from: classes.dex */
public final class hur extends mnz implements mpl {
    public static final hur a;
    private static volatile mpr b;
    private byte c = 2;

    static {
        hur hurVar = new hur();
        a = hurVar;
        mnz.registerDefaultInstance(hur.class, hurVar);
    }

    private hur() {
        emptyProtobufList();
    }

    @Override // defpackage.mnz
    protected final Object dynamicMethod(mny mnyVar, Object obj, Object obj2) {
        byte b2;
        switch (mnyVar.ordinal()) {
            case 0:
                return Byte.valueOf(this.c);
            case 1:
                if (obj == null) {
                    b2 = 0;
                } else {
                    b2 = 1;
                }
                this.c = b2;
                return null;
            case 2:
                return newMessageInfo(a, "\u0001\u0000", null);
            case 3:
                return new hur();
            case 4:
                return new mns(a);
            case Barcode.PRODUCT /* 5 */:
                return a;
            case Barcode.SMS /* 6 */:
                mpr mprVar = b;
                if (mprVar == null) {
                    synchronized (hur.class) {
                        mprVar = b;
                        if (mprVar == null) {
                            mprVar = new mnt(a);
                            b = mprVar;
                        }
                    }
                }
                return mprVar;
            default:
                throw null;
        }
    }
}
