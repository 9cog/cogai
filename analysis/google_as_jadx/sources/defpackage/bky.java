package defpackage;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
/* compiled from: PG */
/* renamed from: bky  reason: default package */
/* loaded from: classes.dex */
public final class bky extends hdv {
    public final hei a;

    public bky(hei heiVar) {
        this.a = heiVar;
    }

    @Override // defpackage.hdv
    public final /* synthetic */ Object a() {
        String n = this.a.n(bkz.a, "[]");
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(n);
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.getString(i));
            }
        } catch (JSONException e) {
            ((lpe) ((lpe) fkx.a.h()).i(e)).s("Could not parse json data");
        }
        lgq lgqVar = bku.a;
        bkt bktVar = new bkt();
        bktVar.c(false);
        bktVar.b = "aiai/action_ranking_rp/prod";
        bktVar.c = 14;
        bktVar.h = (byte) (bktVar.h | 2);
        bktVar.b(bku.a);
        bktVar.a("verb_preserving_action_invoke_frequency");
        bktVar.e(bku.b.floatValue());
        bktVar.d(bku.c.floatValue());
        bktVar.b(lgq.j(arrayList));
        bktVar.a(hfc.g(this.a, bkz.b));
        bktVar.e(hfc.d(this.a, bkz.c).floatValue());
        bktVar.d(hfc.d(this.a, bkz.e).floatValue());
        bktVar.c(hfc.c(this.a, bkz.d).booleanValue());
        if (bktVar.h == 15 && bktVar.b != null && bktVar.d != null && bktVar.e != null) {
            return new bkv(bktVar.a, bktVar.b, bktVar.c, bktVar.d, bktVar.e, bktVar.f, bktVar.g);
        }
        StringBuilder sb = new StringBuilder();
        if ((bktVar.h & 1) == 0) {
            sb.append(" enableActionRankingLearning");
        }
        if (bktVar.b == null) {
            sb.append(" learningPopulationName");
        }
        if ((bktVar.h & 2) == 0) {
            sb.append(" learningExampleTtlDays");
        }
        if (bktVar.d == null) {
            sb.append(" actionRankingTypeByEntityType");
        }
        if (bktVar.e == null) {
            sb.append(" actionRankingType");
        }
        if ((bktVar.h & 4) == 0) {
            sb.append(" randomRankingProb");
        }
        if ((bktVar.h & 8) == 0) {
            sb.append(" irrelevantDeviceSelectionProb");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }
}
