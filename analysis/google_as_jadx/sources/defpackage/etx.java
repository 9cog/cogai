package defpackage;

import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: etx  reason: default package */
/* loaded from: classes.dex */
final class etx extends ogp implements oft {
    final /* synthetic */ String a = "SELECT * FROM echo_in_app_interaction_event ORDER BY trigger_time asc; ";

    public etx() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        bdx bdxVar = (bdx) obj;
        ogo.e(bdxVar, "_connection");
        aih l = bdxVar.l(this.a);
        try {
            int w = wn.w(l, "echo_in_app_interaction_event_id");
            int w2 = wn.w(l, "trigger_time");
            int w3 = wn.w(l, "package_name");
            int w4 = wn.w(l, "conversation_title");
            int w5 = wn.w(l, "chat_event_type");
            int w6 = wn.w(l, "pecan_conversation_thread_id");
            ArrayList arrayList = new ArrayList();
            while (l.m()) {
                arrayList.add(new etz((int) l.c(w), l.c(w2), l.e(w3), l.e(w4), (int) l.c(w5), l.e(w6)));
            }
            return arrayList;
        } finally {
            l.j();
        }
    }
}
