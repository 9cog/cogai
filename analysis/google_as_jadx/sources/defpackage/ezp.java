package defpackage;

import j$.time.Duration;
import j$.time.Instant;
import j$.util.Map;
/* compiled from: PG */
/* renamed from: ezp  reason: default package */
/* loaded from: classes.dex */
final class ezp extends ogp implements oft {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ezp(Object obj, int i) {
        super(1);
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, ewl] */
    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i = this.b;
        if (i != 0) {
            boolean z = true;
            if (i != 1) {
                ewl ewlVar = (ewl) obj;
                ogo.e(ewlVar, "it");
                Duration between = Duration.between(ewlVar.b(), Instant.now());
                ogo.d(between, "between(...)");
                ews a = ewlVar.a();
                Duration duration = ewlVar.a().u;
                ogo.d(duration, "retentionPeriod");
                Duration minus = ((Duration) Map.EL.getOrDefault(((ezt) this.a).d, a, duration)).minus(ezt.a);
                ogo.d(minus, "minus(...)");
                if (between.compareTo(minus) < 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
            eyt eytVar = (eyt) obj;
            ogo.e(eytVar, "it");
            eytVar.o(this.a);
            return ocn.a;
        }
        ewl ewlVar2 = (ewl) obj;
        ogo.e(ewlVar2, "it");
        return Boolean.valueOf(ogo.i(ewlVar2, this.a));
    }
}
