package com.google.android.apps.miphone.aiai.autofill.settings.keyboard;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.apps.miphone.aiai.autofill.settings.keyboard.AttributionDialogActivity;
import com.google.android.apps.miphone.aiai.autofill.settings.keyboard.s.KeyboardSuggestionsSettingsActivity;
import com.google.android.as.R;
import j$.util.Optional;
/* compiled from: PG */
/* loaded from: classes.dex */
public class AttributionDialogActivity extends cab {
    public final og p = j(new or(), new of() { // from class: bzw
        @Override // defpackage.of
        public final void a(Object obj) {
            oe oeVar = (oe) obj;
            AttributionDialogActivity.this.finish();
        }
    });

    private static boolean s(gax gaxVar) {
        if (gaxVar != gax.SMART_REPLY && gaxVar != gax.AICORE_SMART_REPLY) {
            return false;
        }
        return true;
    }

    @Override // defpackage.cab, defpackage.ah, defpackage.ni, defpackage.ch, android.app.Activity
    public final void onCreate(Bundle bundle) {
        final String str;
        boolean z;
        String string;
        String string2;
        int i;
        super.onCreate(bundle);
        getWindow().addFlags(131072);
        Intent intent = getIntent();
        gax gaxVar = gax.UNKNOWN;
        String str2 = "";
        if (intent == null) {
            str = "";
        } else {
            int intExtra = intent.getIntExtra("providerType", 0);
            String str3 = (String) Optional.ofNullable(intent.getStringExtra("contentSourcePackage")).orElse("");
            String str4 = (String) Optional.ofNullable(intent.getStringExtra("candidate")).orElse("");
            try {
                gaxVar = gax.b(intExtra);
            } catch (IllegalArgumentException unused) {
            }
            str = str4;
            str2 = str3;
        }
        kjr kjrVar = new kjr(this, 2132019656);
        kjrVar.q();
        WindowInsets windowInsets = getWindow().getWindowManager().getMaximumWindowMetrics().getWindowInsets();
        int i2 = windowInsets.getInsets(WindowInsets.Type.ime()).bottom - windowInsets.getInsets(WindowInsets.Type.systemBars()).bottom;
        if (i2 > 0 && getResources().getConfiguration().orientation == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kjrVar.b.bottom = i2 + getResources().getDimensionPixelSize(R.dimen.autofill_attribution_dialog_background_inset_bottom_delta);
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.autofill_attribution_dialog_background_inset_start);
        if (kjrVar.a().getResources().getConfiguration().getLayoutDirection() == 1) {
            kjrVar.b.right = dimensionPixelSize;
        } else {
            kjrVar.b.left = dimensionPixelSize;
        }
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.autofill_attribution_dialog_background_inset_end);
        if (kjrVar.a().getResources().getConfiguration().getLayoutDirection() == 1) {
            kjrVar.b.left = dimensionPixelSize2;
        } else {
            kjrVar.b.right = dimensionPixelSize2;
        }
        cu b = kjrVar.b();
        Window window = b.getWindow();
        if (window != null) {
            if (true != z) {
                i = 17;
            } else {
                i = 80;
            }
            window.setGravity(i);
            window.setDimAmount(0.0f);
        }
        b.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: bzz
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                AttributionDialogActivity.this.finish();
            }
        });
        b.create();
        if (s(gaxVar)) {
            string = getString(R.string.attribution_title_smart_reply);
        } else if (gaxVar == gax.VISUAL_CORTEX) {
            string = getString(R.string.attribution_title_smart_copy);
        } else {
            string = getString(R.string.attribution_title_default);
        }
        if (s(gaxVar)) {
            string2 = getString(R.string.attribution_message_smart_reply_prefix, wr.q(this, str2).orElse(getString(R.string.attribution_message_current_screen)));
        } else if (gaxVar == gax.VISUAL_CORTEX) {
            string2 = getString(R.string.attribution_message_smart_copy_prefix, wr.q(this, str2).orElse(getString(R.string.attribution_message_previous_screen)));
        } else {
            string2 = getString(R.string.attribution_message_default);
        }
        TextView textView = (TextView) b.findViewById(R.id.attribution_dialog_title);
        if (textView != null) {
            textView.setText(string);
        }
        TextView textView2 = (TextView) b.findViewById(R.id.attribution_dialog_message);
        if (textView2 != null) {
            textView2.setText(string2);
        }
        LinearLayout linearLayout = (LinearLayout) b.findViewById(R.id.settings_layout);
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: bzx
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Intent intent2 = new Intent();
                    AttributionDialogActivity attributionDialogActivity = AttributionDialogActivity.this;
                    intent2.setClass(attributionDialogActivity, KeyboardSuggestionsSettingsActivity.class);
                    intent2.addFlags(402653184);
                    attributionDialogActivity.startActivity(intent2);
                }
            });
        }
        ImageView imageView = (ImageView) b.findViewById(R.id.action_icon);
        if (imageView != null) {
            imageView.setImageResource(R.drawable.quantum_gm_ic_settings_white_24);
        }
        TextView textView3 = (TextView) b.findViewById(R.id.action_textview);
        if (textView3 != null) {
            textView3.setText(getString(R.string.attribution_settings_button));
        }
        if (s(gaxVar)) {
            LinearLayout linearLayout2 = (LinearLayout) b.findViewById(R.id.feedback_layout);
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
                linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: bzy
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        Intent intent2 = new Intent("android.intent.action.BUG_REPORT");
                        intent2.setPackage("com.google.android.gms");
                        Bundle bundle2 = new Bundle();
                        bundle2.putString("candidate", str);
                        intent2.putExtra("com.android.feedback.PSD_EXTRA", bundle2);
                        intent2.putExtra("category_tag", "com.google.android.apps.miphone.aiai.autofill.USER_INITIATED_FEEDBACK_REPORT");
                        intent2.putExtra("com.android.feedback.TRIGGER_ID_EXTRA", "android_input_smart_reply");
                        AttributionDialogActivity.this.p.b(intent2);
                    }
                });
            }
            ImageView imageView2 = (ImageView) b.findViewById(R.id.feedback_icon);
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.gs_feedback_vd_theme_24);
            }
            TextView textView4 = (TextView) b.findViewById(R.id.feedback_textview);
            if (textView4 != null) {
                textView4.setText(getString(R.string.attribution_feedback_button));
            }
        }
        b.show();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.cx, defpackage.ah, android.app.Activity
    public final void onStop() {
        super.onStop();
        finish();
    }
}
