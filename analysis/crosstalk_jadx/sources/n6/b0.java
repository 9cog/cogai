package n6;

import android.app.Activity;
import io.flutter.view.TextureRegistry;
import x6.a;
/* loaded from: classes.dex */
public final class b0 implements x6.a, y6.a {

    /* renamed from: e  reason: collision with root package name */
    private y6.c f12014e;

    /* renamed from: f  reason: collision with root package name */
    private a.b f12015f;

    /* renamed from: g  reason: collision with root package name */
    private v f12016g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public /* synthetic */ class a extends kotlin.jvm.internal.j implements y7.l<f7.p, o7.r> {
        a(Object obj) {
            super(1, obj, y6.c.class, "addRequestPermissionsResultListener", "addRequestPermissionsResultListener(Lio/flutter/plugin/common/PluginRegistry$RequestPermissionsResultListener;)V", 0);
        }

        public final void d(f7.p p02) {
            kotlin.jvm.internal.k.e(p02, "p0");
            ((y6.c) this.receiver).e(p02);
        }

        @Override // y7.l
        public /* bridge */ /* synthetic */ o7.r invoke(f7.p pVar) {
            d(pVar);
            return o7.r.f12379a;
        }
    }

    @Override // y6.a
    public void onAttachedToActivity(y6.c activityPluginBinding) {
        kotlin.jvm.internal.k.e(activityPluginBinding, "activityPluginBinding");
        a.b bVar = this.f12015f;
        kotlin.jvm.internal.k.b(bVar);
        f7.c b10 = bVar.b();
        kotlin.jvm.internal.k.d(b10, "getBinaryMessenger(...)");
        Activity activity = activityPluginBinding.getActivity();
        kotlin.jvm.internal.k.d(activity, "getActivity(...)");
        d dVar = new d(b10);
        z zVar = new z();
        a aVar = new a(activityPluginBinding);
        a.b bVar2 = this.f12015f;
        kotlin.jvm.internal.k.b(bVar2);
        TextureRegistry e10 = bVar2.e();
        kotlin.jvm.internal.k.d(e10, "getTextureRegistry(...)");
        this.f12016g = new v(activity, dVar, b10, zVar, aVar, e10);
        this.f12014e = activityPluginBinding;
    }

    @Override // x6.a
    public void onAttachedToEngine(a.b binding) {
        kotlin.jvm.internal.k.e(binding, "binding");
        this.f12015f = binding;
    }

    @Override // y6.a
    public void onDetachedFromActivity() {
        v vVar = this.f12016g;
        if (vVar != null) {
            y6.c cVar = this.f12014e;
            kotlin.jvm.internal.k.b(cVar);
            vVar.e(cVar);
        }
        this.f12016g = null;
        this.f12014e = null;
    }

    @Override // y6.a
    public void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // x6.a
    public void onDetachedFromEngine(a.b binding) {
        kotlin.jvm.internal.k.e(binding, "binding");
        this.f12015f = null;
    }

    @Override // y6.a
    public void onReattachedToActivityForConfigChanges(y6.c binding) {
        kotlin.jvm.internal.k.e(binding, "binding");
        onAttachedToActivity(binding);
    }
}
