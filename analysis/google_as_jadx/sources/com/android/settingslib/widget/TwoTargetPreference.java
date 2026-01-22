package com.android.settingslib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.preference.Preference;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class TwoTargetPreference extends Preference {
    public TwoTargetPreference(Context context) {
        super(context);
        o(context);
    }

    private final void o(Context context) {
        int i;
        if (true != bjd.a(context)) {
            i = R.layout.preference_two_target;
        } else {
            i = R.layout.settingslib_expressive_preference_two_target;
        }
        this.x = i;
        context.getResources().getDimensionPixelSize(R.dimen.two_target_pref_small_icon_size);
        context.getResources().getDimensionPixelSize(R.dimen.two_target_pref_medium_icon_size);
        int j = j();
        if (j != 0) {
            this.y = j;
        }
    }

    @Override // androidx.preference.Preference
    public void a(afc afcVar) {
        int i;
        super.a(afcVar);
        ImageView imageView = (ImageView) afcVar.a.findViewById(16908294);
        View C = afcVar.C(R.id.two_target_divider);
        View C2 = afcVar.C(16908312);
        boolean l = l();
        int i2 = 0;
        if (C != null) {
            if (true != l) {
                i = 0;
            } else {
                i = 8;
            }
            C.setVisibility(i);
        }
        if (C2 != null) {
            if (true == l) {
                i2 = 8;
            }
            C2.setVisibility(i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int j() {
        return 0;
    }

    protected boolean l() {
        if (j() == 0) {
            return true;
        }
        return false;
    }

    public TwoTargetPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o(context);
    }

    public TwoTargetPreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        o(context);
    }

    public TwoTargetPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        o(context);
    }
}
