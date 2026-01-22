package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.savedstate.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class z {

    /* renamed from: f  reason: collision with root package name */
    public static final a f4657f = new a(null);

    /* renamed from: g  reason: collision with root package name */
    private static final Class<? extends Object>[] f4658g = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Object> f4659a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, a.c> f4660b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, Object> f4661c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, l8.j<Object>> f4662d;

    /* renamed from: e  reason: collision with root package name */
    private final a.c f4663e;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final z a(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                if (bundle2 == null) {
                    return new z();
                }
                HashMap hashMap = new HashMap();
                for (String key : bundle2.keySet()) {
                    kotlin.jvm.internal.k.d(key, "key");
                    hashMap.put(key, bundle2.get(key));
                }
                return new z(hashMap);
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
            if ((parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) ? false : true) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int size = parcelableArrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj = parcelableArrayList.get(i10);
                    kotlin.jvm.internal.k.c(obj, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put((String) obj, parcelableArrayList2.get(i10));
                }
                return new z(linkedHashMap);
            }
            throw new IllegalStateException("Invalid bundle passed as restored state".toString());
        }

        public final boolean b(Object obj) {
            Class[] clsArr;
            if (obj == null) {
                return true;
            }
            for (Class cls : z.f4658g) {
                kotlin.jvm.internal.k.b(cls);
                if (cls.isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }
    }

    public z() {
        this.f4659a = new LinkedHashMap();
        this.f4660b = new LinkedHashMap();
        this.f4661c = new LinkedHashMap();
        this.f4662d = new LinkedHashMap();
        this.f4663e = new a.c() { // from class: androidx.lifecycle.y
            @Override // androidx.savedstate.a.c
            public final Bundle a() {
                Bundle d10;
                d10 = z.d(z.this);
                return d10;
            }
        };
    }

    public z(Map<String, ? extends Object> initialState) {
        kotlin.jvm.internal.k.e(initialState, "initialState");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f4659a = linkedHashMap;
        this.f4660b = new LinkedHashMap();
        this.f4661c = new LinkedHashMap();
        this.f4662d = new LinkedHashMap();
        this.f4663e = new a.c() { // from class: androidx.lifecycle.y
            @Override // androidx.savedstate.a.c
            public final Bundle a() {
                Bundle d10;
                d10 = z.d(z.this);
                return d10;
            }
        };
        linkedHashMap.putAll(initialState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle d(z this$0) {
        Map l10;
        kotlin.jvm.internal.k.e(this$0, "this$0");
        l10 = p7.e0.l(this$0.f4660b);
        for (Map.Entry entry : l10.entrySet()) {
            this$0.e((String) entry.getKey(), ((a.c) entry.getValue()).a());
        }
        Set<String> keySet = this$0.f4659a.keySet();
        ArrayList arrayList = new ArrayList(keySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : keySet) {
            arrayList.add(str);
            arrayList2.add(this$0.f4659a.get(str));
        }
        return androidx.core.os.d.a(o7.o.a("keys", arrayList), o7.o.a("values", arrayList2));
    }

    public final a.c c() {
        return this.f4663e;
    }

    public final <T> void e(String key, T t9) {
        kotlin.jvm.internal.k.e(key, "key");
        if (!f4657f.b(t9)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Can't put value with type ");
            kotlin.jvm.internal.k.b(t9);
            sb.append(t9.getClass());
            sb.append(" into saved state");
            throw new IllegalArgumentException(sb.toString());
        }
        Object obj = this.f4661c.get(key);
        r rVar = obj instanceof r ? (r) obj : null;
        if (rVar != null) {
            rVar.o(t9);
        } else {
            this.f4659a.put(key, t9);
        }
        l8.j<Object> jVar = this.f4662d.get(key);
        if (jVar == null) {
            return;
        }
        jVar.setValue(t9);
    }
}
