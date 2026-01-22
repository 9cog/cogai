package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.preference.Preference;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: ggh  reason: default package */
/* loaded from: classes.dex */
public final class ggh extends gge {
    @Override // defpackage.aen, defpackage.aey
    public final boolean aB(Preference preference) {
        Context u = u();
        if (u == null) {
            return super.aB(preference);
        }
        if (preference.q.equals(u.getString(R.string.user_settings_pref_key_licenses))) {
            gbs.c(u);
            return true;
        }
        return super.aB(preference);
    }

    @Override // defpackage.aen
    public final void ax(Bundle bundle, String str) {
        aA(R.xml.user_settings, str);
    }

    @Override // defpackage.aen
    public final RecyclerView b(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView b = super.b(layoutInflater, viewGroup, bundle);
        b.as(ems.k(b.getContext()));
        return b;
    }
}
