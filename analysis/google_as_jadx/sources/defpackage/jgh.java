package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: jgh  reason: default package */
/* loaded from: classes.dex */
final class jgh extends ogp implements oft {
    private final /* synthetic */ int v;
    public static final jgh u = new jgh(20);
    public static final jgh t = new jgh(19);
    public static final jgh s = new jgh(18);
    public static final jgh r = new jgh(17);
    public static final jgh q = new jgh(16);
    public static final jgh p = new jgh(15);
    public static final jgh o = new jgh(14);
    public static final jgh n = new jgh(13);
    public static final jgh m = new jgh(12);
    public static final jgh l = new jgh(11);
    public static final jgh k = new jgh(10);
    public static final jgh j = new jgh(9);
    public static final jgh i = new jgh(8);
    public static final jgh h = new jgh(7);
    public static final jgh g = new jgh(6);
    public static final jgh f = new jgh(5);
    public static final jgh e = new jgh(4);
    public static final jgh d = new jgh(3);
    public static final jgh c = new jgh(2);
    public static final jgh b = new jgh(1);
    public static final jgh a = new jgh(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jgh(int i2) {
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
                jbk jbkVar = (jbk) obj;
                ogo.e(jbkVar, "$this$invoke");
                jbkVar.b("id", b);
                return ocn.a;
            case 3:
                return hnd.R(obj);
            case 4:
                jbk jbkVar2 = (jbk) obj;
                ogo.e(jbkVar2, "$this$invoke");
                jbkVar2.b("name", d);
                return ocn.a;
            case Barcode.PRODUCT /* 5 */:
                return hnd.R(obj);
            case Barcode.SMS /* 6 */:
                ogo.e((jbk) obj, "$this$invoke");
                return ocn.a;
            case Barcode.TEXT /* 7 */:
                return hnd.R(obj);
            case 8:
                return hnd.R(obj);
            case Barcode.WIFI /* 9 */:
                jbk jbkVar3 = (jbk) obj;
                ogo.e(jbkVar3, "$this$invoke");
                jbkVar3.b("id", f);
                return ocn.a;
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
                return hnd.R(obj);
            case 17:
                return hnd.R(obj);
            case 18:
                jbk jbkVar4 = (jbk) obj;
                ogo.e(jbkVar4, "$this$invoke");
                jbkVar4.b("id", j);
                jbkVar4.b("title", k);
                jbkVar4.b("contactName", l);
                jbkVar4.b("text", m);
                jbkVar4.b("isSent", n);
                jbkVar4.b("isNewMessage", o);
                jbkVar4.b("timestamp", p);
                jbkVar4.b("renderingTimestamp", q);
                jbkVar4.b("signatureOverride", r);
                jbkVar4.b("autofillId", g);
                jbkVar4.b("signature", h);
                jbkVar4.b("messageActivity", i);
                return ocn.a;
            case 19:
                return hnd.R(obj);
            default:
                return hnd.R(obj);
        }
    }
}
