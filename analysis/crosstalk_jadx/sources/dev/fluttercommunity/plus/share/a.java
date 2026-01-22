package dev.fluttercommunity.plus.share;

import android.content.Context;
import android.content.Intent;
import f7.k;
import f7.m;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.g;
/* loaded from: classes.dex */
public final class a implements m {

    /* renamed from: h  reason: collision with root package name */
    public static final C0109a f8347h = new C0109a(null);

    /* renamed from: e  reason: collision with root package name */
    private final Context f8348e;

    /* renamed from: f  reason: collision with root package name */
    private k.d f8349f;

    /* renamed from: g  reason: collision with root package name */
    private AtomicBoolean f8350g;

    /* renamed from: dev.fluttercommunity.plus.share.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0109a {
        private C0109a() {
        }

        public /* synthetic */ C0109a(g gVar) {
            this();
        }
    }

    public a(Context context) {
        kotlin.jvm.internal.k.e(context, "context");
        this.f8348e = context;
        this.f8350g = new AtomicBoolean(true);
    }

    private final void b(String str) {
        k.d dVar;
        if (!this.f8350g.compareAndSet(false, true) || (dVar = this.f8349f) == null) {
            return;
        }
        kotlin.jvm.internal.k.b(dVar);
        dVar.success(str);
        this.f8349f = null;
    }

    public final void a() {
        this.f8350g.set(true);
        this.f8349f = null;
    }

    public final void c(k.d callback) {
        k.d dVar;
        kotlin.jvm.internal.k.e(callback, "callback");
        if (!this.f8350g.compareAndSet(true, false) && (dVar = this.f8349f) != null) {
            dVar.success("dev.fluttercommunity.plus/share/unavailable");
        }
        SharePlusPendingIntent.f8345a.b("");
        this.f8350g.set(false);
        this.f8349f = callback;
    }

    public final void d() {
        b("dev.fluttercommunity.plus/share/unavailable");
    }

    @Override // f7.m
    public boolean onActivityResult(int i10, int i11, Intent intent) {
        if (i10 == 22643) {
            b(SharePlusPendingIntent.f8345a.a());
            return true;
        }
        return false;
    }
}
