package defpackage;

import j$.time.Duration;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: jgk  reason: default package */
/* loaded from: classes.dex */
final class jgk extends ogp implements oft {
    private final /* synthetic */ int h;
    public static final jgk g = new jgk(6);
    public static final jgk f = new jgk(5);
    public static final jgk e = new jgk(4);
    public static final jgk d = new jgk(3);
    public static final jgk c = new jgk(2);
    public static final jgk b = new jgk(1);
    public static final jgk a = new jgk(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jgk(int i) {
        super(1);
        this.h = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i = this.h;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                nzn nznVar = (nzn) obj;
                                ogo.e(nznVar, "$this$flavoredPolicies");
                                nznVar.s("    Structures for maintaining internal state about conversation participants to help\n    provide more accurate participant information to Pecan clients.\n\nALLOWED EGRESSES: Stays within PCC on-device.\nALLOWED USAGES: Pecan pipeline.");
                                nznVar.r((jga[]) Arrays.copyOf(jgb.a, 5));
                                izd izdVar = fwu.a;
                                Duration ofDays = Duration.ofDays(2L);
                                ogo.d(ofDays, "ofDays(...)");
                                nznVar.t(izdVar, ofDays, f);
                                return ocn.a;
                            }
                            mby mbyVar = (mby) obj;
                            ogo.e(mbyVar, "$this$target");
                            mbyVar.e(jbc.a);
                            mbyVar.c(jah.a);
                            mbyVar.d("contactName", b);
                            mbyVar.d("packageName", a);
                            mbyVar.d("isSender", c);
                            mbyVar.d("conversationThreadIds", e);
                            return ocn.a;
                        }
                        jbk jbkVar = (jbk) obj;
                        ogo.e(jbkVar, "$this$invoke");
                        jbkVar.b("id", d);
                        return ocn.a;
                    }
                    return hnd.R(obj);
                }
                return hnd.R(obj);
            }
            return hnd.R(obj);
        }
        return hnd.R(obj);
    }
}
