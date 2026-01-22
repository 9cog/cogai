package j0;

import android.util.Size;
import androidx.camera.core.impl.n1;
import androidx.camera.core.impl.u2;
import java.util.List;
import java.util.Set;
/* loaded from: classes.dex */
class a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<Size> a(List<Size> list, Size size, Set<u2<?>> set) {
        for (u2<?> u2Var : set) {
            List<Size> list2 = (List) u2Var.d(n1.f2370q, null);
            if (list2 != null) {
                return list2;
            }
        }
        return list;
    }
}
