package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.PersistableBundle;
import com.google.android.setupcompat.logging.CustomEvent;
import com.google.android.setupcompat.logging.MetricKey;
/* compiled from: PG */
/* renamed from: kpw  reason: default package */
/* loaded from: classes.dex */
public final class kpw {
    public static final /* synthetic */ int a = 0;

    static {
        new bdy("SetupMetricsLogger");
    }

    public static void a(Context context, CustomEvent customEvent) {
        knj.d(context, "Context cannot be null.");
        kpp a2 = kpp.a(context);
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        bundle2.putInt("CustomEvent_version", 1);
        bundle2.putLong("CustomEvent_timestamp", customEvent.a);
        bundle2.putBundle("CustomEvent_metricKey", MetricKey.a(customEvent.b));
        bundle2.putBundle("CustomEvent_bundleValues", kpm.a(new PersistableBundle(customEvent.c)));
        bundle2.putBundle("CustomEvent_pii_bundleValues", kpm.a(customEvent.d));
        bundle.putParcelable("CustomEvent_bundle", bundle2);
        a2.d(1, bundle);
    }
}
