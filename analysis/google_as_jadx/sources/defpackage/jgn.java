package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: jgn  reason: default package */
/* loaded from: classes.dex */
final class jgn extends ogp implements oft {
    private final /* synthetic */ int v;
    public static final jgn u = new jgn(20);
    public static final jgn t = new jgn(19);
    public static final jgn s = new jgn(18);
    public static final jgn r = new jgn(17);
    public static final jgn q = new jgn(16);
    public static final jgn p = new jgn(15);
    public static final jgn o = new jgn(14);
    public static final jgn n = new jgn(13);
    public static final jgn m = new jgn(12);
    public static final jgn l = new jgn(11);
    public static final jgn k = new jgn(10);
    public static final jgn j = new jgn(9);
    public static final jgn i = new jgn(8);
    public static final jgn h = new jgn(7);
    public static final jgn g = new jgn(6);
    public static final jgn f = new jgn(5);
    public static final jgn e = new jgn(4);
    public static final jgn d = new jgn(3);
    public static final jgn c = new jgn(2);
    public static final jgn b = new jgn(1);
    public static final jgn a = new jgn(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jgn(int i2) {
        super(1);
        this.v = i2;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        switch (this.v) {
            case 0:
                mby mbyVar = (mby) obj;
                ogo.e(mbyVar, "$this$target");
                mbyVar.e(jbc.a);
                mbyVar.c(jah.a);
                mbyVar.d("id", jgm.n);
                mbyVar.d("name", jgm.o);
                mbyVar.d("packageName", jgm.q);
                mbyVar.d("isDeviceUser", jgm.r);
                mbyVar.d("lastInteractionTimestamp", jgm.s);
                mbyVar.d("conversationThreadIds", jgm.u);
                mbyVar.d("creationSource", b);
                return ocn.a;
            case 1:
                return hnd.R(obj);
            case 2:
                return hnd.R(obj);
            case 3:
                jbk jbkVar = (jbk) obj;
                ogo.e(jbkVar, "$this$invoke");
                jbkVar.b("id", c);
                return ocn.a;
            case 4:
                return hnd.R(obj);
            case Barcode.PRODUCT /* 5 */:
                return hnd.R(obj);
            case Barcode.SMS /* 6 */:
                return hnd.R(obj);
            case Barcode.TEXT /* 7 */:
                return hnd.R(obj);
            case 8:
                return hnd.R(obj);
            case Barcode.WIFI /* 9 */:
                jbk jbkVar2 = (jbk) obj;
                ogo.e(jbkVar2, "$this$invoke");
                jbkVar2.b("id", i);
                return ocn.a;
            case Barcode.GEO /* 10 */:
                return hnd.R(obj);
            case Barcode.CALENDAR_EVENT /* 11 */:
                mby mbyVar2 = (mby) obj;
                ogo.e(mbyVar2, "$this$target");
                mbyVar2.e(jbc.a);
                mbyVar2.d("id", d);
                mbyVar2.d("firstName", e);
                mbyVar2.d("middleName", f);
                mbyVar2.d("lastName", g);
                mbyVar2.d("lastInteractionTimestamp", h);
                mbyVar2.d("participantIds", j);
                mbyVar2.d("isDeviceUser", k);
                return ocn.a;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return hnd.R(obj);
            case Barcode.BOARDING_PASS /* 13 */:
                jbk jbkVar3 = (jbk) obj;
                ogo.e(jbkVar3, "$this$invoke");
                jbkVar3.b("id", m);
                return ocn.a;
            case 14:
                return hnd.R(obj);
            case 15:
                jbk jbkVar4 = (jbk) obj;
                ogo.e(jbkVar4, "$this$invoke");
                jbkVar4.b("id", o);
                return ocn.a;
            case 16:
                return hnd.R(obj);
            case 17:
                jbk jbkVar5 = (jbk) obj;
                ogo.e(jbkVar5, "$this$invoke");
                jbkVar5.b("id", q);
                return ocn.a;
            case 18:
                return hnd.R(obj);
            case 19:
                mby mbyVar3 = (mby) obj;
                ogo.e(mbyVar3, "$this$target");
                mbyVar3.e(jbc.a);
                mbyVar3.d("id", n);
                mbyVar3.d("personOneId", p);
                mbyVar3.d("personTwoId", r);
                mbyVar3.d("lastInteractionTimestamp", s);
                return ocn.a;
            default:
                return hnd.R(obj);
        }
    }
}
