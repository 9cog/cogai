package defpackage;

import android.app.Activity;
import androidx.core.widget.NestedScrollView;
import com.google.android.apps.miphone.aiai.captions.settingsui.settingsactivity.CaptionsSettingsActivity;
import com.google.android.apps.miphone.aiai.captions.settingsui.settingsfragments.CaptionsServiceEnabledPreferenceFragment;
import com.google.android.libraries.barhopper.Barcode;
import java.util.concurrent.ScheduledFuture;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: cyz  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cyz implements Runnable {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ cyz(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [czn, cos] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                CaptionsSettingsActivity captionsSettingsActivity = (CaptionsSettingsActivity) this.a;
                if (captionsSettingsActivity.G != null) {
                    captionsSettingsActivity.r.c(captionsSettingsActivity.J);
                }
                if (captionsSettingsActivity.t.ah()) {
                    ?? r0 = captionsSettingsActivity.w;
                    czy czyVar = (czy) r0;
                    czyVar.e.c(r0);
                    if (!czyVar.b.T()) {
                        czyVar.b.am();
                    } else {
                        czyVar.f.ifPresent(new czp(czv.a, 3));
                    }
                    if (czyVar.b.Q()) {
                        czyVar.g.ifPresent(new czp(czv.b, 1));
                    }
                }
                cyy cyyVar = captionsSettingsActivity.H;
                Function a = cyyVar.a();
                if (a != null) {
                    a.apply(null);
                }
                ScheduledFuture scheduledFuture = cyyVar.e;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(true);
                    cyyVar.e = null;
                    return;
                }
                return;
            case 1:
                CaptionsServiceEnabledPreferenceFragment captionsServiceEnabledPreferenceFragment = ((CaptionsSettingsActivity) this.a).G;
                if (captionsServiceEnabledPreferenceFragment != null) {
                    captionsServiceEnabledPreferenceFragment.aD();
                    return;
                }
                return;
            case 2:
                ws.w((Activity) this.a, "com.google.android.apps.miphone.aiai.captions.SETTINGS_ACTIVITY_STOPPED");
                return;
            case 3:
                ((CaptionsSettingsActivity) this.a).u.v();
                return;
            case 4:
                lph lphVar = CaptionsSettingsActivity.p;
                ((NestedScrollView) this.a).n(130);
                return;
            case Barcode.PRODUCT /* 5 */:
                ((CaptionsSettingsActivity) this.a).u.m();
                return;
            case Barcode.SMS /* 6 */:
                ((CaptionsSettingsActivity) this.a).u.l();
                return;
            case Barcode.TEXT /* 7 */:
                ((CaptionsSettingsActivity) this.a).u.p();
                return;
            case 8:
                ((CaptionsSettingsActivity) this.a).u.o();
                return;
            case Barcode.WIFI /* 9 */:
                ((CaptionsSettingsActivity) this.a).u.n();
                return;
            default:
                ws.w((Activity) this.a, "com.google.android.apps.miphone.aiai.captions.SETTINGS_ACTIVITY_STARTED");
                return;
        }
    }
}
