package androidx.browser.customtabs;

import android.os.Bundle;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final Integer f1528a;

    /* renamed from: b  reason: collision with root package name */
    public final Integer f1529b;

    /* renamed from: c  reason: collision with root package name */
    public final Integer f1530c;

    /* renamed from: d  reason: collision with root package name */
    public final Integer f1531d;

    /* renamed from: androidx.browser.customtabs.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0016a {

        /* renamed from: a  reason: collision with root package name */
        private Integer f1532a;

        /* renamed from: b  reason: collision with root package name */
        private Integer f1533b;

        /* renamed from: c  reason: collision with root package name */
        private Integer f1534c;

        /* renamed from: d  reason: collision with root package name */
        private Integer f1535d;

        public a a() {
            return new a(this.f1532a, this.f1533b, this.f1534c, this.f1535d);
        }

        public C0016a b(int i10) {
            this.f1534c = Integer.valueOf(i10 | (-16777216));
            return this;
        }

        public C0016a c(int i10) {
            this.f1535d = Integer.valueOf(i10);
            return this;
        }

        public C0016a d(int i10) {
            this.f1533b = Integer.valueOf(i10);
            return this;
        }

        public C0016a e(int i10) {
            this.f1532a = Integer.valueOf(i10 | (-16777216));
            return this;
        }
    }

    a(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f1528a = num;
        this.f1529b = num2;
        this.f1530c = num3;
        this.f1531d = num4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bundle a() {
        Bundle bundle = new Bundle();
        Integer num = this.f1528a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.f1529b;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f1530c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.f1531d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
