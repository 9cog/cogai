package u;

import android.util.Size;
import java.util.ArrayList;
import java.util.Comparator;
import t.d0;
/* loaded from: classes.dex */
public class r {

    /* renamed from: b  reason: collision with root package name */
    private static final Size f15626b = new Size(320, 240);

    /* renamed from: c  reason: collision with root package name */
    private static final Comparator<Size> f15627c = new androidx.camera.core.impl.utils.d();

    /* renamed from: a  reason: collision with root package name */
    private final d0 f15628a = (d0) t.l.a(d0.class);

    public Size[] a(Size[] sizeArr) {
        if (this.f15628a == null || !d0.a()) {
            return sizeArr;
        }
        ArrayList arrayList = new ArrayList();
        for (Size size : sizeArr) {
            if (f15627c.compare(size, f15626b) >= 0) {
                arrayList.add(size);
            }
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }
}
