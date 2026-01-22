package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: jll  reason: default package */
/* loaded from: classes.dex */
public final class jll extends ogp implements oft {
    final /* synthetic */ Object a;
    final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jll(Object obj, Object obj2, int i) {
        super(1);
        this.c = i;
        this.a = obj;
        this.b = obj2;
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        if (this.c != 0) {
            jlg jlgVar = (jlg) obj;
            ogo.e(jlgVar, "allPacks");
            List am = obr.am(jlgVar.b, jlgVar.c);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : am) {
                Object obj3 = this.b;
                if (ogo.i(((jkw) obj2).a, obj3)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList<jkw> arrayList2 = new ArrayList();
            for (Object obj4 : arrayList) {
                if (((jkw) obj4).c()) {
                    arrayList2.add(obj4);
                }
            }
            Object obj5 = this.a;
            ArrayList arrayList3 = new ArrayList(obr.aC(arrayList2));
            for (jkw jkwVar : arrayList2) {
                ((lpe) jlp.a.f()).K("Removing language pack [%s, %d]: %s", jkwVar.a, Integer.valueOf(jkwVar.b), jkwVar);
                arrayList3.add(((jlp) obj5).b.b(jkwVar));
            }
            bdy K = knj.K(arrayList3);
            final Locale locale = (Locale) this.b;
            return K.m(new Callable() { // from class: jlk
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ((lpe) jlp.a.f()).v("All LP removals for locale %s finished. Disk space may remain occupied before MDD has had a chance to purge.", locale.toLanguageTag());
                    return null;
                }
            }, ((jlp) this.a).e);
        }
        Void r8 = (Void) obj;
        Object obj6 = this.b;
        return new ict((bjs) this.a, kzi.g(obj6));
    }
}
