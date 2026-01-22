package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: ftl  reason: default package */
/* loaded from: classes.dex */
public final class ftl implements ned {
    public static ekh b(Context context, SharedPreferences sharedPreferences) {
        eki h = eki.h(4, sharedPreferences);
        h.b(context.getString(R.string.setting_overview_enabled), true);
        return h;
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
