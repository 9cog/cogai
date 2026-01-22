package defpackage;

import j$.time.Duration;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: jgr  reason: default package */
/* loaded from: classes.dex */
final class jgr extends ogp implements oft {
    private final /* synthetic */ int e;
    public static final jgr d = new jgr(3);
    public static final jgr c = new jgr(2);
    public static final jgr b = new jgr(1);
    public static final jgr a = new jgr(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jgr(int i) {
        super(1);
        this.e = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i = this.e;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    nzn nznVar = (nzn) obj;
                    ogo.e(nznVar, "$this$flavoredPolicies");
                    nznVar.s("Track Visualcortex output data.\n\nALLOWED EGRESSES: Stays within PCC on-device.\nALLOWED USAGES: Visualcortex pipeline.");
                    nznVar.r((jga[]) Arrays.copyOf(jgb.a, 5));
                    izd izdVar = jec.a;
                    Duration duration = Duration.ZERO;
                    ogo.d(duration, "ZERO");
                    nznVar.t(izdVar, duration, c);
                    return ocn.a;
                }
                mby mbyVar = (mby) obj;
                ogo.e(mbyVar, "$this$target");
                mbyVar.e(jbc.a);
                mbyVar.d("id", b);
                mbyVar.d("isProcessed", a);
                return ocn.a;
            }
            return hnd.R(obj);
        }
        return hnd.R(obj);
    }
}
