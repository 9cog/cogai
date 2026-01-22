package defpackage;

import android.content.res.Configuration;
import android.view.WindowMetrics;
/* compiled from: PG */
/* renamed from: aoq  reason: default package */
/* loaded from: classes.dex */
public final class aoq {
    public static final aoq a = new aoq();

    private aoq() {
    }

    public static final float a(Configuration configuration, WindowMetrics windowMetrics) {
        ogo.e(configuration, "configuration");
        ogo.e(windowMetrics, "windowMetrics");
        return windowMetrics.getDensity();
    }
}
