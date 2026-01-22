package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import com.google.android.apps.miphone.aiai.captions.settingsui.settingsactivity.ec.ExpressiveCaptionsSettingsActivity;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: czk  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class czk implements Runnable {
    public final /* synthetic */ ExpressiveCaptionsSettingsActivity a;
    private final /* synthetic */ int b;

    public /* synthetic */ czk(ExpressiveCaptionsSettingsActivity expressiveCaptionsSettingsActivity, int i) {
        this.b = i;
        this.a = expressiveCaptionsSettingsActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        if (i != 0) {
            ExpressiveCaptionsSettingsActivity expressiveCaptionsSettingsActivity = this.a;
            if (i != 1) {
                ws.w(expressiveCaptionsSettingsActivity, "com.google.android.apps.miphone.aiai.captions.SETTINGS_ACTIVITY_STARTED");
                return;
            } else {
                ws.w(expressiveCaptionsSettingsActivity, "com.google.android.apps.miphone.aiai.captions.SETTINGS_ACTIVITY_STOPPED");
                return;
            }
        }
        final ExpressiveCaptionsSettingsActivity expressiveCaptionsSettingsActivity2 = this.a;
        expressiveCaptionsSettingsActivity2.setContentView(R.layout.expressive_captions_settings);
        aez.g(expressiveCaptionsSettingsActivity2, R.xml.pref_expressive_captions);
        ((TextView) expressiveCaptionsSettingsActivity2.findViewById(R.id.expressive_caption_footer_learn_more)).setOnClickListener(new View.OnClickListener() { // from class: czj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Intent intent = new Intent("android.intent.action.VIEW");
                ExpressiveCaptionsSettingsActivity expressiveCaptionsSettingsActivity3 = ExpressiveCaptionsSettingsActivity.this;
                intent.setData(Uri.parse(expressiveCaptionsSettingsActivity3.getString(R.string.live_caption_help_center_uri)));
                expressiveCaptionsSettingsActivity3.startActivity(intent);
            }
        });
    }
}
