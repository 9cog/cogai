package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class WorkManagerInitializer implements akj {
    static {
        apt.a("WrkMgrInitializer");
    }

    @Override // defpackage.akj
    public final /* synthetic */ Object a(Context context) {
        apt.b();
        aot aotVar = new aot(new jju(null, null));
        ogo.e(context, "context");
        ask.d(context, aotVar);
        return aaw.c(context);
    }

    @Override // defpackage.akj
    public final List b() {
        return Collections.emptyList();
    }
}
