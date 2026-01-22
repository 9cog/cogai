package defpackage;

import android.view.textclassifier.TextClassificationSessionId;
import java.util.LinkedHashMap;
/* compiled from: PG */
/* renamed from: god  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class god implements Runnable {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ god(goe goeVar, TextClassificationSessionId textClassificationSessionId, int i) {
        this.c = i;
        this.a = goeVar;
        this.b = textClassificationSessionId;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object C;
        if (this.c != 0) {
            ((goe) this.b).c.b((String) this.a);
            return;
        }
        Object obj = this.b;
        goe goeVar = (goe) this.a;
        nzn nznVar = goeVar.k;
        if (obj != null) {
            synchronized (nznVar.c) {
                ((LinkedHashMap) nznVar.b).keySet().removeAll(nznVar.y((TextClassificationSessionId) obj));
                ((LinkedHashMap) nznVar.a).remove(obj);
            }
        }
        if (obj != null) {
            pz pzVar = goeVar.i;
            synchronized (pzVar.b) {
                C = pzVar.c.C(obj);
                if (C != null) {
                    int i = pzVar.a;
                    pz.e(obj, C);
                    pzVar.a = i - 1;
                }
            }
            if (C != null) {
                pz.d(obj, C);
            }
            goeVar.e.a(((TextClassificationSessionId) obj).toString());
            lgq lgqVar = goeVar.g;
            int size = lgqVar.size();
            for (int i2 = 0; i2 < size; i2++) {
                ((gnx) lgqVar.get(i2)).b();
            }
        }
    }

    public /* synthetic */ god(goe goeVar, String str, int i) {
        this.c = i;
        this.b = goeVar;
        this.a = str;
    }
}
