package defpackage;
/* compiled from: PG */
/* renamed from: eud  reason: default package */
/* loaded from: classes.dex */
public final class eud extends afr {
    @Override // defpackage.afr
    protected final String a() {
        return "INSERT OR ABORT INTO `echo_notification_event` (`echo_notification_event_id`,`trigger_time`,`metrics_event_type`,`importance`,`reason`,`conversation_shortcut_id`,`echo_app_target_id`,`package_name`,`class_name`,`user_id`,`app_target_type`,`shortcut_metadata_id`,`shortcut_id`,`component_name`,`short_label`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
    }

    @Override // defpackage.afr
    public final /* synthetic */ void b(ajk ajkVar, Object obj) {
        euk eukVar = (euk) obj;
        Integer num = eukVar.a;
        if (num == null) {
            ajkVar.h(1);
        } else {
            ajkVar.g(1, num.intValue());
        }
        ajkVar.g(2, eukVar.c);
        ajkVar.g(3, eukVar.d);
        ajkVar.g(4, eukVar.e);
        ajkVar.g(5, eukVar.f);
        String str = eukVar.g;
        if (str == null) {
            ajkVar.h(6);
        } else {
            ajkVar.i(6, str);
        }
        ete eteVar = eukVar.b;
        Integer num2 = eteVar.a;
        if (num2 == null) {
            ajkVar.h(7);
        } else {
            ajkVar.g(7, num2.intValue());
        }
        ajkVar.i(8, eteVar.b);
        ajkVar.i(9, eteVar.c);
        ajkVar.g(10, eteVar.d);
        ajkVar.g(11, eteVar.f);
        evf evfVar = eteVar.e;
        Integer num3 = evfVar.a;
        if (num3 == null) {
            ajkVar.h(12);
        } else {
            ajkVar.g(12, num3.intValue());
        }
        String str2 = evfVar.b;
        if (str2 == null) {
            ajkVar.h(13);
        } else {
            ajkVar.i(13, str2);
        }
        String str3 = evfVar.c;
        if (str3 == null) {
            ajkVar.h(14);
        } else {
            ajkVar.i(14, str3);
        }
        String str4 = evfVar.d;
        if (str4 == null) {
            ajkVar.h(15);
        } else {
            ajkVar.i(15, str4);
        }
    }
}
