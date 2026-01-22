package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.lifecycle.g;
import androidx.lifecycle.j;
import androidx.lifecycle.l;
import androidx.savedstate.Recreator;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import v1.d;
@SuppressLint({"RestrictedApi"})
/* loaded from: classes.dex */
public final class a {

    /* renamed from: g  reason: collision with root package name */
    private static final b f5163g = new b(null);

    /* renamed from: b  reason: collision with root package name */
    private boolean f5165b;

    /* renamed from: c  reason: collision with root package name */
    private Bundle f5166c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f5167d;

    /* renamed from: e  reason: collision with root package name */
    private Recreator.b f5168e;

    /* renamed from: a  reason: collision with root package name */
    private final m.b<String, c> f5164a = new m.b<>();

    /* renamed from: f  reason: collision with root package name */
    private boolean f5169f = true;

    /* renamed from: androidx.savedstate.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0067a {
        void a(d dVar);
    }

    /* loaded from: classes.dex */
    private static final class b {
        private b() {
        }

        public /* synthetic */ b(g gVar) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        Bundle a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(a this$0, l lVar, g.a event) {
        boolean z9;
        k.e(this$0, "this$0");
        k.e(lVar, "<anonymous parameter 0>");
        k.e(event, "event");
        if (event == g.a.ON_START) {
            z9 = true;
        } else if (event != g.a.ON_STOP) {
            return;
        } else {
            z9 = false;
        }
        this$0.f5169f = z9;
    }

    public final Bundle b(String key) {
        k.e(key, "key");
        if (this.f5167d) {
            Bundle bundle = this.f5166c;
            if (bundle != null) {
                Bundle bundle2 = bundle != null ? bundle.getBundle(key) : null;
                Bundle bundle3 = this.f5166c;
                if (bundle3 != null) {
                    bundle3.remove(key);
                }
                Bundle bundle4 = this.f5166c;
                boolean z9 = false;
                if (bundle4 != null && !bundle4.isEmpty()) {
                    z9 = true;
                }
                if (!z9) {
                    this.f5166c = null;
                }
                return bundle2;
            }
            return null;
        }
        throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component".toString());
    }

    public final c c(String key) {
        k.e(key, "key");
        Iterator<Map.Entry<String, c>> it = this.f5164a.iterator();
        while (it.hasNext()) {
            Map.Entry<String, c> components = it.next();
            k.d(components, "components");
            c value = components.getValue();
            if (k.a(components.getKey(), key)) {
                return value;
            }
        }
        return null;
    }

    public final void e(androidx.lifecycle.g lifecycle) {
        k.e(lifecycle, "lifecycle");
        if (!(!this.f5165b)) {
            throw new IllegalStateException("SavedStateRegistry was already attached.".toString());
        }
        lifecycle.a(new j() { // from class: v1.b
            @Override // androidx.lifecycle.j
            public final void g(l lVar, g.a aVar) {
                androidx.savedstate.a.d(androidx.savedstate.a.this, lVar, aVar);
            }
        });
        this.f5165b = true;
    }

    public final void f(Bundle bundle) {
        if (!this.f5165b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).".toString());
        }
        if (!(!this.f5167d)) {
            throw new IllegalStateException("SavedStateRegistry was already restored.".toString());
        }
        this.f5166c = bundle != null ? bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key") : null;
        this.f5167d = true;
    }

    public final void g(Bundle outBundle) {
        k.e(outBundle, "outBundle");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f5166c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        m.b<String, c>.d o10 = this.f5164a.o();
        k.d(o10, "this.components.iteratorWithAdditions()");
        while (o10.hasNext()) {
            Map.Entry next = o10.next();
            bundle.putBundle((String) next.getKey(), ((c) next.getValue()).a());
        }
        if (bundle.isEmpty()) {
            return;
        }
        outBundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
    }

    public final void h(String key, c provider) {
        k.e(key, "key");
        k.e(provider, "provider");
        if (!(this.f5164a.v(key, provider) == null)) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered".toString());
        }
    }

    public final void i(Class<? extends InterfaceC0067a> clazz) {
        k.e(clazz, "clazz");
        if (!this.f5169f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState".toString());
        }
        Recreator.b bVar = this.f5168e;
        if (bVar == null) {
            bVar = new Recreator.b(this);
        }
        this.f5168e = bVar;
        try {
            clazz.getDeclaredConstructor(new Class[0]);
            Recreator.b bVar2 = this.f5168e;
            if (bVar2 != null) {
                String name = clazz.getName();
                k.d(name, "clazz.name");
                bVar2.b(name);
            }
        } catch (NoSuchMethodException e10) {
            throw new IllegalArgumentException("Class " + clazz.getSimpleName() + " must have default constructor in order to be automatically recreated", e10);
        }
    }
}
