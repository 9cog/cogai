package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.WindowManager;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: jzm  reason: default package */
/* loaded from: classes.dex */
public final class jzm {
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public jzm(Context context, hzw hzwVar, icb icbVar, nzn nznVar, iet ietVar, kzi kziVar, Executor executor) {
        this.f = context;
        this.g = hzwVar;
        this.d = icbVar;
        this.b = nznVar;
        this.a = ietVar;
        this.e = kziVar;
        this.c = executor;
    }

    public static final String b(hvs hvsVar) {
        return hvsVar.c + "|" + hvsVar.d;
    }

    public static final Set c(Map map, String str) {
        Set set = (Set) map.get(str);
        if (set == null) {
            map.put(str, new HashSet());
            return (Set) map.get(str);
        }
        return set;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6, types: [lzc, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map, java.lang.Object] */
    public final synchronized kas a(jzk jzkVar) {
        kas kasVar;
        String substring;
        boolean z;
        boolean z2;
        String str;
        ?? r0 = this.a;
        Uri uri = jzkVar.a;
        kasVar = (kas) r0.get(uri);
        boolean z3 = false;
        boolean z4 = true;
        if (kasVar == null) {
            Uri uri2 = jzkVar.a;
            hgz.af(uri2.isHierarchical(), "Uri must be hierarchical: %s", uri2);
            String ax = hgz.ax(uri2.getLastPathSegment());
            int lastIndexOf = ax.lastIndexOf(46);
            if (lastIndexOf == -1) {
                substring = "";
            } else {
                substring = ax.substring(lastIndexOf + 1);
            }
            hgz.af(substring.equals("pb"), "Uri extension must be .pb: %s", uri2);
            if (jzkVar.b != null) {
                z = true;
            } else {
                z = false;
            }
            hgz.ab(z, "Proto schema cannot be null");
            if (jzkVar.c != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            hgz.ab(z2, "Handler cannot be null");
            kau kauVar = (kau) this.e.get("singleproc");
            if (kauVar == 0) {
                z4 = false;
            }
            hgz.af(z4, "No XDataStoreVariantFactory registered for ID %s", "singleproc");
            String ax2 = hgz.ax(jzkVar.a.getLastPathSegment());
            int lastIndexOf2 = ax2.lastIndexOf(46);
            if (lastIndexOf2 != -1) {
                str = ax2.substring(0, lastIndexOf2);
            } else {
                str = ax2;
            }
            man h = lys.h(mgb.I(jzkVar.a), this.d, lzj.a);
            kat b = kauVar.b(jzkVar, str, this.c, (nzn) this.g, jze.a);
            kauVar.a(jze.a);
            kas kasVar2 = new kas(b, h);
            lgq lgqVar = jzkVar.d;
            if (!lgqVar.isEmpty()) {
                kasVar2.c(new jzi(lgqVar, this.c));
            }
            this.a.put(uri, kasVar2);
            this.b.put(uri, jzkVar);
            kasVar = kasVar2;
        } else {
            jzk jzkVar2 = (jzk) this.b.get(uri);
            if (!jzkVar.equals(jzkVar2)) {
                String X = hgz.X("ProtoDataStoreConfig<%s> doesn't match previous call [uri=%s] [%s]", jzkVar.b.getClass().getSimpleName(), jzkVar.a);
                hgz.af(jzkVar.a.equals(jzkVar2.a), X, "uri");
                hgz.af(jzkVar.b.equals(jzkVar2.b), X, "schema");
                hgz.af(jzkVar.c.equals(jzkVar2.c), X, "handler");
                hgz.af(hie.T(jzkVar.d, jzkVar2.d), X, "migrations");
                hgz.af(jzkVar.f.equals(jzkVar2.f), X, "variantConfig");
                if (jzkVar.e == jzkVar2.e) {
                    z3 = true;
                }
                hgz.af(z3, X, "useGeneratedExtensionRegistry");
                hgz.af(true, X, "enableTracing");
                throw new IllegalArgumentException(hgz.X(X, "unknown"));
            }
        }
        return kasVar;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, hdy] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object, hdy] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, hdy] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Map, java.lang.Object] */
    public final void d(String str, oft oftVar) {
        ffe ffeVar = (ffe) this.c.get(str);
        if (ffeVar == null) {
            ffeVar = ((exb) this.f.f()).f;
        }
        if (ewd.h.contains(str) && !((exb) this.f.f()).Q) {
            ffeVar = ((exb) this.f.f()).f;
        }
        fez fezVar = (fez) this.g.get(ffeVar);
        if (fezVar == null) {
            return;
        }
        fezVar.d(str, oftVar);
    }

    public final int e(int i) {
        return (int) TypedValue.applyDimension(1, i, (DisplayMetrics) this.e);
    }

    public final int f() {
        int h = h();
        if (h == -1) {
            return 0;
        }
        return (k() / 2) - (h / 2);
    }

    public final int g() {
        return e(150);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [cji, java.lang.Object] */
    public final int h() {
        int i;
        if (!this.d.G()) {
            i = 55;
        } else {
            float k = k();
            if (k < 412.0f) {
                i = 46;
            } else if (k < 701.0f) {
                i = Math.max((int) ((k / 412.0f) * 46.0f), 75);
            } else if (k < 892.0f) {
                i = Math.max((int) ((k / 701.0f) * 53.0f), 75);
            } else if (k < 1280.0f) {
                i = Math.max((int) ((k / 892.0f) * 64.0f), 75);
            } else {
                i = 75;
            }
        }
        int a = dlv.a((TextView) this.g, i);
        if (a != 0 && a < k()) {
            if (a < dlv.a(new TextView(((TextView) this.g).getContext()), i)) {
                return -2;
            }
            return a;
        }
        return -1;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.WindowManager, java.lang.Object] */
    public final int i() {
        Object obj = this.a;
        Display defaultDisplay = this.f.getDefaultDisplay();
        defaultDisplay.getSize((Point) obj);
        int i = ((Point) this.a).y;
        DisplayCutout cutout = defaultDisplay.getCutout();
        if (cutout != null) {
            return i + cutout.getSafeInsetTop();
        }
        return i;
    }

    public final int j() {
        int i = i();
        int e = e(16);
        return i - (e + e);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [android.view.WindowManager, java.lang.Object] */
    public final int k() {
        this.f.getDefaultDisplay().getSize((Point) this.a);
        return ((Point) this.a).x;
    }

    public final int l(dkb dkbVar) {
        return ftc.I(dkbVar, (TextView) this.g);
    }

    public jzm(WindowManager windowManager, DisplayMetrics displayMetrics, ftc ftcVar, nzn nznVar, TextView textView, cji cjiVar) {
        this.f = windowManager;
        this.e = displayMetrics;
        this.a = new Point();
        this.b = ftcVar;
        this.c = nznVar;
        this.g = textView;
        this.d = cjiVar;
    }

    public jzm(obt obtVar, obt obtVar2, obt obtVar3, obt obtVar4, obt obtVar5, obt obtVar6, obt obtVar7, obt obtVar8) {
        obtVar.getClass();
        this.g = obtVar;
        obtVar2.getClass();
        this.d = obtVar2;
        obtVar3.getClass();
        this.a = obtVar3;
        obtVar4.getClass();
        this.b = obtVar4;
        obtVar5.getClass();
        obtVar6.getClass();
        this.f = obtVar6;
        obtVar7.getClass();
        this.e = obtVar7;
        obtVar8.getClass();
        this.c = obtVar8;
    }

    public jzm(Set set, fjv fjvVar, fjf fjfVar, Map map, hdy hdyVar, fam famVar) {
        ogo.e(set, "modelSet");
        ogo.e(fjvVar, "trainingManager");
        ogo.e(fjfVar, "sharesheetManager");
        ogo.e(hdyVar, "configReader");
        ogo.e(famVar, "onPackageChangedListener");
        this.e = fjvVar;
        this.a = fjfVar;
        this.c = map;
        this.f = hdyVar;
        ArrayList arrayList = new ArrayList(obr.aC(set));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            fez fezVar = (fez) it.next();
            arrayList.add(new ocb(fezVar.a(), fezVar));
        }
        this.g = obr.F(arrayList);
        ArrayList<fff> arrayList2 = new ArrayList();
        for (Object obj : set) {
            if (obj instanceof fff) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(obr.aC(arrayList2));
        for (fff fffVar : arrayList2) {
            arrayList3.add(new ocb(fffVar.a(), fffVar));
        }
        this.d = obr.F(arrayList3);
        ArrayList<ffd> arrayList4 = new ArrayList();
        for (Object obj2 : set) {
            if (obj2 instanceof ffd) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList(obr.aC(arrayList4));
        for (ffd ffdVar : arrayList4) {
            arrayList5.add(new ocb(ffdVar.a(), ffdVar));
        }
        this.b = obr.F(arrayList5);
        famVar.a(new eym(this));
    }

    public jzm(Executor executor, nzn nznVar, kaw kawVar, Map map) {
        this.a = new HashMap();
        this.b = new HashMap();
        hgz.at(executor);
        this.c = executor;
        hgz.at(nznVar);
        this.g = nznVar;
        this.f = kawVar;
        this.e = map;
        hgz.aa(!map.isEmpty());
        this.d = new lzc() { // from class: jzl
            @Override // defpackage.lzc
            public final man a(Object obj) {
                Uri uri = (Uri) obj;
                return mgb.I("");
            }
        };
    }
}
