package defpackage;

import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: euz  reason: default package */
/* loaded from: classes.dex */
final class euz extends ogp implements oft {
    final /* synthetic */ String a = "SELECT * FROM echo_search_event ORDER BY trigger_time asc; ";

    public euz() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        Integer valueOf;
        bdx bdxVar = (bdx) obj;
        ogo.e(bdxVar, "_connection");
        aih l = bdxVar.l(this.a);
        try {
            int w = wn.w(l, "echo_search_event_id");
            int w2 = wn.w(l, "query");
            int w3 = wn.w(l, "action_type");
            int w4 = wn.w(l, "trigger_time");
            int w5 = wn.w(l, "result_id");
            int w6 = wn.w(l, "result_type_name");
            int w7 = wn.w(l, "package_name");
            int w8 = wn.w(l, "user_id");
            int w9 = wn.w(l, "location");
            ArrayList arrayList = new ArrayList();
            while (l.m()) {
                if (l.l(w)) {
                    valueOf = null;
                } else {
                    valueOf = Integer.valueOf((int) l.c(w));
                }
                arrayList.add(new evb(valueOf, l.e(w2), (int) l.c(w3), l.c(w4), l.e(w5), l.e(w6), l.e(w7), (int) l.c(w8), l.e(w9)));
            }
            return arrayList;
        } finally {
            l.j();
        }
    }
}
