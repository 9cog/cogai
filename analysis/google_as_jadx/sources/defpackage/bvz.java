package defpackage;

import android.text.TextUtils;
import java.util.Set;
/* compiled from: PG */
/* renamed from: bvz  reason: default package */
/* loaded from: classes.dex */
public final class bvz implements ecn {
    private static final heb a = new heb("Autofill__enable", true);
    private static final hef b = new hef("Autofill__candidate_provider_timeout_millis", 4700L);
    private static final hef c = new hef("Autofill__proactive_request_min_interval_millis", 0L);
    private static final heb d = new heb("Autofill__show_aicore_candidate_icon", false);
    private static final heg e = new heg("Autofill__smart_reply_blocked_packages", "");
    private static final hef f = new hef("Autofill__odllm_smart_reply_max_input_length", 20L);
    private static final heb g = new heb("Autofill__aicore_persistent_on_p24_or_above", true);
    private static final hef h = new hef("Autofill__aicore_daily_quota", 10000L);
    private static final heb i = new heb("Autofill__aicore_package_update_rebind", true);
    private static final heb j = new heb("Autofill__use_aicore_prepare_inference_engine", false);
    private static final heb k = new heb("Autofill__check_aicore_persistent_mode", true);
    private static final heb l = new heb("AutofillScreenshotMemory__enable_autofill_screenshot_memory", false);
    private static final hee m;
    private static final hed n;
    private static final hed o;

    static {
        gbb gbbVar;
        gbb gbbVar2;
        gbb gbbVar3;
        gbc gbcVar = bvp.a;
        gbf gbfVar = bvp.e;
        if (gbfVar.b == 2) {
            gbbVar = (gbb) gbfVar.c;
        } else {
            gbbVar = gbb.a;
        }
        m = new hee("AutofillScreenshotMemory__recency_with_score_ranker_decay_threshold_in_hours", Integer.valueOf(gbbVar.c));
        gbf gbfVar2 = bvp.e;
        if (gbfVar2.b == 2) {
            gbbVar2 = (gbb) gbfVar2.c;
        } else {
            gbbVar2 = gbb.a;
        }
        n = new hed("AutofillScreenshotMemory__recency_with_score_ranker_decay_constant", Float.valueOf(gbbVar2.d));
        gbf gbfVar3 = bvp.e;
        if (gbfVar3.b == 2) {
            gbbVar3 = (gbb) gbfVar3.c;
        } else {
            gbbVar3 = gbb.a;
        }
        o = new hed("AutofillScreenshotMemory__recency_with_score_ranker_decay_rate", Float.valueOf(gbbVar3.e));
    }

    @Override // defpackage.ecn
    public final /* synthetic */ Object a(Object obj, hei heiVar) {
        boolean z;
        Set ax;
        bzu bzuVar = (bzu) obj;
        ogo.e(bzuVar, "settings");
        if (bzuVar.a && hfc.c(heiVar, a).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        int i2 = oiw.b;
        long i3 = ogy.i(hfc.f(heiVar, b).longValue(), oiy.c);
        long i4 = ogy.i(hfc.f(heiVar, c).longValue(), oiy.c);
        boolean booleanValue = hfc.c(heiVar, d).booleanValue();
        String g2 = hfc.g(heiVar, e);
        ogo.d(g2, "get(...)");
        ogo.e(g2, "stringListText");
        if (TextUtils.isEmpty(g2)) {
            ax = ode.a;
        } else {
            ax = obr.ax(ogy.O(g2, new String[]{","}));
        }
        return new bvh(z, i3, i4, booleanValue, ax, hfc.f(heiVar, f).longValue(), hfc.c(heiVar, g).booleanValue(), hfc.f(heiVar, h).longValue(), bzuVar.b, hfc.c(heiVar, i).booleanValue(), hfc.c(heiVar, j).booleanValue(), hfc.c(heiVar, k).booleanValue(), hfc.c(heiVar, l).booleanValue(), hfc.e(heiVar, m).intValue(), hfc.d(heiVar, n).floatValue(), hfc.d(heiVar, o).floatValue());
    }
}
