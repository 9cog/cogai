package androidx.core.app;

import android.content.res.Configuration;
/* loaded from: classes.dex */
public final class t {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f3211a;

    /* renamed from: b  reason: collision with root package name */
    private Configuration f3212b;

    public t(boolean z9) {
        this.f3211a = z9;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t(boolean z9, Configuration newConfig) {
        this(z9);
        kotlin.jvm.internal.k.e(newConfig, "newConfig");
        this.f3212b = newConfig;
    }

    public final boolean a() {
        return this.f3211a;
    }
}
