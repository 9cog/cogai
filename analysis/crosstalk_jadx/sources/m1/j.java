package m1;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.k;
/* loaded from: classes.dex */
public final class j extends h {

    /* renamed from: f  reason: collision with root package name */
    private final Fragment f11670f;

    /* renamed from: g  reason: collision with root package name */
    private final int f11671g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Fragment fragment, Fragment expectedParentFragment, int i10) {
        super(fragment, "Attempting to nest fragment " + fragment + " within the view of parent fragment " + expectedParentFragment + " via container with ID " + i10 + " without using parent's childFragmentManager");
        k.e(fragment, "fragment");
        k.e(expectedParentFragment, "expectedParentFragment");
        this.f11670f = expectedParentFragment;
        this.f11671g = i10;
    }
}
