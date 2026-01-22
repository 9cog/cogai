package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fda  reason: default package */
/* loaded from: classes.dex */
public final class fda implements fal {
    final /* synthetic */ fdb a;

    public fda(fdb fdbVar) {
        this.a = fdbVar;
    }

    @Override // defpackage.fal
    public final void a(String str, int i) {
        ogo.e(str, "packageName");
    }

    @Override // defpackage.fal
    public final void b(String str, int i) {
        ogo.e(str, "packageName");
    }

    @Override // defpackage.fal
    public final void c(String str, int i) {
        ogo.e(str, "packageName");
        fdb fdbVar = this.a;
        Set d = fdbVar.b.d();
        ArrayList<Map.Entry> arrayList = new ArrayList();
        for (Object obj : d) {
            Map.Entry entry = (Map.Entry) obj;
            ogo.b(entry);
            ewt ewtVar = (ewt) entry.getValue();
            if (ogo.i(ewtVar.a.b, str) && ewtVar.a.d == i) {
                arrayList.add(obj);
            }
        }
        for (Map.Entry entry2 : arrayList) {
            fdbVar.b.y(entry2.getKey(), entry2.getValue());
        }
    }

    @Override // defpackage.fal
    public final /* synthetic */ void d(String str, List list, int i) {
        fha.i(str, list);
    }

    @Override // defpackage.fal
    public final void e() {
    }

    @Override // defpackage.fal
    public final void f() {
    }

    @Override // defpackage.fal
    public final /* synthetic */ void g() {
    }

    @Override // defpackage.fal
    public final /* synthetic */ void h() {
    }
}
