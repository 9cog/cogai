package androidx.activity;

import android.view.View;
/* loaded from: classes.dex */
public final class x {
    public static final void a(View view, s fullyDrawnReporterOwner) {
        kotlin.jvm.internal.k.e(view, "<this>");
        kotlin.jvm.internal.k.e(fullyDrawnReporterOwner, "fullyDrawnReporterOwner");
        view.setTag(w.report_drawn, fullyDrawnReporterOwner);
    }
}
