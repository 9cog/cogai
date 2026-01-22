package q3;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class kh implements hh {

    /* renamed from: a  reason: collision with root package name */
    final List f13243a;

    public kh(Context context, jh jhVar) {
        ArrayList arrayList = new ArrayList();
        this.f13243a = arrayList;
        if (jhVar.c()) {
            arrayList.add(new ai(context, jhVar));
        }
    }

    @Override // q3.hh
    public final void a(gh ghVar) {
        for (hh hhVar : this.f13243a) {
            hhVar.a(ghVar);
        }
    }
}
