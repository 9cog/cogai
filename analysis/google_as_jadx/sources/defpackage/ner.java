package defpackage;
/* compiled from: PG */
/* renamed from: ner  reason: default package */
/* loaded from: classes.dex */
public final class ner implements jio {
    private final jin a;
    private nes b = new nes();

    public ner(jin jinVar) {
        this.a = jinVar;
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ Object a() {
        nes nesVar = this.b;
        this.b = new nes();
        return nesVar;
    }

    @Override // defpackage.jio
    public final String b() {
        return "Feedback";
    }

    @Override // defpackage.jio
    public final String[] c() {
        return new String[]{"Feedback__enable_debug_hprof_dumps", "Feedback__enable_uncaught_exception_counter", "Feedback__silent_feedback_crash_rate_percent"};
    }

    @Override // defpackage.jio
    public final /* bridge */ /* synthetic */ void d() {
        jin jinVar = this.a;
        this.b.a = jinVar.b("Feedback__enable_debug_hprof_dumps", false);
        jin jinVar2 = this.a;
        this.b.b = jinVar2.b("Feedback__enable_uncaught_exception_counter", true);
        jin jinVar3 = this.a;
        this.b.c = jinVar3.d("Feedback__silent_feedback_crash_rate_percent", 1L);
    }
}
