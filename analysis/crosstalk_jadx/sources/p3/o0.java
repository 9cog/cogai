package p3;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
/* loaded from: classes.dex */
public final class o0 {

    /* renamed from: k  reason: collision with root package name */
    private static final q f12551k = q.c("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* renamed from: a  reason: collision with root package name */
    private final String f12552a;

    /* renamed from: b  reason: collision with root package name */
    private final String f12553b;

    /* renamed from: c  reason: collision with root package name */
    private final i0 f12554c;

    /* renamed from: d  reason: collision with root package name */
    private final x5.n f12555d;

    /* renamed from: e  reason: collision with root package name */
    private final w3.l f12556e;

    /* renamed from: f  reason: collision with root package name */
    private final w3.l f12557f;

    /* renamed from: g  reason: collision with root package name */
    private final String f12558g;

    /* renamed from: h  reason: collision with root package name */
    private final int f12559h;

    /* renamed from: i  reason: collision with root package name */
    private final Map f12560i = new HashMap();

    /* renamed from: j  reason: collision with root package name */
    private final Map f12561j = new HashMap();

    public o0(Context context, final x5.n nVar, i0 i0Var, String str) {
        this.f12552a = context.getPackageName();
        this.f12553b = x5.c.a(context);
        this.f12555d = nVar;
        this.f12554c = i0Var;
        y0.a();
        this.f12558g = str;
        this.f12556e = x5.g.a().b(new Callable() { // from class: p3.m0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return o0.this.a();
            }
        });
        x5.g a10 = x5.g.a();
        nVar.getClass();
        this.f12557f = a10.b(new Callable() { // from class: p3.n0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return x5.n.this.a();
            }
        });
        q qVar = f12551k;
        this.f12559h = qVar.containsKey(str) ? DynamiteModule.b(context, (String) qVar.get(str)) : -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ String a() {
        return b3.o.a().b(this.f12558g);
    }
}
