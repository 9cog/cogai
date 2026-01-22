package defpackage;

import j$.time.Duration;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: jgf  reason: default package */
/* loaded from: classes.dex */
final class jgf extends ogp implements oft {
    private final /* synthetic */ int c;
    public static final jgf b = new jgf(1);
    public static final jgf a = new jgf(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jgf(int i) {
        super(1);
        this.c = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.c != 0) {
            mby mbyVar = (mby) obj;
            ogo.e(mbyVar, "$this$target");
            mbyVar.e(jbc.a);
            mbyVar.d("componentName", jge.p);
            mbyVar.d("autofillId", jge.q);
            mbyVar.d("eventType", jge.r);
            mbyVar.d("eventTimestampMs", jge.s);
            mbyVar.d("textOnScreen", jge.t);
            mbyVar.d("typedText", jge.u);
            return ocn.a;
        }
        nzn nznVar = (nzn) obj;
        ogo.e(nznVar, "$this$flavoredPolicies");
        nznVar.s("Track Autofill AnnotatorPipelineSetup annotators' output data.\n\nALLOWED EGRESSES: Stays within PCC on-device.\nALLOWED USAGES: Autofill annotators.");
        nznVar.r((jga[]) Arrays.copyOf(jgb.a, 5));
        izd izdVar = jbs.a;
        Duration duration = Duration.ZERO;
        ogo.d(duration, "ZERO");
        nznVar.t(izdVar, duration, jge.c);
        izd izdVar2 = jca.a;
        Duration duration2 = Duration.ZERO;
        ogo.d(duration2, "ZERO");
        nznVar.t(izdVar2, duration2, jge.l);
        izd izdVar3 = jcj.a;
        Duration duration3 = Duration.ZERO;
        ogo.d(duration3, "ZERO");
        nznVar.t(izdVar3, duration3, b);
        return ocn.a;
    }
}
