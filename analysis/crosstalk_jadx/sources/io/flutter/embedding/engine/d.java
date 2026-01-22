package io.flutter.embedding.engine;

import android.content.Context;
import io.flutter.embedding.engine.a;
import io.flutter.plugin.platform.y;
import java.util.ArrayList;
import java.util.List;
import t6.a;
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    final List<io.flutter.embedding.engine.a> f10008a = new ArrayList();

    /* loaded from: classes.dex */
    class a implements a.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ io.flutter.embedding.engine.a f10009a;

        a(io.flutter.embedding.engine.a aVar) {
            this.f10009a = aVar;
        }

        @Override // io.flutter.embedding.engine.a.b
        public void a() {
            d.this.f10008a.remove(this.f10009a);
        }

        @Override // io.flutter.embedding.engine.a.b
        public void b() {
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private Context f10011a;

        /* renamed from: b  reason: collision with root package name */
        private a.c f10012b;

        /* renamed from: c  reason: collision with root package name */
        private String f10013c;

        /* renamed from: d  reason: collision with root package name */
        private List<String> f10014d;

        /* renamed from: e  reason: collision with root package name */
        private y f10015e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f10016f = true;

        /* renamed from: g  reason: collision with root package name */
        private boolean f10017g = false;

        public b(Context context) {
            this.f10011a = context;
        }

        public boolean a() {
            return this.f10016f;
        }

        public Context b() {
            return this.f10011a;
        }

        public a.c c() {
            return this.f10012b;
        }

        public List<String> d() {
            return this.f10014d;
        }

        public String e() {
            return this.f10013c;
        }

        public y f() {
            return this.f10015e;
        }

        public boolean g() {
            return this.f10017g;
        }

        public b h(boolean z9) {
            this.f10016f = z9;
            return this;
        }

        public b i(a.c cVar) {
            this.f10012b = cVar;
            return this;
        }

        public b j(List<String> list) {
            this.f10014d = list;
            return this;
        }

        public b k(String str) {
            this.f10013c = str;
            return this;
        }

        public b l(boolean z9) {
            this.f10017g = z9;
            return this;
        }
    }

    public d(Context context, String[] strArr) {
        v6.f c10 = r6.a.e().c();
        if (c10.n()) {
            return;
        }
        c10.r(context.getApplicationContext());
        c10.h(context.getApplicationContext(), strArr);
    }

    public io.flutter.embedding.engine.a a(b bVar) {
        io.flutter.embedding.engine.a z9;
        Context b10 = bVar.b();
        a.c c10 = bVar.c();
        String e10 = bVar.e();
        List<String> d10 = bVar.d();
        y f10 = bVar.f();
        if (f10 == null) {
            f10 = new y();
        }
        y yVar = f10;
        boolean a10 = bVar.a();
        boolean g10 = bVar.g();
        a.c a11 = c10 == null ? a.c.a() : c10;
        if (this.f10008a.size() == 0) {
            z9 = b(b10, yVar, a10, g10);
            if (e10 != null) {
                z9.n().c(e10);
            }
            z9.j().k(a11, d10);
        } else {
            z9 = this.f10008a.get(0).z(b10, a11, e10, d10, yVar, a10, g10);
        }
        this.f10008a.add(z9);
        z9.e(new a(z9));
        return z9;
    }

    io.flutter.embedding.engine.a b(Context context, y yVar, boolean z9, boolean z10) {
        return new io.flutter.embedding.engine.a(context, null, null, yVar, null, z9, z10, this);
    }
}
