package m1;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.k;
/* loaded from: classes.dex */
public final class i extends h {

    /* renamed from: f  reason: collision with root package name */
    private final ViewGroup f11669f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Fragment fragment, ViewGroup container) {
        super(fragment, "Attempting to add fragment " + fragment + " to container " + container + " which is not a FragmentContainerView");
        k.e(fragment, "fragment");
        k.e(container, "container");
        this.f11669f = container;
    }
}
