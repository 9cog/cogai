package r1;

import android.text.TextUtils;
/* loaded from: classes.dex */
class d implements b {

    /* renamed from: a  reason: collision with root package name */
    private String f14105a;

    /* renamed from: b  reason: collision with root package name */
    private int f14106b;

    /* renamed from: c  reason: collision with root package name */
    private int f14107c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(String str, int i10, int i11) {
        this.f14105a = str;
        this.f14106b = i10;
        this.f14107c = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            return (this.f14106b < 0 || dVar.f14106b < 0) ? TextUtils.equals(this.f14105a, dVar.f14105a) && this.f14107c == dVar.f14107c : TextUtils.equals(this.f14105a, dVar.f14105a) && this.f14106b == dVar.f14106b && this.f14107c == dVar.f14107c;
        }
        return false;
    }

    public int hashCode() {
        return w0.c.b(this.f14105a, Integer.valueOf(this.f14107c));
    }
}
