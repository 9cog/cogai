package o3;

import a3.d;
import com.google.android.gms.common.api.Status;
/* loaded from: classes.dex */
final class w extends d.a {

    /* renamed from: f  reason: collision with root package name */
    final /* synthetic */ Object f12327f;

    /* renamed from: g  reason: collision with root package name */
    final /* synthetic */ w3.m f12328g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(Object obj, w3.m mVar) {
        this.f12327f = obj;
        this.f12328g = mVar;
    }

    @Override // a3.d
    public final void X(Status status) {
        a3.k.a(status, this.f12327f, this.f12328g);
    }
}
