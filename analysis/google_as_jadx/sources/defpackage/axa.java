package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: axa  reason: default package */
/* loaded from: classes.dex */
public final class axa extends afs {
    public axa(agp agpVar) {
        super(agpVar);
    }

    @Override // defpackage.agz
    protected final String a() {
        return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
    }

    @Override // defpackage.afs
    protected final /* synthetic */ void c(akg akgVar, Object obj) {
        awp awpVar = (awp) obj;
        akgVar.g(1, awpVar.a);
        akgVar.e(2, wn.F(awpVar.b));
        akgVar.g(3, awpVar.c);
        akgVar.g(4, awpVar.d);
        apa apaVar = awpVar.e;
        apa apaVar2 = apa.a;
        akgVar.c(5, yf.h(apaVar));
        akgVar.c(6, yf.h(awpVar.f));
        akgVar.e(7, awpVar.g);
        akgVar.e(8, awpVar.h);
        akgVar.e(9, awpVar.i);
        akgVar.e(10, awpVar.k);
        akgVar.e(11, wn.C(awpVar.l));
        akgVar.e(12, awpVar.m);
        akgVar.e(13, awpVar.n);
        akgVar.e(14, awpVar.o);
        akgVar.e(15, awpVar.p);
        akgVar.e(16, awpVar.q ? 1L : 0L);
        akgVar.e(17, wn.E(awpVar.r));
        akgVar.e(18, awpVar.s);
        akgVar.e(19, awpVar.t);
        akgVar.e(20, awpVar.u);
        akgVar.e(21, awpVar.v);
        akgVar.e(22, awpVar.w);
        String str = awpVar.x;
        if (str == null) {
            akgVar.f(23);
        } else {
            akgVar.g(23, str);
        }
        aow aowVar = awpVar.j;
        akgVar.e(24, wn.D(aowVar.b));
        akgVar.c(25, wn.M(aowVar.c));
        akgVar.e(26, aowVar.d ? 1L : 0L);
        akgVar.e(27, aowVar.e ? 1L : 0L);
        akgVar.e(28, aowVar.f ? 1L : 0L);
        akgVar.e(29, aowVar.g ? 1L : 0L);
        akgVar.e(30, aowVar.h);
        akgVar.e(31, aowVar.i);
        akgVar.c(32, wn.N(aowVar.j));
    }
}
