package o3;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
public final class f0 extends c3.a {

    /* renamed from: e  reason: collision with root package name */
    private final int f12279e;

    /* renamed from: f  reason: collision with root package name */
    private final String f12280f;

    /* renamed from: g  reason: collision with root package name */
    private final String f12281g;

    /* renamed from: h  reason: collision with root package name */
    private final String f12282h;

    /* renamed from: i  reason: collision with root package name */
    private final List f12283i;

    /* renamed from: j  reason: collision with root package name */
    private final f0 f12284j;

    /* renamed from: k  reason: collision with root package name */
    public static final r f12278k = new r(null);
    public static final Parcelable.Creator<f0> CREATOR = new y0();

    static {
        Process.myUid();
        Process.myPid();
    }

    public f0(int i10, String packageName, String str, String str2, List list, f0 f0Var) {
        kotlin.jvm.internal.k.e(packageName, "packageName");
        if (f0Var != null && f0Var.b()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f12279e = i10;
        this.f12280f = packageName;
        this.f12281g = str;
        this.f12282h = str2 == null ? f0Var != null ? f0Var.f12282h : null : str2;
        if (list == null) {
            list = f0Var != null ? f0Var.f12283i : null;
            if (list == null) {
                list = v0.y();
                kotlin.jvm.internal.k.d(list, "of(...)");
            }
        }
        kotlin.jvm.internal.k.e(list, "<this>");
        v0 z9 = v0.z(list);
        kotlin.jvm.internal.k.d(z9, "copyOf(...)");
        this.f12283i = z9;
        this.f12284j = f0Var;
    }

    public final boolean b() {
        return this.f12284j != null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f0) {
            f0 f0Var = (f0) obj;
            if (this.f12279e == f0Var.f12279e && kotlin.jvm.internal.k.a(this.f12280f, f0Var.f12280f) && kotlin.jvm.internal.k.a(this.f12281g, f0Var.f12281g) && kotlin.jvm.internal.k.a(this.f12282h, f0Var.f12282h) && kotlin.jvm.internal.k.a(this.f12284j, f0Var.f12284j) && kotlin.jvm.internal.k.a(this.f12283i, f0Var.f12283i)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f12279e), this.f12280f, this.f12281g, this.f12282h, this.f12284j});
    }

    public final String toString() {
        boolean p10;
        int length = this.f12280f.length() + 18;
        String str = this.f12281g;
        StringBuilder sb = new StringBuilder(length + (str != null ? str.length() : 0));
        sb.append(this.f12279e);
        sb.append("/");
        sb.append(this.f12280f);
        String str2 = this.f12281g;
        if (str2 != null) {
            sb.append("[");
            p10 = h8.n.p(str2, this.f12280f, false, 2, null);
            if (p10) {
                sb.append((CharSequence) str2, this.f12280f.length(), str2.length());
            } else {
                sb.append(str2);
            }
            sb.append("]");
        }
        if (this.f12282h != null) {
            sb.append("/");
            String str3 = this.f12282h;
            sb.append(Integer.toHexString(str3 != null ? str3.hashCode() : 0));
        }
        String sb2 = sb.toString();
        kotlin.jvm.internal.k.d(sb2, "toString(...)");
        return sb2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.k.e(dest, "dest");
        int i11 = this.f12279e;
        int a10 = c3.c.a(dest);
        c3.c.i(dest, 1, i11);
        c3.c.n(dest, 3, this.f12280f, false);
        c3.c.n(dest, 4, this.f12281g, false);
        c3.c.n(dest, 6, this.f12282h, false);
        c3.c.m(dest, 7, this.f12284j, i10, false);
        c3.c.r(dest, 8, this.f12283i, false);
        c3.c.b(dest, a10);
    }
}
