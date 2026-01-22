package m1;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.k;
/* loaded from: classes.dex */
public abstract class h extends RuntimeException {

    /* renamed from: e  reason: collision with root package name */
    private final Fragment f11668e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Fragment fragment, String str) {
        super(str);
        k.e(fragment, "fragment");
        this.f11668e = fragment;
    }

    public final Fragment a() {
        return this.f11668e;
    }
}
