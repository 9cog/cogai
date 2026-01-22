package defpackage;

import com.google.android.libraries.barhopper.Barcode;
import j$.time.Duration;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: jgi  reason: default package */
/* loaded from: classes.dex */
final class jgi extends ogp implements oft {
    private final /* synthetic */ int j;
    public static final jgi i = new jgi(8);
    public static final jgi h = new jgi(7);
    public static final jgi g = new jgi(6);
    public static final jgi f = new jgi(5);
    public static final jgi e = new jgi(4);
    public static final jgi d = new jgi(3);
    public static final jgi c = new jgi(2);
    public static final jgi b = new jgi(1);
    public static final jgi a = new jgi(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jgi(int i2) {
        super(1);
        this.j = i2;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        switch (this.j) {
            case 0:
                return hnd.R(obj);
            case 1:
                jbk jbkVar = (jbk) obj;
                ogo.e(jbkVar, "$this$invoke");
                jbkVar.b("id", jgh.u);
                return ocn.a;
            case 2:
                return hnd.R(obj);
            case 3:
                return hnd.R(obj);
            case 4:
                jbk jbkVar2 = (jbk) obj;
                ogo.e(jbkVar2, "$this$invoke");
                jbkVar2.b("id", c);
                jbkVar2.b("isStatic", d);
                return ocn.a;
            case Barcode.PRODUCT /* 5 */:
                return hnd.R(obj);
            case Barcode.SMS /* 6 */:
                return hnd.R(obj);
            case Barcode.TEXT /* 7 */:
                mby mbyVar = (mby) obj;
                ogo.e(mbyVar, "$this$target");
                mbyVar.e(jbc.a);
                mbyVar.c(jah.a);
                mbyVar.d("id", jgh.c);
                mbyVar.d("packageName", jgh.e);
                mbyVar.d("messages", jgh.s);
                mbyVar.d("isScroll", jgh.t);
                mbyVar.d("conversationThreadId", b);
                mbyVar.d("dataSource", a);
                mbyVar.d("conversationScopedIds", e);
                mbyVar.d("userActivity", f);
                mbyVar.d("captureTimestamp", g);
                mbyVar.d("hasNewMessage", jgh.a);
                return ocn.a;
            default:
                nzn nznVar = (nzn) obj;
                ogo.e(nznVar, "$this$flavoredPolicies");
                nznVar.s("Track conversationFragment\n\nALLOWED EGRESSES: Stays within PCC on-device.\nALLOWED USAGES: Pecan conversation fragment publishers and subscribers.");
                nznVar.r((jga[]) Arrays.copyOf(jgb.a, 5));
                izd izdVar = fwy.a;
                Duration ofMinutes = Duration.ofMinutes(1L);
                ogo.d(ofMinutes, "ofMinutes(...)");
                nznVar.t(izdVar, ofMinutes, h);
                return ocn.a;
        }
    }
}
