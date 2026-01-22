package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import com.google.android.as.R;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: egp  reason: default package */
/* loaded from: classes.dex */
public final class egp extends ekv {
    public static final /* synthetic */ int a = 0;
    private static final lph c = fly.a;

    public egp(Context context, Executor executor) {
        super(context, executor);
    }

    @Override // defpackage.ekv
    public final /* bridge */ /* synthetic */ Object a(SharedPreferences sharedPreferences, Resources resources) {
        ogo.e(sharedPreferences, "prefs");
        ogo.e(resources, "res");
        ego egoVar = new ego(doz.p(sharedPreferences, resources, R.string.setting_min_update_interval_seconds, R.integer.pref_min_update_interval_seconds_default, 21600), doz.p(sharedPreferences, resources, R.string.setting_min_travel_distance_meters, R.integer.pref_min_travel_distance_meters_default, 100000));
        c.l().v("Prefs: location: %s", d());
        return egoVar;
    }

    @Override // defpackage.ekv
    public final /* bridge */ /* synthetic */ Object b(Resources resources) {
        ogo.e(resources, "resources");
        return new ego(null);
    }
}
