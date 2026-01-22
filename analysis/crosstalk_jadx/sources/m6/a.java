package m6;

import android.os.Build;
import f7.j;
import f7.k;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public final class a implements k.c {

    /* renamed from: e  reason: collision with root package name */
    private final c f11779e;

    /* renamed from: f  reason: collision with root package name */
    private final dev.fluttercommunity.plus.share.a f11780f;

    public a(c share, dev.fluttercommunity.plus.share.a manager) {
        kotlin.jvm.internal.k.e(share, "share");
        kotlin.jvm.internal.k.e(manager, "manager");
        this.f11779e = share;
        this.f11780f = manager;
    }

    private final void a(j jVar) {
        if (!(jVar.f8864b instanceof Map)) {
            throw new IllegalArgumentException("Map arguments expected".toString());
        }
    }

    private final void b(boolean z9, k.d dVar) {
        if (z9) {
            return;
        }
        dVar.success("dev.fluttercommunity.plus/share/unavailable");
    }

    @Override // f7.k.c
    public void onMethodCall(j call, k.d result) {
        kotlin.jvm.internal.k.e(call, "call");
        kotlin.jvm.internal.k.e(result, "result");
        a(call);
        boolean z9 = Build.VERSION.SDK_INT >= 22;
        if (z9) {
            this.f11780f.c(result);
        }
        try {
            String str = call.f8863a;
            if (str != null) {
                int hashCode = str.hashCode();
                if (hashCode != -1811378728) {
                    if (hashCode != -743768819) {
                        if (hashCode == 109400031 && str.equals("share")) {
                            c cVar = this.f11779e;
                            Object a10 = call.a("text");
                            kotlin.jvm.internal.k.c(a10, "null cannot be cast to non-null type kotlin.String");
                            cVar.m((String) a10, (String) call.a("subject"), z9);
                            b(z9, result);
                            return;
                        }
                    } else if (str.equals("shareUri")) {
                        c cVar2 = this.f11779e;
                        Object a11 = call.a("uri");
                        kotlin.jvm.internal.k.c(a11, "null cannot be cast to non-null type kotlin.String");
                        cVar2.m((String) a11, null, z9);
                        b(z9, result);
                        return;
                    }
                } else if (str.equals("shareFiles")) {
                    c cVar3 = this.f11779e;
                    Object a12 = call.a("paths");
                    kotlin.jvm.internal.k.b(a12);
                    cVar3.n((List) a12, (List) call.a("mimeTypes"), (String) call.a("text"), (String) call.a("subject"), z9);
                    b(z9, result);
                    return;
                }
            }
            result.notImplemented();
        } catch (Throwable th) {
            this.f11780f.a();
            result.error("Share failed", th.getMessage(), th);
        }
    }
}
