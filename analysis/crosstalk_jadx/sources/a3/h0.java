package a3;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
/* loaded from: classes.dex */
public final class h0 extends Fragment implements f {

    /* renamed from: h  reason: collision with root package name */
    private static final WeakHashMap f74h = new WeakHashMap();

    /* renamed from: e  reason: collision with root package name */
    private final Map f75e = Collections.synchronizedMap(new l0.a());

    /* renamed from: f  reason: collision with root package name */
    private int f76f = 0;

    /* renamed from: g  reason: collision with root package name */
    private Bundle f77g;

    public static h0 c(Activity activity) {
        h0 h0Var;
        WeakHashMap weakHashMap = f74h;
        WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
        if (weakReference == null || (h0Var = (h0) weakReference.get()) == null) {
            try {
                h0 h0Var2 = (h0) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (h0Var2 == null || h0Var2.isRemoving()) {
                    h0Var2 = new h0();
                    activity.getFragmentManager().beginTransaction().add(h0Var2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(h0Var2));
                return h0Var2;
            } catch (ClassCastException e10) {
                throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e10);
            }
        }
        return h0Var;
    }

    @Override // android.app.Fragment
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        for (LifecycleCallback lifecycleCallback : this.f75e.values()) {
            lifecycleCallback.a(str, fileDescriptor, printWriter, strArr);
        }
    }

    @Override // a3.f
    public final void j(String str, LifecycleCallback lifecycleCallback) {
        if (this.f75e.containsKey(str)) {
            throw new IllegalArgumentException("LifecycleCallback with tag " + str + " already added to this fragment.");
        }
        this.f75e.put(str, lifecycleCallback);
        if (this.f76f > 0) {
            new n3.e(Looper.getMainLooper()).post(new g0(this, lifecycleCallback, str));
        }
    }

    @Override // android.app.Fragment
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        for (LifecycleCallback lifecycleCallback : this.f75e.values()) {
            lifecycleCallback.e(i10, i11, intent);
        }
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f76f = 1;
        this.f77g = bundle;
        for (Map.Entry entry : this.f75e.entrySet()) {
            ((LifecycleCallback) entry.getValue()).f(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f76f = 5;
        for (LifecycleCallback lifecycleCallback : this.f75e.values()) {
            lifecycleCallback.g();
        }
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f76f = 3;
        for (LifecycleCallback lifecycleCallback : this.f75e.values()) {
            lifecycleCallback.h();
        }
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.f75e.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((LifecycleCallback) entry.getValue()).i(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f76f = 2;
        for (LifecycleCallback lifecycleCallback : this.f75e.values()) {
            lifecycleCallback.j();
        }
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f76f = 4;
        for (LifecycleCallback lifecycleCallback : this.f75e.values()) {
            lifecycleCallback.k();
        }
    }

    @Override // a3.f
    public final <T extends LifecycleCallback> T q(String str, Class<T> cls) {
        return cls.cast(this.f75e.get(str));
    }

    @Override // a3.f
    public final Activity r() {
        return getActivity();
    }
}
