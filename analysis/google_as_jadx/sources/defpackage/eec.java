package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import com.google.android.as.R;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: eec  reason: default package */
/* loaded from: classes.dex */
public final class eec extends ekv {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eec(Context context, Executor executor) {
        super(context, executor);
        ogo.e(context, "context");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
        if (r0 == r2.e) goto L5;
     */
    @Override // defpackage.ekv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(SharedPreferences sharedPreferences, Resources resources) {
        ogo.e(sharedPreferences, "prefs");
        ogo.e(resources, "res");
        int o = doz.o(sharedPreferences, resources, R.string.setting_log_overlay_option, R.integer.pref_log_overlay_option_default, eed.DISABLED.e);
        eed eedVar = eed.DISABLED;
        if (o != eedVar.e) {
            eed eedVar2 = eed.LOGCAT;
            if (o != eedVar2.e) {
                eedVar2 = eed.TOAST;
                if (o != eedVar2.e) {
                    eedVar2 = eed.OVERLAY;
                }
            }
            eedVar = eedVar2;
        }
        ogo.d(eedVar, "fromValue(...)");
        return new eeb(eedVar, doz.n(sharedPreferences, resources, R.string.setting_log_detailed, R.bool.pref_log_detailed_default, false));
    }

    @Override // defpackage.ekv
    public final /* bridge */ /* synthetic */ Object b(Resources resources) {
        ogo.e(resources, "resources");
        return new eeb(eed.DISABLED, false);
    }
}
