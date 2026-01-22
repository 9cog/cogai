package u;

import android.util.Size;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private final String f15610a;

    public e(String str) {
        this.f15610a = str;
    }

    public List<Size> a(int i10) {
        t.n nVar = (t.n) t.l.a(t.n.class);
        return nVar == null ? new ArrayList() : nVar.a(this.f15610a, i10);
    }
}
