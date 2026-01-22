package com.google.android.apps.miphone.aiai.echo.settings.ui.smartspace;

import android.content.Context;
import android.text.method.MovementMethod;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.SwitchPreference;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class LinkableSwitchPreference extends SwitchPreference {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkableSwitchPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ogo.e(context, "context");
    }

    @Override // androidx.preference.SwitchPreference, androidx.preference.Preference
    public final void a(afc afcVar) {
        ogo.e(afcVar, "holder");
        super.a(afcVar);
        View C = afcVar.C(16908304);
        if (C instanceof TextView) {
            int i = fja.a;
            TextView textView = (TextView) C;
            ogo.e(textView, "textView");
            MovementMethod movementMethod = textView.getMovementMethod();
            if (!(movementMethod instanceof fja)) {
                textView.setMovementMethod(new fja(movementMethod));
            }
            textView.setFocusable(false);
            textView.setClickable(false);
            textView.setLongClickable(false);
        }
    }
}
