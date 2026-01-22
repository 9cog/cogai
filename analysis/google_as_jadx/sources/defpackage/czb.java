package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.google.android.apps.miphone.aiai.captions.settingsui.settingsactivity.CaptionsSettingsActivity;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: czb  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class czb implements View.OnClickListener {
    public final /* synthetic */ CaptionsSettingsActivity a;
    private final /* synthetic */ int b;

    public /* synthetic */ czb(CaptionsSettingsActivity captionsSettingsActivity, int i) {
        this.b = i;
        this.a = captionsSettingsActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    CaptionsSettingsActivity captionsSettingsActivity = this.a;
                    if (i != 3) {
                        captionsSettingsActivity.t();
                        return;
                    } else {
                        captionsSettingsActivity.t();
                        return;
                    }
                }
                this.a.v();
                return;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            CaptionsSettingsActivity captionsSettingsActivity2 = this.a;
            intent.setData(Uri.parse(captionsSettingsActivity2.getString(R.string.live_caption_help_center_uri)));
            captionsSettingsActivity2.startActivity(intent);
            return;
        }
        this.a.v();
    }
}
