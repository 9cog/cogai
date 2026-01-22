package a3;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
/* loaded from: classes.dex */
public final class j0 extends Fragment implements f {

    /* renamed from: k0  reason: collision with root package name */
    private static final WeakHashMap f81k0 = new WeakHashMap();

    /* renamed from: h0  reason: collision with root package name */
    private final Map f82h0 = Collections.synchronizedMap(new l0.a());

    /* renamed from: i0  reason: collision with root package name */
    private int f83i0 = 0;

    /* renamed from: j0  reason: collision with root package name */
    private Bundle f84j0;

    public static j0 d2(androidx.fragment.app.s sVar) {
        j0 j0Var;
        WeakHashMap weakHashMap = f81k0;
        WeakReference weakReference = (WeakReference) weakHashMap.get(sVar);
        if (weakReference == null || (j0Var = (j0) weakReference.get()) == null) {
            try {
                j0 j0Var2 = (j0) sVar.getSupportFragmentManager().j0("SupportLifecycleFragmentImpl");
                if (j0Var2 == null || j0Var2.B0()) {
                    j0Var2 = new j0();
                    sVar.getSupportFragmentManager().o().d(j0Var2, "SupportLifecycleFragmentImpl").g();
                }
                weakHashMap.put(sVar, new WeakReference(j0Var2));
                return j0Var2;
            } catch (ClassCastException e10) {
                throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e10);
            }
        }
        return j0Var;
    }

    @Override // androidx.fragment.app.Fragment
    public final void G0(int i10, int i11, Intent intent) {
        super.G0(i10, i11, intent);
        for (LifecycleCallback lifecycleCallback : this.f82h0.values()) {
            lifecycleCallback.e(i10, i11, intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void I(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.I(str, fileDescriptor, printWriter, strArr);
        for (LifecycleCallback lifecycleCallback : this.f82h0.values()) {
            lifecycleCallback.a(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void L0(Bundle bundle) {
        super.L0(bundle);
        this.f83i0 = 1;
        this.f84j0 = bundle;
        for (Map.Entry entry : this.f82h0.entrySet()) {
            ((LifecycleCallback) entry.getValue()).f(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void Q0() {
        super.Q0();
        this.f83i0 = 5;
        for (LifecycleCallback lifecycleCallback : this.f82h0.values()) {
            lifecycleCallback.g();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void g1() {
        super.g1();
        this.f83i0 = 3;
        for (LifecycleCallback lifecycleCallback : this.f82h0.values()) {
            lifecycleCallback.h();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void h1(Bundle bundle) {
        super.h1(bundle);
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.f82h0.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((LifecycleCallback) entry.getValue()).i(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void i1() {
        super.i1();
        this.f83i0 = 2;
        for (LifecycleCallback lifecycleCallback : this.f82h0.values()) {
            lifecycleCallback.j();
        }
    }

    @Override // a3.f
    public final void j(String str, LifecycleCallback lifecycleCallback) {
        if (this.f82h0.containsKey(str)) {
            throw new IllegalArgumentException("LifecycleCallback with tag " + str + " already added to this fragment.");
        }
        this.f82h0.put(str, lifecycleCallback);
        if (this.f83i0 > 0) {
            new n3.e(Looper.getMainLooper()).post(new i0(this, lifecycleCallback, str));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void j1() {
        super.j1();
        this.f83i0 = 4;
        for (LifecycleCallback lifecycleCallback : this.f82h0.values()) {
            lifecycleCallback.k();
        }
    }

    @Override // a3.f
    public final <T extends LifecycleCallback> T q(String str, Class<T> cls) {
        return cls.cast(this.f82h0.get(str));
    }

    @Override // a3.f
    public final /* synthetic */ Activity r() {
        return L();
    }
}
