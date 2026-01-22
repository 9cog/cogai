package io.flutter.plugins.inapppurchase;

import android.content.Context;
import io.flutter.plugins.inapppurchase.e;
import x6.a;
/* loaded from: classes.dex */
public class d implements x6.a, y6.a {

    /* renamed from: e  reason: collision with root package name */
    private g0 f10352e;

    private void a(f7.c cVar, Context context) {
        g0 g0Var = new g0(null, context, new e.d(cVar), new c());
        this.f10352e = g0Var;
        t.p(cVar, g0Var);
    }

    private void b(f7.c cVar) {
        t.p(cVar, null);
        this.f10352e = null;
    }

    @Override // y6.a
    public void onAttachedToActivity(y6.c cVar) {
        cVar.getActivity().getIntent().putExtra("PROXY_PACKAGE", "io.flutter.plugins.inapppurchase");
        this.f10352e.J(cVar.getActivity());
    }

    @Override // x6.a
    public void onAttachedToEngine(a.b bVar) {
        a(bVar.b(), bVar.a());
    }

    @Override // y6.a
    public void onDetachedFromActivity() {
        this.f10352e.J(null);
        this.f10352e.I();
    }

    @Override // y6.a
    public void onDetachedFromActivityForConfigChanges() {
        this.f10352e.J(null);
    }

    @Override // x6.a
    public void onDetachedFromEngine(a.b bVar) {
        b(bVar.b());
    }

    @Override // y6.a
    public void onReattachedToActivityForConfigChanges(y6.c cVar) {
        onAttachedToActivity(cVar);
    }
}
