package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.g0;
import java.lang.reflect.Constructor;
/* loaded from: classes.dex */
public final class d0 extends g0.d implements g0.b {

    /* renamed from: a  reason: collision with root package name */
    private Application f4594a;

    /* renamed from: b  reason: collision with root package name */
    private final g0.b f4595b;

    /* renamed from: c  reason: collision with root package name */
    private Bundle f4596c;

    /* renamed from: d  reason: collision with root package name */
    private g f4597d;

    /* renamed from: e  reason: collision with root package name */
    private androidx.savedstate.a f4598e;

    @SuppressLint({"LambdaLast"})
    public d0(Application application, v1.d owner, Bundle bundle) {
        kotlin.jvm.internal.k.e(owner, "owner");
        this.f4598e = owner.getSavedStateRegistry();
        this.f4597d = owner.getLifecycle();
        this.f4596c = bundle;
        this.f4594a = application;
        this.f4595b = application != null ? g0.a.f4610e.b(application) : new g0.a();
    }

    @Override // androidx.lifecycle.g0.b
    public <T extends f0> T a(Class<T> modelClass) {
        kotlin.jvm.internal.k.e(modelClass, "modelClass");
        String canonicalName = modelClass.getCanonicalName();
        if (canonicalName != null) {
            return (T) d(canonicalName, modelClass);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.g0.b
    public <T extends f0> T b(Class<T> modelClass, p1.a extras) {
        kotlin.jvm.internal.k.e(modelClass, "modelClass");
        kotlin.jvm.internal.k.e(extras, "extras");
        String str = (String) extras.a(g0.c.f4617c);
        if (str != null) {
            if (extras.a(a0.f4577a) == null || extras.a(a0.f4578b) == null) {
                if (this.f4597d != null) {
                    return (T) d(str, modelClass);
                }
                throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            }
            Application application = (Application) extras.a(g0.a.f4612g);
            boolean isAssignableFrom = a.class.isAssignableFrom(modelClass);
            Constructor c10 = e0.c(modelClass, (!isAssignableFrom || application == null) ? e0.f4600b : e0.f4599a);
            return c10 == null ? (T) this.f4595b.b(modelClass, extras) : (!isAssignableFrom || application == null) ? (T) e0.d(modelClass, c10, a0.a(extras)) : (T) e0.d(modelClass, c10, application, a0.a(extras));
        }
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }

    @Override // androidx.lifecycle.g0.d
    public void c(f0 viewModel) {
        kotlin.jvm.internal.k.e(viewModel, "viewModel");
        if (this.f4597d != null) {
            androidx.savedstate.a aVar = this.f4598e;
            kotlin.jvm.internal.k.b(aVar);
            g gVar = this.f4597d;
            kotlin.jvm.internal.k.b(gVar);
            LegacySavedStateHandleController.a(viewModel, aVar, gVar);
        }
    }

    public final <T extends f0> T d(String key, Class<T> modelClass) {
        T t9;
        Application application;
        kotlin.jvm.internal.k.e(key, "key");
        kotlin.jvm.internal.k.e(modelClass, "modelClass");
        g gVar = this.f4597d;
        if (gVar != null) {
            boolean isAssignableFrom = a.class.isAssignableFrom(modelClass);
            Constructor c10 = e0.c(modelClass, (!isAssignableFrom || this.f4594a == null) ? e0.f4600b : e0.f4599a);
            if (c10 == null) {
                return this.f4594a != null ? (T) this.f4595b.a(modelClass) : (T) g0.c.f4615a.a().a(modelClass);
            }
            androidx.savedstate.a aVar = this.f4598e;
            kotlin.jvm.internal.k.b(aVar);
            SavedStateHandleController b10 = LegacySavedStateHandleController.b(aVar, gVar, key, this.f4596c);
            if (!isAssignableFrom || (application = this.f4594a) == null) {
                t9 = (T) e0.d(modelClass, c10, b10.c());
            } else {
                kotlin.jvm.internal.k.b(application);
                t9 = (T) e0.d(modelClass, c10, application, b10.c());
            }
            t9.e("androidx.lifecycle.savedstate.vm.tag", b10);
            return t9;
        }
        throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
    }
}
