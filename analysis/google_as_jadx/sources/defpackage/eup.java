package defpackage;

import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: eup  reason: default package */
/* loaded from: classes.dex */
final class eup extends ogp implements oft {
    final /* synthetic */ String a = "SELECT * FROM pnb_aggregation_event ORDER BY trigger_time asc; ";

    public eup() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        Integer valueOf;
        bdx bdxVar = (bdx) obj;
        ogo.e(bdxVar, "_connection");
        aih l = bdxVar.l(this.a);
        try {
            int w = wn.w(l, "pnb_aggregation_event_id");
            int w2 = wn.w(l, "trigger_time");
            int w3 = wn.w(l, "query");
            int w4 = wn.w(l, "search_counts");
            int w5 = wn.w(l, "week_number");
            int w6 = wn.w(l, "day_of_week");
            int w7 = wn.w(l, "docId");
            int w8 = wn.w(l, "docType");
            int w9 = wn.w(l, "clicks");
            int w10 = wn.w(l, "position_adjusted_impressions");
            ArrayList arrayList = new ArrayList();
            while (l.m()) {
                if (l.l(w)) {
                    valueOf = null;
                } else {
                    valueOf = Integer.valueOf((int) l.c(w));
                }
                int i = w2;
                int i2 = w3;
                int i3 = w4;
                int i4 = w5;
                int i5 = w6;
                arrayList.add(new eur(valueOf, l.c(w2), l.e(w3), (int) l.c(w4), (int) l.c(w5), (int) l.c(w6), l.e(w7), l.e(w8), (int) l.c(w9), (float) l.a(w10)));
                w2 = i;
                w3 = i2;
                w4 = i3;
                w5 = i4;
                w6 = i5;
            }
            return arrayList;
        } finally {
            l.j();
        }
    }
}
