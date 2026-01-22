package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: jge  reason: default package */
/* loaded from: classes.dex */
final class jge extends ogp implements oft {
    private final /* synthetic */ int v;
    public static final jge u = new jge(20);
    public static final jge t = new jge(19);
    public static final jge s = new jge(18);
    public static final jge r = new jge(17);
    public static final jge q = new jge(16);
    public static final jge p = new jge(15);
    public static final jge o = new jge(14);
    public static final jge n = new jge(13);
    public static final jge m = new jge(12);
    public static final jge l = new jge(11);
    public static final jge k = new jge(10);
    public static final jge j = new jge(9);
    public static final jge i = new jge(8);
    public static final jge h = new jge(7);
    public static final jge g = new jge(6);
    public static final jge f = new jge(5);
    public static final jge e = new jge(4);
    public static final jge d = new jge(3);
    public static final jge c = new jge(2);
    public static final jge b = new jge(1);
    public static final jge a = new jge(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jge(int i2) {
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
                mbyVar.e(jbc.a);
                mbyVar.d("packageName", b);
                mbyVar.d("startTimestampMs", a);
                return ocn.a;
            case 3:
                return hnd.R(obj);
            case 4:
                return hnd.R(obj);
            case Barcode.PRODUCT /* 5 */:
                return hnd.R(obj);
            case Barcode.SMS /* 6 */:
                jbk jbkVar = (jbk) obj;
                ogo.e(jbkVar, "$this$invoke");
                jbkVar.b("packageName", d);
                jbkVar.b("activityName", e);
                jbkVar.b("resourceId", f);
                return ocn.a;
            case Barcode.TEXT /* 7 */:
                return hnd.R(obj);
            case 8:
                return hnd.R(obj);
            case Barcode.WIFI /* 9 */:
                return hnd.R(obj);
            case Barcode.GEO /* 10 */:
                return hnd.R(obj);
            case Barcode.CALENDAR_EVENT /* 11 */:
                mby mbyVar2 = (mby) obj;
                ogo.e(mbyVar2, "$this$target");
                mbyVar2.e(jbc.a);
                mbyVar2.d("source", g);
                mbyVar2.d("timestampMs", h);
                mbyVar2.d("entityName", i);
                mbyVar2.d("entityType", j);
                mbyVar2.d("entityWebrefMid", k);
                return ocn.a;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return hnd.R(obj);
            case Barcode.BOARDING_PASS /* 13 */:
                return hnd.R(obj);
            case 14:
                return hnd.R(obj);
            case 15:
                jbk jbkVar2 = (jbk) obj;
                ogo.e(jbkVar2, "$this$invoke");
                jbkVar2.b("packageName", m);
                jbkVar2.b("activityName", n);
                jbkVar2.b("resourceId", o);
                return ocn.a;
            case 16:
                return hnd.R(obj);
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
