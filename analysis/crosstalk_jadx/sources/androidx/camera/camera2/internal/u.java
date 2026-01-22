package androidx.camera.camera2.internal;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public final class u implements androidx.camera.core.impl.d0 {

    /* renamed from: a  reason: collision with root package name */
    private final y.a f2098a;

    /* renamed from: b  reason: collision with root package name */
    private final androidx.camera.core.impl.n0 f2099b;

    /* renamed from: c  reason: collision with root package name */
    private final androidx.camera.core.impl.m0 f2100c;

    /* renamed from: d  reason: collision with root package name */
    private final androidx.camera.camera2.internal.compat.x0 f2101d;

    /* renamed from: e  reason: collision with root package name */
    private final List<String> f2102e;

    /* renamed from: f  reason: collision with root package name */
    private final b2 f2103f;

    /* renamed from: g  reason: collision with root package name */
    private final Map<String, l0> f2104g = new HashMap();

    public u(Context context, androidx.camera.core.impl.n0 n0Var, x.q qVar) {
        this.f2099b = n0Var;
        androidx.camera.camera2.internal.compat.x0 b10 = androidx.camera.camera2.internal.compat.x0.b(context, n0Var.c());
        this.f2101d = b10;
        this.f2103f = b2.c(context);
        this.f2102e = e(n1.b(this, qVar));
        v.a aVar = new v.a(b10);
        this.f2098a = aVar;
        androidx.camera.core.impl.m0 m0Var = new androidx.camera.core.impl.m0(aVar, 1);
        this.f2100c = m0Var;
        aVar.b(m0Var);
    }

    private List<String> e(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str.equals("0") || str.equals("1") || h(str)) {
                arrayList.add(str);
            } else {
                x.r0.a("Camera2CameraFactory", "Camera " + str + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
            }
        }
        return arrayList;
    }

    private boolean h(String str) {
        if ("robolectric".equals(Build.FINGERPRINT)) {
            return true;
        }
        try {
            int[] iArr = (int[]) this.f2101d.c(str).a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i10 : iArr) {
                    if (i10 == 0) {
                        return true;
                    }
                }
            }
            return false;
        } catch (androidx.camera.camera2.internal.compat.j e10) {
            throw new x.q0(p1.a(e10));
        }
    }

    @Override // androidx.camera.core.impl.d0
    public Set<String> a() {
        return new LinkedHashSet(this.f2102e);
    }

    @Override // androidx.camera.core.impl.d0
    public androidx.camera.core.impl.h0 b(String str) {
        if (this.f2102e.contains(str)) {
            return new h0(this.f2101d, str, f(str), this.f2098a, this.f2100c, this.f2099b.b(), this.f2099b.c(), this.f2103f);
        }
        throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
    }

    @Override // androidx.camera.core.impl.d0
    public y.a d() {
        return this.f2098a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l0 f(String str) {
        try {
            l0 l0Var = this.f2104g.get(str);
            if (l0Var == null) {
                l0 l0Var2 = new l0(str, this.f2101d);
                this.f2104g.put(str, l0Var2);
                return l0Var2;
            }
            return l0Var;
        } catch (androidx.camera.camera2.internal.compat.j e10) {
            throw p1.a(e10);
        }
    }

    @Override // androidx.camera.core.impl.d0
    /* renamed from: g */
    public androidx.camera.camera2.internal.compat.x0 c() {
        return this.f2101d;
    }
}
