package androidx.camera.camera2.internal;

import android.util.Size;
import androidx.camera.camera2.internal.h0;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class b extends h0.i {

    /* renamed from: a  reason: collision with root package name */
    private final String f1620a;

    /* renamed from: b  reason: collision with root package name */
    private final Class<?> f1621b;

    /* renamed from: c  reason: collision with root package name */
    private final androidx.camera.core.impl.h2 f1622c;

    /* renamed from: d  reason: collision with root package name */
    private final androidx.camera.core.impl.u2<?> f1623d;

    /* renamed from: e  reason: collision with root package name */
    private final Size f1624e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(String str, Class<?> cls, androidx.camera.core.impl.h2 h2Var, androidx.camera.core.impl.u2<?> u2Var, Size size) {
        if (str == null) {
            throw new NullPointerException("Null useCaseId");
        }
        this.f1620a = str;
        if (cls == null) {
            throw new NullPointerException("Null useCaseType");
        }
        this.f1621b = cls;
        if (h2Var == null) {
            throw new NullPointerException("Null sessionConfig");
        }
        this.f1622c = h2Var;
        if (u2Var == null) {
            throw new NullPointerException("Null useCaseConfig");
        }
        this.f1623d = u2Var;
        this.f1624e = size;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.camera2.internal.h0.i
    public androidx.camera.core.impl.h2 c() {
        return this.f1622c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.camera2.internal.h0.i
    public Size d() {
        return this.f1624e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.camera2.internal.h0.i
    public androidx.camera.core.impl.u2<?> e() {
        return this.f1623d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h0.i) {
            h0.i iVar = (h0.i) obj;
            if (this.f1620a.equals(iVar.f()) && this.f1621b.equals(iVar.g()) && this.f1622c.equals(iVar.c()) && this.f1623d.equals(iVar.e())) {
                Size size = this.f1624e;
                Size d10 = iVar.d();
                if (size == null) {
                    if (d10 == null) {
                        return true;
                    }
                } else if (size.equals(d10)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.camera2.internal.h0.i
    public String f() {
        return this.f1620a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.camera.camera2.internal.h0.i
    public Class<?> g() {
        return this.f1621b;
    }

    public int hashCode() {
        int hashCode = (((((((this.f1620a.hashCode() ^ 1000003) * 1000003) ^ this.f1621b.hashCode()) * 1000003) ^ this.f1622c.hashCode()) * 1000003) ^ this.f1623d.hashCode()) * 1000003;
        Size size = this.f1624e;
        return hashCode ^ (size == null ? 0 : size.hashCode());
    }

    public String toString() {
        return "UseCaseInfo{useCaseId=" + this.f1620a + ", useCaseType=" + this.f1621b + ", sessionConfig=" + this.f1622c + ", useCaseConfig=" + this.f1623d + ", surfaceResolution=" + this.f1624e + "}";
    }
}
