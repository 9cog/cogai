package x6;

import android.content.Context;
import f7.c;
import io.flutter.embedding.engine.d;
import io.flutter.plugin.platform.m;
import io.flutter.view.TextureRegistry;
/* loaded from: classes.dex */
public interface a {

    /* renamed from: x6.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0227a {
        String a(String str);
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final Context f16410a;

        /* renamed from: b  reason: collision with root package name */
        private final io.flutter.embedding.engine.a f16411b;

        /* renamed from: c  reason: collision with root package name */
        private final c f16412c;

        /* renamed from: d  reason: collision with root package name */
        private final TextureRegistry f16413d;

        /* renamed from: e  reason: collision with root package name */
        private final m f16414e;

        /* renamed from: f  reason: collision with root package name */
        private final InterfaceC0227a f16415f;

        /* renamed from: g  reason: collision with root package name */
        private final d f16416g;

        public b(Context context, io.flutter.embedding.engine.a aVar, c cVar, TextureRegistry textureRegistry, m mVar, InterfaceC0227a interfaceC0227a, d dVar) {
            this.f16410a = context;
            this.f16411b = aVar;
            this.f16412c = cVar;
            this.f16413d = textureRegistry;
            this.f16414e = mVar;
            this.f16415f = interfaceC0227a;
            this.f16416g = dVar;
        }

        public Context a() {
            return this.f16410a;
        }

        public c b() {
            return this.f16412c;
        }

        public InterfaceC0227a c() {
            return this.f16415f;
        }

        public m d() {
            return this.f16414e;
        }

        public TextureRegistry e() {
            return this.f16413d;
        }
    }

    void onAttachedToEngine(b bVar);

    void onDetachedFromEngine(b bVar);
}
