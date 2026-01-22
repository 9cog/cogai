package m1;

import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.k;
/* loaded from: classes.dex */
public final class f extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Fragment fragment) {
        super(fragment, "Attempting to get target fragment from fragment " + fragment);
        k.e(fragment, "fragment");
    }
}
