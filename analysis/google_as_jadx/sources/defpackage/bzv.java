package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import com.google.android.as.R;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: bzv  reason: default package */
/* loaded from: classes.dex */
public final class bzv extends ekv {
    private static final lph a = fly.a;

    public bzv(Context context, Executor executor) {
        super(context, executor);
    }

    @Override // defpackage.ekv
    protected final /* synthetic */ Object a(SharedPreferences sharedPreferences, Resources resources) {
        boolean n = doz.n(sharedPreferences, resources, R.string.setting_autofill_enabled, R.bool.pref_autofill_enabled_default, true);
        boolean n2 = doz.n(sharedPreferences, resources, R.string.setting_autofill_smart_reply_enabled, R.bool.pref_autofill_smart_reply_enabled_default, true);
        gxb gxbVar = new gxb();
        gxbVar.e(n);
        gxbVar.f(n2);
        bzu d = gxbVar.d();
        ((lpe) a.l().j("com/google/android/apps/miphone/aiai/autofill/settings/AutofillSettingsReader", "fromSharedPreferences", 42, "AutofillSettingsReader.java")).v("Prefs: autofill: %s", d);
        return d;
    }

    @Override // defpackage.ekv
    protected final /* synthetic */ Object b(Resources resources) {
        gxb gxbVar = new gxb();
        gxbVar.e(true);
        gxbVar.f(true);
        return gxbVar.d();
    }
}
