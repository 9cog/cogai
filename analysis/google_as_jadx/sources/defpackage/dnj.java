package defpackage;

import android.content.SharedPreferences;
import com.google.android.as.R;
import j$.util.Objects;
/* compiled from: PG */
/* renamed from: dnj  reason: default package */
/* loaded from: classes.dex */
final class dnj implements SharedPreferences.OnSharedPreferenceChangeListener {
    public final dnl a;
    final /* synthetic */ dnn b;

    public dnj(dnn dnnVar, dnl dnlVar) {
        this.b = dnnVar;
        this.a = dnlVar;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if (Objects.equals(str, this.a.a.getContext().getString(R.string.captions_settings_ec_effects_switch_key))) {
            dnn dnnVar = this.b;
            dnnVar.i.ifPresent(new dmr(this, 18));
        }
    }
}
