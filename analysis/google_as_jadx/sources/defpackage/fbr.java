package defpackage;

import com.google.android.apps.miphone.aiai.people.common.shortcut.Shortcut;
import j$.util.function.Consumer$CC;
import java.util.Map;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: fbr  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class fbr implements Consumer {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ fbr(fce fceVar, Map map, int i) {
        this.c = i;
        this.b = fceVar;
        this.a = map;
    }

    /* JADX WARN: Type inference failed for: r10v13, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.Map, java.lang.Object] */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    Shortcut shortcut = (Shortcut) obj;
                    fcd fcdVar = (fcd) this.b;
                    fcdVar.b = fce.c(fcdVar.b, 0.95f);
                    gbt.c(((ggi) ((fce) this.a).l.f()).b, flu.a, "Promoted priority conversation shortcut, Id: %s, packageName:%s, new score:%.2f", shortcut.getShortcutId(), shortcut.getAppId().a, Float.valueOf(fcdVar.b));
                    return;
                }
                ewq ewqVar = (ewq) obj;
                fcc fccVar = (fcc) this.a.get(fce.f(ewqVar.b));
                if (ewz.c.equals(ewqVar.f)) {
                    this.b.add(ewqVar);
                } else {
                    fccVar.b++;
                }
                fccVar.d.add(ewqVar);
                return;
            }
            fcd fcdVar2 = (fcd) obj;
            fcc fccVar2 = (fcc) this.a.get(fce.f(fcdVar2.a));
            if (fccVar2 != null) {
                Object obj2 = this.b;
                fccVar2.a = fcdVar2.b;
                gbt.c(((ggi) ((fce) obj2).l.f()).b, flu.a, "Direct share component: %s, base score:%.2f", fcdVar2.a.d(), Float.valueOf(fcdVar2.b));
                return;
            }
            return;
        }
        ewi ewiVar = (ewi) obj;
        String f = fce.f(ewiVar);
        ?? r1 = this.a;
        if (!r1.containsKey(f)) {
            ?? r10 = this.b;
            r1.put(f, new fcc());
            r10.add(new ewi(evx.b, ewiVar.b, fce.e(ewiVar), ewiVar.d, null, 0.0f));
        }
        ((fcc) r1.get(f)).c.add(new fcd(ewiVar, 0.0f));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
                return Consumer$CC.$default$andThen(this, consumer);
            }
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public /* synthetic */ fbr(Object obj, Object obj2, int i) {
        this.c = i;
        this.a = obj;
        this.b = obj2;
    }
}
