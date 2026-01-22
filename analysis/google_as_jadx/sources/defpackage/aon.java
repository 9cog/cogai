package defpackage;

import android.graphics.Rect;
import android.view.WindowMetrics;
/* compiled from: PG */
/* renamed from: aon  reason: default package */
/* loaded from: classes.dex */
public final class aon {
    static final /* synthetic */ aon a = new aon();

    static {
        new aop(null);
    }

    private aon() {
    }

    public final aom a(WindowMetrics windowMetrics) {
        ogo.e(windowMetrics, "windowMetrics");
        ogo.e(windowMetrics, "windowMetrics");
        Rect bounds = windowMetrics.getBounds();
        ogo.d(bounds, "getBounds(...)");
        return new aom(bounds, windowMetrics.getDensity());
    }
}
