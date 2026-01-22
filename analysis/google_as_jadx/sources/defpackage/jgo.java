package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: jgo  reason: default package */
/* loaded from: classes.dex */
final class jgo extends ogp implements oft {
    private final /* synthetic */ int v;
    public static final jgo u = new jgo(20);
    public static final jgo t = new jgo(19);
    public static final jgo s = new jgo(18);
    public static final jgo r = new jgo(17);
    public static final jgo q = new jgo(16);
    public static final jgo p = new jgo(15);
    public static final jgo o = new jgo(14);
    public static final jgo n = new jgo(13);
    public static final jgo m = new jgo(12);
    public static final jgo l = new jgo(11);
    public static final jgo k = new jgo(10);
    public static final jgo j = new jgo(9);
    public static final jgo i = new jgo(8);
    public static final jgo h = new jgo(7);
    public static final jgo g = new jgo(6);
    public static final jgo f = new jgo(5);
    public static final jgo e = new jgo(4);
    public static final jgo d = new jgo(3);
    public static final jgo c = new jgo(2);
    public static final jgo b = new jgo(1);
    public static final jgo a = new jgo(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jgo(int i2) {
        super(1);
        this.v = i2;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        switch (this.v) {
            case 0:
                return hnd.R(obj);
            case 1:
                return hnd.R(obj);
            case 2:
                mby mbyVar = (mby) obj;
                ogo.e(mbyVar, "$this$target");
                mbyVar.e(jbc.b);
                mbyVar.c(jah.a);
                mbyVar.d("eventId", jgn.u);
                mbyVar.d("packageName", b);
                mbyVar.d("timestamp", a);
                return ocn.a;
            case 3:
                return hnd.R(obj);
            case 4:
                return hnd.R(obj);
            case Barcode.PRODUCT /* 5 */:
                return hnd.R(obj);
            case Barcode.SMS /* 6 */:
                return hnd.R(obj);
            case Barcode.TEXT /* 7 */:
                return hnd.R(obj);
            case 8:
                mby mbyVar2 = (mby) obj;
                ogo.e(mbyVar2, "$this$target");
                mbyVar2.e(jbc.b);
                mbyVar2.c(jah.a);
                mbyVar2.d("eventId", d);
                mbyVar2.d("packageName", e);
                mbyVar2.d("timestamp", f);
                mbyVar2.d("processingTimeMillis", g);
                mbyVar2.d("className", h);
                return ocn.a;
            case Barcode.WIFI /* 9 */:
                return hnd.R(obj);
            case Barcode.GEO /* 10 */:
                return hnd.R(obj);
            case Barcode.CALENDAR_EVENT /* 11 */:
                return hnd.R(obj);
            case Barcode.DRIVER_LICENSE /* 12 */:
                return hnd.R(obj);
            case Barcode.BOARDING_PASS /* 13 */:
                return hnd.R(obj);
            case 14:
                return hnd.R(obj);
            case 15:
                return hnd.R(obj);
            case 16:
                mby mbyVar3 = (mby) obj;
                ogo.e(mbyVar3, "$this$target");
                mbyVar3.e(jbc.b);
                mbyVar3.c(jah.a);
                mbyVar3.d("id", j);
                mbyVar3.d("packageName", k);
                mbyVar3.d("dataSource", l);
                mbyVar3.d("userActivity", m);
                mbyVar3.d("conversationThread", n);
                mbyVar3.d("messageCount", o);
                mbyVar3.d("timestamp", p);
                return ocn.a;
            case 17:
                return hnd.R(obj);
            case 18:
                return hnd.R(obj);
            case 19:
                return hnd.R(obj);
            default:
                return hnd.R(obj);
        }
    }
}
