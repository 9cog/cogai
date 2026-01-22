package n9;

import android.annotation.TargetApi;
import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public class g implements m9.a {

    /* renamed from: a  reason: collision with root package name */
    private final Uri f12182a = Uri.parse("content://com.android.badge/badge");

    @Override // m9.a
    public List<String> a() {
        return Collections.singletonList("com.zui.launcher");
    }

    @Override // m9.a
    @TargetApi(11)
    public void b(Context context, ComponentName componentName, int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt("app_badge_count", i10);
        context.getContentResolver().call(this.f12182a, "setAppBadgeCount", (String) null, bundle);
    }
}
