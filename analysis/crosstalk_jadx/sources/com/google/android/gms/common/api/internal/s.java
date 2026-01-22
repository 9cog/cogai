package com.google.android.gms.common.api.internal;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    private final a3.b f6439a;

    /* renamed from: b  reason: collision with root package name */
    private final y2.c f6440b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ s(a3.b bVar, y2.c cVar, a3.n nVar) {
        this.f6439a = bVar;
        this.f6440b = cVar;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof s)) {
            s sVar = (s) obj;
            if (b3.q.a(this.f6439a, sVar.f6439a) && b3.q.a(this.f6440b, sVar.f6440b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return b3.q.b(this.f6439a, this.f6440b);
    }

    public final String toString() {
        return b3.q.c(this).a("key", this.f6439a).a("feature", this.f6440b).toString();
    }
}
