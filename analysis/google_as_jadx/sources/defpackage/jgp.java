package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import j$.time.Duration;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: jgp  reason: default package */
/* loaded from: classes.dex */
final class jgp extends ogp implements oft {
    private final /* synthetic */ int n;
    public static final jgp m = new jgp(12);
    public static final jgp l = new jgp(11);
    public static final jgp k = new jgp(10);
    public static final jgp j = new jgp(9);
    public static final jgp i = new jgp(8);
    public static final jgp h = new jgp(7);
    public static final jgp g = new jgp(6);
    public static final jgp f = new jgp(5);
    public static final jgp e = new jgp(4);
    public static final jgp d = new jgp(3);
    public static final jgp c = new jgp(2);
    public static final jgp b = new jgp(1);
    public static final jgp a = new jgp(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jgp(int i2) {
        super(1);
        this.n = i2;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        switch (this.n) {
            case 0:
                return hnd.R(obj);
            case 1:
                return hnd.R(obj);
            case 2:
                mby mbyVar = (mby) obj;
                ogo.e(mbyVar, "$this$target");
                mbyVar.e(jbc.b);
                mbyVar.c(jah.a);
                mbyVar.d("eventId", jgo.r);
                mbyVar.d("packageName", jgo.s);
                mbyVar.d("dataSource", jgo.t);
                mbyVar.d("userActivity", jgo.u);
                mbyVar.d("conversationThread", b);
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
                return hnd.R(obj);
            case Barcode.WIFI /* 9 */:
                return hnd.R(obj);
            case Barcode.GEO /* 10 */:
                return hnd.R(obj);
            case Barcode.CALENDAR_EVENT /* 11 */:
                mby mbyVar2 = (mby) obj;
                ogo.e(mbyVar2, "$this$target");
                mbyVar2.e(jbc.b);
                mbyVar2.c(jah.a);
                mbyVar2.d("eventId", d);
                mbyVar2.d("packageName", e);
                mbyVar2.d("dataSource", f);
                mbyVar2.d("userActivity", g);
                mbyVar2.d("conversationThread", h);
                mbyVar2.d("messageType", i);
                mbyVar2.d("isNew", j);
                mbyVar2.d("timestamp", k);
                return ocn.a;
            default:
                nzn nznVar = (nzn) obj;
                ogo.e(nznVar, "$this$flavoredPolicies");
                nznVar.s("Track conversation participants across multiple conversation fragments for label association.\n\nTrack person identity across multiple conversation apps for labeling.\n\nRead/write HarmfulConversationLabel data to enable warning of users about potential malicious\nconversation messages.\n\nALLOWED EGRESSES: Stays within PCC on-device.\nALLOWED USAGES: Pecan pipeline.");
                nznVar.r((jga[]) Arrays.copyOf(jgb.a, 5));
                izd izdVar = fxc.a;
                Duration ofDays = Duration.ofDays(2L);
                ogo.d(ofDays, "ofDays(...)");
                nznVar.t(izdVar, ofDays, jgm.l);
                izd izdVar2 = fxm.a;
                Duration ofDays2 = Duration.ofDays(2L);
                ogo.d(ofDays2, "ofDays(...)");
                nznVar.t(izdVar2, ofDays2, jgn.a);
                izd izdVar3 = fxq.a;
                Duration ofDays3 = Duration.ofDays(2L);
                ogo.d(ofDays3, "ofDays(...)");
                nznVar.t(izdVar3, ofDays3, jgn.l);
                izd izdVar4 = fxt.a;
                Duration ofDays4 = Duration.ofDays(2L);
                ogo.d(ofDays4, "ofDays(...)");
                nznVar.t(izdVar4, ofDays4, jgn.t);
                izd izdVar5 = dpr.a;
                Duration ofDays5 = Duration.ofDays(7L);
                ogo.d(ofDays5, "ofDays(...)");
                nznVar.t(izdVar5, ofDays5, jgo.c);
                izd izdVar6 = dpg.a;
                Duration ofDays6 = Duration.ofDays(7L);
                ogo.d(ofDays6, "ofDays(...)");
                nznVar.t(izdVar6, ofDays6, jgo.i);
                izd izdVar7 = dou.a;
                Duration ofDays7 = Duration.ofDays(7L);
                ogo.d(ofDays7, "ofDays(...)");
                nznVar.t(izdVar7, ofDays7, jgo.q);
                izd izdVar8 = dpc.a;
                Duration ofDays8 = Duration.ofDays(7L);
                ogo.d(ofDays8, "ofDays(...)");
                nznVar.t(izdVar8, ofDays8, c);
                izd izdVar9 = dpk.a;
                Duration ofDays9 = Duration.ofDays(7L);
                ogo.d(ofDays9, "ofDays(...)");
                nznVar.t(izdVar9, ofDays9, l);
                return ocn.a;
        }
    }
}
