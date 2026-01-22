package m1;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.k;
/* loaded from: classes.dex */
public final class a extends h {

    /* renamed from: f  reason: collision with root package name */
    private final String f11655f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Fragment fragment, String previousFragmentId) {
        super(fragment, "Attempting to reuse fragment " + fragment + " with previous ID " + previousFragmentId);
        k.e(fragment, "fragment");
        k.e(previousFragmentId, "previousFragmentId");
        this.f11655f = previousFragmentId;
    }
}
