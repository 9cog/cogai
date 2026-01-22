package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: jgm  reason: default package */
/* loaded from: classes.dex */
final class jgm extends ogp implements oft {
    private final /* synthetic */ int v;
    public static final jgm u = new jgm(20);
    public static final jgm t = new jgm(19);
    public static final jgm s = new jgm(18);
    public static final jgm r = new jgm(17);
    public static final jgm q = new jgm(16);
    public static final jgm p = new jgm(15);
    public static final jgm o = new jgm(14);
    public static final jgm n = new jgm(13);
    public static final jgm m = new jgm(12);
    public static final jgm l = new jgm(11);
    public static final jgm k = new jgm(10);
    public static final jgm j = new jgm(9);
    public static final jgm i = new jgm(8);
    public static final jgm h = new jgm(7);
    public static final jgm g = new jgm(6);
    public static final jgm f = new jgm(5);
    public static final jgm e = new jgm(4);
    public static final jgm d = new jgm(3);
    public static final jgm c = new jgm(2);
    public static final jgm b = new jgm(1);
    public static final jgm a = new jgm(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jgm(int i2) {
        super(1);
        this.v = i2;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        switch (this.v) {
            case 0:
                jbk jbkVar = (jbk) obj;
                ogo.e(jbkVar, "$this$invoke");
                jbkVar.b("id", b);
                return ocn.a;
            case 1:
                return hnd.R(obj);
            case 2:
                return hnd.R(obj);
            case 3:
                jbk jbkVar2 = (jbk) obj;
                ogo.e(jbkVar2, "$this$invoke");
                jbkVar2.b("name", c);
                return ocn.a;
            case 4:
                return hnd.R(obj);
            case Barcode.PRODUCT /* 5 */:
                return hnd.R(obj);
            case Barcode.SMS /* 6 */:
                return hnd.R(obj);
            case Barcode.TEXT /* 7 */:
                jbk jbkVar3 = (jbk) obj;
                ogo.e(jbkVar3, "$this$invoke");
                jbkVar3.b("id", f);
                jbkVar3.b("isStatic", g);
                return ocn.a;
            case 8:
                return hnd.R(obj);
            case Barcode.WIFI /* 9 */:
                jbk jbkVar4 = (jbk) obj;
                ogo.e(jbkVar4, "$this$invoke");
                jbkVar4.b("id", i);
                return ocn.a;
            case Barcode.GEO /* 10 */:
                return hnd.R(obj);
            case Barcode.CALENDAR_EVENT /* 11 */:
                mby mbyVar = (mby) obj;
                ogo.e(mbyVar, "$this$target");
                mbyVar.e(jbc.a);
                mbyVar.c(jah.a);
                mbyVar.d("id", a);
                mbyVar.d("packageName", d);
                mbyVar.d("title", e);
                mbyVar.d("conversationScopedIds", h);
                mbyVar.d("participantIds", j);
                mbyVar.d("lastUpdateTimestamp", k);
                return ocn.a;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return hnd.R(obj);
            case Barcode.BOARDING_PASS /* 13 */:
                jbk jbkVar5 = (jbk) obj;
                ogo.e(jbkVar5, "$this$invoke");
                jbkVar5.b("id", m);
                return ocn.a;
            case 14:
                return hnd.R(obj);
            case 15:
                return hnd.R(obj);
            case 16:
                jbk jbkVar6 = (jbk) obj;
                ogo.e(jbkVar6, "$this$invoke");
                jbkVar6.b("name", p);
                return ocn.a;
            case 17:
                return hnd.R(obj);
            case 18:
                return hnd.R(obj);
            case 19:
                return hnd.R(obj);
            default:
                jbk jbkVar7 = (jbk) obj;
                ogo.e(jbkVar7, "$this$invoke");
                jbkVar7.b("id", t);
                return ocn.a;
        }
    }
}
