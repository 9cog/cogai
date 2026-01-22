package defpackage;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.preference.Preference;
import com.google.android.as.R;
import j$.util.Optional;
import java.util.Set;
/* compiled from: PG */
/* renamed from: gfl  reason: default package */
/* loaded from: classes.dex */
public final class gfl extends gfy {
    public Set c;

    @Override // defpackage.aen, defpackage.aey
    public final boolean aB(Preference preference) {
        emp empVar;
        Context u = u();
        if (preference.q.equals(N(R.string.pref_clear_data)) && (empVar = this.ag) != null) {
            this.af = true;
            empVar.c(u);
            return true;
        }
        if (u != null && preference.q.equals(N(R.string.pref_learn_more))) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(u.getString(R.string.privacy_hub_settings_info_learn_more_url_oem)));
            try {
                ah(intent);
            } catch (ActivityNotFoundException unused) {
                Toast.makeText(u, (int) R.string.no_url_handler_found_toast, 0).show();
            }
        } else if (u != null && preference.q.equals("pref_licenses")) {
            gbs.c(u);
            return true;
        } else {
            for (gfb gfbVar : this.c) {
                if (TextUtils.equals(preference.q, gfbVar.c())) {
                    ((aen) this).a.c();
                    gfbVar.e();
                    Optional b = gfbVar.b();
                    Context u2 = u();
                    lob lobVar = ggg.a;
                    if (!b.isEmpty()) {
                        if (((Intent) b.get()).resolveActivityInfo(u2.getPackageManager(), 0) == null) {
                            ComponentName component = ((Intent) b.get()).getComponent();
                            if (component != null) {
                                ((lnz) ((lnz) ggg.a.h()).j("com/google/android/apps/miphone/aiai/settings/ui/user/PccSettingsUtil", "isValidIntent", 70, "PccSettingsUtil.java")).v("Activity does not exist: '%s'", component.getClassName());
                            } else {
                                ((lnz) ((lnz) ggg.a.h()).j("com/google/android/apps/miphone/aiai/settings/ui/user/PccSettingsUtil", "isValidIntent", 72, "PccSettingsUtil.java")).s("Unknown activity");
                            }
                        } else {
                            ah((Intent) b.get());
                        }
                    }
                }
            }
            return super.aB(preference);
        }
        return true;
    }

    @Override // defpackage.aen
    public final void ax(Bundle bundle, String str) {
        aA(R.xml.privacy_hub_settings, str);
        for (gfb gfbVar : this.c) {
            if (gfbVar.d()) {
                o(gfbVar.a());
            }
        }
        o(R.xml.privacy_hub_clear_data_settings);
        Preference a = a(N(R.string.pref_learn_more));
        if (a != null) {
            Context u = u();
            lob lobVar = ggg.a;
            String string = u.getString(R.string.privacy_hub_settings_info_learn_more);
            String string2 = u.getString(R.string.privacy_hub_settings_info, string);
            String string3 = u.getString(R.string.privacy_hub_settings_info_learn_more_url_oem);
            TypedArray obtainStyledAttributes = u.obtainStyledAttributes(ggg.b);
            int color = obtainStyledAttributes.getColor(0, -1);
            obtainStyledAttributes.recycle();
            int indexOf = string2.indexOf(string);
            SpannableString spannableString = new SpannableString(string2);
            spannableString.setSpan(new ggf(string3, color), indexOf, string.length() + indexOf, 17);
            a.n(spannableString);
        }
    }

    @Override // defpackage.aen
    public final RecyclerView b(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView b = super.b(layoutInflater, viewGroup, bundle);
        ebu ebuVar = this.d.a;
        if (ebuVar != null && ebuVar.a.h <= 30) {
            b.as(ems.k(b.getContext()));
        }
        return b;
    }
}
