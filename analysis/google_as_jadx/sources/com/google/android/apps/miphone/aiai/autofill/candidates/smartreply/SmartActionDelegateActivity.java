package com.google.android.apps.miphone.aiai.autofill.candidates.smartreply;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
/* compiled from: PG */
/* loaded from: classes.dex */
public class SmartActionDelegateActivity extends Activity {
    public static final /* synthetic */ int a = 0;
    private static final lph b = flb.a;

    private final void a() {
        PendingIntent pendingIntent;
        Intent intent = getIntent();
        if (intent != null && (pendingIntent = (PendingIntent) intent.getParcelableExtra("realAction")) != null) {
            try {
                pendingIntent.send(this, 0, new Intent().addFlags(268435456));
            } catch (PendingIntent.CanceledException e) {
                ((lpe) ((lpe) ((lpe) b.h()).i(e)).j("com/google/android/apps/miphone/aiai/autofill/candidates/smartreply/SmartActionDelegateActivity", "launchAction", 'W', "SmartActionDelegateActivity.java")).s("Action intent got canceled");
            }
        }
    }

    @Override // android.app.Activity
    protected final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a();
        finish();
    }
}
