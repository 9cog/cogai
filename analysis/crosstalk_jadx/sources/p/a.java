package p;

import android.os.Bundle;
/* loaded from: classes.dex */
public interface a {

    /* renamed from: p.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0188a implements a {
        @Override // p.a
        public Bundle a() {
            Bundle bundle = new Bundle();
            bundle.putInt("androidx.browser.trusted.displaymode.KEY_ID", 0);
            return bundle;
        }
    }

    /* loaded from: classes.dex */
    public static class b implements a {

        /* renamed from: a  reason: collision with root package name */
        private final boolean f12380a;

        /* renamed from: b  reason: collision with root package name */
        private final int f12381b;

        public b(boolean z9, int i10) {
            this.f12380a = z9;
            this.f12381b = i10;
        }

        @Override // p.a
        public Bundle a() {
            Bundle bundle = new Bundle();
            bundle.putInt("androidx.browser.trusted.displaymode.KEY_ID", 1);
            bundle.putBoolean("androidx.browser.trusted.displaymode.KEY_STICKY", this.f12380a);
            bundle.putInt("androidx.browser.trusted.displaymode.KEY_CUTOUT_MODE", this.f12381b);
            return bundle;
        }
    }

    Bundle a();
}
