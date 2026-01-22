package androidx.core.app;

import android.app.ActivityOptions;
import android.content.Context;
import android.os.Bundle;
/* loaded from: classes.dex */
public class g {

    /* loaded from: classes.dex */
    private static class a extends g {

        /* renamed from: a  reason: collision with root package name */
        private final ActivityOptions f3126a;

        a(ActivityOptions activityOptions) {
            this.f3126a = activityOptions;
        }

        @Override // androidx.core.app.g
        public Bundle b() {
            return this.f3126a.toBundle();
        }
    }

    protected g() {
    }

    public static g a(Context context, int i10, int i11) {
        return new a(ActivityOptions.makeCustomAnimation(context, i10, i11));
    }

    public Bundle b() {
        throw null;
    }
}
