package defpackage;

import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: etj  reason: default package */
/* loaded from: classes.dex */
final class etj extends ogp implements oft {
    final /* synthetic */ String a = "SELECT * FROM fa_score_p_corpus ORDER BY trigger_time asc, result_type asc; ";

    public etj() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        Integer valueOf;
        bdx bdxVar = (bdx) obj;
        ogo.e(bdxVar, "_connection");
        aih l = bdxVar.l(this.a);
        try {
            int w = wn.w(l, "fa_score_p_corpus_id");
            int w2 = wn.w(l, "trigger_time");
            int w3 = wn.w(l, "result_type");
            int w4 = wn.w(l, "query_length");
            int w5 = wn.w(l, "probability");
            ArrayList arrayList = new ArrayList();
            while (l.m()) {
                if (l.l(w)) {
                    valueOf = null;
                } else {
                    valueOf = Integer.valueOf((int) l.c(w));
                }
                arrayList.add(new etl(valueOf, l.c(w2), (int) l.c(w3), (int) l.c(w4), (float) l.a(w5)));
            }
            return arrayList;
        } finally {
            l.j();
        }
    }
}
