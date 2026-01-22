package n9;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public class d implements m9.a {

    /* renamed from: a  reason: collision with root package name */
    private int f12181a = -1;

    @TargetApi(11)
    private void c(Context context, int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("app_badge_count", i10);
        context.getContentResolver().call(Uri.parse("content://com.android.badge/badge"), "setAppBadgeCount", (String) null, bundle);
    }

    @Override // m9.a
    public List<String> a() {
        return Collections.singletonList("com.oppo.launcher");
    }

    @Override // m9.a
    public void b(Context context, ComponentName componentName, int i10) {
        if (this.f12181a == i10) {
            return;
        }
        this.f12181a = i10;
        c(context, i10);
    }
}
