package defpackage;

import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: eug  reason: default package */
/* loaded from: classes.dex */
final class eug extends ogp implements oft {
    final /* synthetic */ String a = "SELECT * FROM echo_notification_event ORDER BY trigger_time asc; ";

    public eug() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i;
        ArrayList arrayList;
        Integer valueOf;
        String e;
        int i2;
        Integer valueOf2;
        int i3;
        Integer valueOf3;
        String e2;
        int i4;
        String e3;
        bdx bdxVar = (bdx) obj;
        ogo.e(bdxVar, "_connection");
        aih l = bdxVar.l(this.a);
        try {
            int w = wn.w(l, "echo_notification_event_id");
            int w2 = wn.w(l, "trigger_time");
            int w3 = wn.w(l, "metrics_event_type");
            int w4 = wn.w(l, "importance");
            int w5 = wn.w(l, "reason");
            int w6 = wn.w(l, "conversation_shortcut_id");
            int w7 = wn.w(l, "echo_app_target_id");
            int w8 = wn.w(l, "package_name");
            int w9 = wn.w(l, "class_name");
            int w10 = wn.w(l, "user_id");
            int w11 = wn.w(l, "app_target_type");
            int w12 = wn.w(l, "shortcut_metadata_id");
            int w13 = wn.w(l, "shortcut_id");
            int w14 = wn.w(l, "component_name");
            int w15 = wn.w(l, "short_label");
            ArrayList arrayList2 = new ArrayList();
            while (l.m()) {
                String str = null;
                if (l.l(w)) {
                    i = w14;
                    arrayList = arrayList2;
                    valueOf = null;
                } else {
                    i = w14;
                    arrayList = arrayList2;
                    valueOf = Integer.valueOf((int) l.c(w));
                }
                long c = l.c(w2);
                int c2 = (int) l.c(w3);
                int i5 = w2;
                int i6 = w3;
                int c3 = (int) l.c(w4);
                int i7 = w4;
                int c4 = (int) l.c(w5);
                if (l.l(w6)) {
                    e = null;
                } else {
                    e = l.e(w6);
                }
                if (l.l(w7)) {
                    i2 = w5;
                    valueOf2 = null;
                } else {
                    i2 = w5;
                    valueOf2 = Integer.valueOf((int) l.c(w7));
                }
                String e4 = l.e(w8);
                String e5 = l.e(w9);
                int c5 = (int) l.c(w10);
                int i8 = w6;
                int c6 = (int) l.c(w11);
                if (l.l(w12)) {
                    i3 = w7;
                    valueOf3 = null;
                } else {
                    i3 = w7;
                    valueOf3 = Integer.valueOf((int) l.c(w12));
                }
                if (l.l(w13)) {
                    e2 = null;
                } else {
                    e2 = l.e(w13);
                }
                int i9 = w;
                int i10 = i;
                if (l.l(i10)) {
                    i4 = i10;
                    e3 = null;
                } else {
                    i4 = i10;
                    e3 = l.e(i10);
                }
                int i11 = w8;
                int i12 = w15;
                if (!l.l(i12)) {
                    str = l.e(i12);
                }
                String str2 = str;
                int i13 = w9;
                euk eukVar = new euk(valueOf, new ete(valueOf2, e4, e5, c5, new evf(valueOf3, e2, e3, str2), c6), c, c2, c3, c4, e);
                ArrayList arrayList3 = arrayList;
                arrayList3.add(eukVar);
                w8 = i11;
                w = i9;
                w9 = i13;
                w3 = i6;
                w4 = i7;
                w5 = i2;
                w6 = i8;
                w7 = i3;
                w14 = i4;
                w15 = i12;
                arrayList2 = arrayList3;
                w2 = i5;
            }
            return arrayList2;
        } finally {
            l.j();
        }
    }
}
