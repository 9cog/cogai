package z2;

import android.text.TextUtils;
import b3.r;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class c extends Exception {

    /* renamed from: e  reason: collision with root package name */
    private final l0.a f16771e;

    public c(l0.a aVar) {
        this.f16771e = aVar;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        boolean z9 = true;
        for (a3.b bVar : this.f16771e.keySet()) {
            y2.a aVar = (y2.a) r.k((y2.a) this.f16771e.get(bVar));
            z9 &= !aVar.f();
            String b10 = bVar.b();
            String valueOf = String.valueOf(aVar);
            arrayList.add(b10 + ": " + valueOf);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(z9 ? "None of the queried APIs are available. " : "Some of the queried APIs are unavailable. ");
        sb.append(TextUtils.join("; ", arrayList));
        return sb.toString();
    }
}
