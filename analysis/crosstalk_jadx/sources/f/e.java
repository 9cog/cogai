package f;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.g;
import androidx.lifecycle.j;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: h  reason: collision with root package name */
    private static final b f8568h = new b(null);

    /* renamed from: a  reason: collision with root package name */
    private final Map<Integer, String> f8569a = new LinkedHashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Integer> f8570b = new LinkedHashMap();

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, c> f8571c = new LinkedHashMap();

    /* renamed from: d  reason: collision with root package name */
    private final List<String> f8572d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private final transient Map<String, a<?>> f8573e = new LinkedHashMap();

    /* renamed from: f  reason: collision with root package name */
    private final Map<String, Object> f8574f = new LinkedHashMap();

    /* renamed from: g  reason: collision with root package name */
    private final Bundle f8575g = new Bundle();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a<O> {

        /* renamed from: a  reason: collision with root package name */
        private final f.b<O> f8576a;

        /* renamed from: b  reason: collision with root package name */
        private final g.a<?, O> f8577b;

        public a(f.b<O> callback, g.a<?, O> contract) {
            k.e(callback, "callback");
            k.e(contract, "contract");
            this.f8576a = callback;
            this.f8577b = contract;
        }

        public final f.b<O> a() {
            return this.f8576a;
        }

        public final g.a<?, O> b() {
            return this.f8577b;
        }
    }

    /* loaded from: classes.dex */
    private static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final androidx.lifecycle.g f8578a;

        /* renamed from: b  reason: collision with root package name */
        private final List<j> f8579b;

        public c(androidx.lifecycle.g lifecycle) {
            k.e(lifecycle, "lifecycle");
            this.f8578a = lifecycle;
            this.f8579b = new ArrayList();
        }

        public final void a(j observer) {
            k.e(observer, "observer");
            this.f8578a.a(observer);
            this.f8579b.add(observer);
        }

        public final void b() {
            for (j jVar : this.f8579b) {
                this.f8578a.c(jVar);
            }
            this.f8579b.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class d extends l implements y7.a<Integer> {

        /* renamed from: e  reason: collision with root package name */
        public static final d f8580e = new d();

        d() {
            super(0);
        }

        @Override // y7.a
        /* renamed from: a */
        public final Integer invoke() {
            return Integer.valueOf(c8.c.f5914e.c(2147418112) + 65536);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* renamed from: f.e$e  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0117e<I> extends f.c<I> {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f8582b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ g.a<I, O> f8583c;

        C0117e(String str, g.a<I, O> aVar) {
            this.f8582b = str;
            this.f8583c = aVar;
        }

        @Override // f.c
        public void b(I i10, androidx.core.app.g gVar) {
            Object obj = e.this.f8570b.get(this.f8582b);
            Object obj2 = this.f8583c;
            if (obj != null) {
                int intValue = ((Number) obj).intValue();
                e.this.f8572d.add(this.f8582b);
                try {
                    e.this.i(intValue, this.f8583c, i10, gVar);
                    return;
                } catch (Exception e10) {
                    e.this.f8572d.remove(this.f8582b);
                    throw e10;
                }
            }
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + obj2 + " and input " + i10 + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }

        @Override // f.c
        public void c() {
            e.this.p(this.f8582b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* loaded from: classes.dex */
    public static final class f<I> extends f.c<I> {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f8585b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ g.a<I, O> f8586c;

        f(String str, g.a<I, O> aVar) {
            this.f8585b = str;
            this.f8586c = aVar;
        }

        @Override // f.c
        public void b(I i10, androidx.core.app.g gVar) {
            Object obj = e.this.f8570b.get(this.f8585b);
            Object obj2 = this.f8586c;
            if (obj != null) {
                int intValue = ((Number) obj).intValue();
                e.this.f8572d.add(this.f8585b);
                try {
                    e.this.i(intValue, this.f8586c, i10, gVar);
                    return;
                } catch (Exception e10) {
                    e.this.f8572d.remove(this.f8585b);
                    throw e10;
                }
            }
            throw new IllegalStateException(("Attempting to launch an unregistered ActivityResultLauncher with contract " + obj2 + " and input " + i10 + ". You must ensure the ActivityResultLauncher is registered before calling launch().").toString());
        }

        @Override // f.c
        public void c() {
            e.this.p(this.f8585b);
        }
    }

    private final void d(int i10, String str) {
        this.f8569a.put(Integer.valueOf(i10), str);
        this.f8570b.put(str, Integer.valueOf(i10));
    }

    private final <O> void g(String str, int i10, Intent intent, a<O> aVar) {
        if ((aVar != null ? aVar.a() : null) == null || !this.f8572d.contains(str)) {
            this.f8574f.remove(str);
            this.f8575g.putParcelable(str, new f.a(i10, intent));
            return;
        }
        aVar.a().a(aVar.b().c(i10, intent));
        this.f8572d.remove(str);
    }

    private final int h() {
        g8.c<Number> c10;
        c10 = g8.g.c(d.f8580e);
        for (Number number : c10) {
            if (!this.f8569a.containsKey(Integer.valueOf(number.intValue()))) {
                return number.intValue();
            }
        }
        throw new NoSuchElementException("Sequence contains no element matching the predicate.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(e this$0, String key, f.b callback, g.a contract, androidx.lifecycle.l lVar, g.a event) {
        k.e(this$0, "this$0");
        k.e(key, "$key");
        k.e(callback, "$callback");
        k.e(contract, "$contract");
        k.e(lVar, "<anonymous parameter 0>");
        k.e(event, "event");
        if (g.a.ON_START != event) {
            if (g.a.ON_STOP == event) {
                this$0.f8573e.remove(key);
                return;
            } else if (g.a.ON_DESTROY == event) {
                this$0.p(key);
                return;
            } else {
                return;
            }
        }
        this$0.f8573e.put(key, new a<>(callback, contract));
        if (this$0.f8574f.containsKey(key)) {
            Object obj = this$0.f8574f.get(key);
            this$0.f8574f.remove(key);
            callback.a(obj);
        }
        f.a aVar = (f.a) androidx.core.os.c.a(this$0.f8575g, key, f.a.class);
        if (aVar != null) {
            this$0.f8575g.remove(key);
            callback.a(contract.c(aVar.b(), aVar.a()));
        }
    }

    private final void o(String str) {
        if (this.f8570b.get(str) != null) {
            return;
        }
        d(h(), str);
    }

    public final boolean e(int i10, int i11, Intent intent) {
        String str = this.f8569a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        g(str, i11, intent, this.f8573e.get(str));
        return true;
    }

    public final <O> boolean f(int i10, O o10) {
        String str = this.f8569a.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        a<?> aVar = this.f8573e.get(str);
        if ((aVar != null ? aVar.a() : null) == null) {
            this.f8575g.remove(str);
            this.f8574f.put(str, o10);
            return true;
        }
        f.b<?> a10 = aVar.a();
        k.c(a10, "null cannot be cast to non-null type androidx.activity.result.ActivityResultCallback<O of androidx.activity.result.ActivityResultRegistry.dispatchResult>");
        if (this.f8572d.remove(str)) {
            a10.a(o10);
            return true;
        }
        return true;
    }

    public abstract <I, O> void i(int i10, g.a<I, O> aVar, I i11, androidx.core.app.g gVar);

    public final void j(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        ArrayList<String> stringArrayList2 = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        if (stringArrayList2 != null) {
            this.f8572d.addAll(stringArrayList2);
        }
        Bundle bundle2 = bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
        if (bundle2 != null) {
            this.f8575g.putAll(bundle2);
        }
        int size = stringArrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            String str = stringArrayList.get(i10);
            if (this.f8570b.containsKey(str)) {
                Integer remove = this.f8570b.remove(str);
                if (!this.f8575g.containsKey(str)) {
                    w.a(this.f8569a).remove(remove);
                }
            }
            Integer num = integerArrayList.get(i10);
            k.d(num, "rcs[i]");
            int intValue = num.intValue();
            String str2 = stringArrayList.get(i10);
            k.d(str2, "keys[i]");
            d(intValue, str2);
        }
    }

    public final void k(Bundle outState) {
        k.e(outState, "outState");
        outState.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f8570b.values()));
        outState.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f8570b.keySet()));
        outState.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f8572d));
        outState.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", new Bundle(this.f8575g));
    }

    public final <I, O> f.c<I> l(final String key, androidx.lifecycle.l lifecycleOwner, final g.a<I, O> contract, final f.b<O> callback) {
        k.e(key, "key");
        k.e(lifecycleOwner, "lifecycleOwner");
        k.e(contract, "contract");
        k.e(callback, "callback");
        androidx.lifecycle.g lifecycle = lifecycleOwner.getLifecycle();
        if (!lifecycle.b().i(g.b.STARTED)) {
            o(key);
            c cVar = this.f8571c.get(key);
            if (cVar == null) {
                cVar = new c(lifecycle);
            }
            cVar.a(new j() { // from class: f.d
                @Override // androidx.lifecycle.j
                public final void g(androidx.lifecycle.l lVar, g.a aVar) {
                    e.n(e.this, key, callback, contract, lVar, aVar);
                }
            });
            this.f8571c.put(key, cVar);
            return new C0117e(key, contract);
        }
        throw new IllegalStateException(("LifecycleOwner " + lifecycleOwner + " is attempting to register while current state is " + lifecycle.b() + ". LifecycleOwners must call register before they are STARTED.").toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <I, O> f.c<I> m(String key, g.a<I, O> contract, f.b<O> callback) {
        k.e(key, "key");
        k.e(contract, "contract");
        k.e(callback, "callback");
        o(key);
        this.f8573e.put(key, new a<>(callback, contract));
        if (this.f8574f.containsKey(key)) {
            Object obj = this.f8574f.get(key);
            this.f8574f.remove(key);
            callback.a(obj);
        }
        f.a aVar = (f.a) androidx.core.os.c.a(this.f8575g, key, f.a.class);
        if (aVar != null) {
            this.f8575g.remove(key);
            callback.a(contract.c(aVar.b(), aVar.a()));
        }
        return new f(key, contract);
    }

    public final void p(String key) {
        Integer remove;
        k.e(key, "key");
        if (!this.f8572d.contains(key) && (remove = this.f8570b.remove(key)) != null) {
            this.f8569a.remove(remove);
        }
        this.f8573e.remove(key);
        if (this.f8574f.containsKey(key)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + key + ": " + this.f8574f.get(key));
            this.f8574f.remove(key);
        }
        if (this.f8575g.containsKey(key)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + key + ": " + ((f.a) androidx.core.os.c.a(this.f8575g, key, f.a.class)));
            this.f8575g.remove(key);
        }
        c cVar = this.f8571c.get(key);
        if (cVar != null) {
            cVar.b();
            this.f8571c.remove(key);
        }
    }
}
