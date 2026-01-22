package androidx.fragment.app;

import android.view.View;
import androidx.core.app.x1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public final class p0 {

    /* renamed from: a  reason: collision with root package name */
    public static final p0 f4464a;

    /* renamed from: b  reason: collision with root package name */
    public static final r0 f4465b;

    /* renamed from: c  reason: collision with root package name */
    public static final r0 f4466c;

    static {
        p0 p0Var = new p0();
        f4464a = p0Var;
        f4465b = new q0();
        f4466c = p0Var.c();
    }

    private p0() {
    }

    public static final void a(Fragment inFragment, Fragment outFragment, boolean z9, l0.a<String, View> sharedElements, boolean z10) {
        kotlin.jvm.internal.k.e(inFragment, "inFragment");
        kotlin.jvm.internal.k.e(outFragment, "outFragment");
        kotlin.jvm.internal.k.e(sharedElements, "sharedElements");
        x1 T = z9 ? outFragment.T() : inFragment.T();
        if (T != null) {
            ArrayList arrayList = new ArrayList(sharedElements.size());
            for (Map.Entry<String, View> entry : sharedElements.entrySet()) {
                arrayList.add(entry.getValue());
            }
            ArrayList arrayList2 = new ArrayList(sharedElements.size());
            for (Map.Entry<String, View> entry2 : sharedElements.entrySet()) {
                arrayList2.add(entry2.getKey());
            }
            if (z10) {
                T.g(arrayList2, arrayList, null);
            } else {
                T.f(arrayList2, arrayList, null);
            }
        }
    }

    public static final String b(l0.a<String, String> aVar, String value) {
        Object q10;
        kotlin.jvm.internal.k.e(aVar, "<this>");
        kotlin.jvm.internal.k.e(value, "value");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : aVar.entrySet()) {
            if (kotlin.jvm.internal.k.a(entry.getValue(), value)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            arrayList.add((String) entry2.getKey());
        }
        q10 = p7.v.q(arrayList);
        return (String) q10;
    }

    private final r0 c() {
        try {
            kotlin.jvm.internal.k.c(z1.e.class, "null cannot be cast to non-null type java.lang.Class<androidx.fragment.app.FragmentTransitionImpl>");
            return (r0) z1.e.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void d(l0.a<String, String> aVar, l0.a<String, View> namedViews) {
        kotlin.jvm.internal.k.e(aVar, "<this>");
        kotlin.jvm.internal.k.e(namedViews, "namedViews");
        int size = aVar.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            }
            if (!namedViews.containsKey(aVar.m(size))) {
                aVar.k(size);
            }
        }
    }

    public static final void e(List<? extends View> views, int i10) {
        kotlin.jvm.internal.k.e(views, "views");
        for (View view : views) {
            view.setVisibility(i10);
        }
    }
}
