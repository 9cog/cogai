package defpackage;

import j$.time.Duration;
import j$.time.Instant;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: erv  reason: default package */
/* loaded from: classes.dex */
public final class erv extends ogp implements oft {
    private final /* synthetic */ int c;
    public static final erv b = new erv(1);
    public static final erv a = new erv(0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public erv(int i) {
        super(1);
        this.c = i;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        int i = this.c;
        boolean z = true;
        if (i != 0) {
            if (i != 1) {
                ewl ewlVar = (ewl) obj;
                ogo.e(ewlVar, "it");
                Duration between = Duration.between(ewlVar.b(), Instant.now());
                ogo.d(between, "between(...)");
                Duration duration = ewlVar.a().u;
                ogo.d(duration, "retentionPeriod");
                Duration minus = duration.minus(esc.c);
                ogo.d(minus, "minus(...)");
                if (between.compareTo(minus) < 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
            ogo.e((ewl) obj, "it");
            return true;
        }
        ogo.e((ewl) obj, "it");
        return true;
    }
}
