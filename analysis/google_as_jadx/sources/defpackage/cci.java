package defpackage;

import android.view.accessibility.CaptioningManager;
import com.google.android.apps.miphone.aiai.captions.CaptionsForegroundService;
/* compiled from: PG */
/* renamed from: cci  reason: default package */
/* loaded from: classes.dex */
final class cci extends CaptioningManager.CaptioningChangeListener {
    final /* synthetic */ CaptioningManager a;
    final /* synthetic */ CaptionsForegroundService b;

    public cci(CaptionsForegroundService captionsForegroundService, CaptioningManager captioningManager) {
        this.a = captioningManager;
        this.b = captionsForegroundService;
    }

    @Override // android.view.accessibility.CaptioningManager.CaptioningChangeListener
    public final void onEnabledChanged(boolean z) {
        int i = us.a;
        this.b.e(this.a);
    }

    @Override // android.view.accessibility.CaptioningManager.CaptioningChangeListener
    public final void onFontScaleChanged(float f) {
        this.b.c.e(Float.valueOf(f));
    }

    @Override // android.view.accessibility.CaptioningManager.CaptioningChangeListener
    public final void onUserStyleChanged(CaptioningManager.CaptionStyle captionStyle) {
        this.b.c.b(captionStyle);
    }
}
