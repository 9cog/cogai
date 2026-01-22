package defpackage;

import android.content.Context;
import android.provider.Settings;
/* compiled from: PG */
/* renamed from: fmk  reason: default package */
/* loaded from: classes.dex */
public final class fmk implements fmj {
    private static final lph a = fle.a;
    private final Context b;

    public fmk(Context context) {
        this.b = context;
    }

    @Override // defpackage.fmj
    public final boolean a() {
        try {
            if (Settings.Global.getInt(this.b.getContentResolver(), "multi_cb") != 1) {
                return false;
            }
            return true;
        } catch (Settings.SettingNotFoundException unused) {
            ((lpe) a.l().j("com/google/android/apps/miphone/aiai/logging/impl/GlobalUsageReportingOptedInStateImpl", "isOptedIn", 27, "GlobalUsageReportingOptedInStateImpl.java")).s("Consent value not found");
            return false;
        }
    }
}
