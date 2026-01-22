package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class PreferenceScreen extends PreferenceGroup {
    public final boolean e;

    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, ta.R(context, R.attr.preferenceScreenStyle, 16842891));
        this.e = true;
    }

    @Override // androidx.preference.PreferenceGroup
    public final boolean ae() {
        return false;
    }

    @Override // androidx.preference.Preference
    protected final void d() {
        aex aexVar;
        if (this.r == null && this.s == null && j() != 0 && (aexVar = this.j.e) != null) {
            aexVar.aC();
        }
    }
}
