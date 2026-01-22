package m1;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.k;
/* loaded from: classes.dex */
public final class e extends h {

    /* renamed from: f  reason: collision with root package name */
    private final ViewGroup f11667f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Fragment fragment, ViewGroup viewGroup) {
        super(fragment, "Attempting to use <fragment> tag to add fragment " + fragment + " to container " + viewGroup);
        k.e(fragment, "fragment");
        this.f11667f = viewGroup;
    }
}
