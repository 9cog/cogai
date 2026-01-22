package defpackage;

import android.view.View;
import androidx.preference.Preference;
/* compiled from: PG */
/* renamed from: adz  reason: default package */
/* loaded from: classes.dex */
public final class adz implements View.OnClickListener {
    final /* synthetic */ Preference a;

    public adz(Preference preference) {
        this.a = preference;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.a.b(view);
    }
}
