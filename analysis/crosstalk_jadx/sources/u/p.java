package u;

import android.util.Size;
import androidx.camera.core.impl.m2;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    private final t.o f15624a;

    public p() {
        this((t.o) t.l.a(t.o.class));
    }

    p(t.o oVar) {
        this.f15624a = oVar;
    }

    public List<Size> a(m2.b bVar, List<Size> list) {
        Size a10;
        t.o oVar = this.f15624a;
        if (oVar == null || (a10 = oVar.a(bVar)) == null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(a10);
        for (Size size : list) {
            if (!size.equals(a10)) {
                arrayList.add(size);
            }
        }
        return arrayList;
    }
}
