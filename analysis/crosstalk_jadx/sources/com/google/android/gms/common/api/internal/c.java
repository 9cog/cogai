package com.google.android.gms.common.api.internal;

import android.os.Looper;
import java.util.concurrent.Executor;
/* loaded from: classes.dex */
public final class c<L> {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f6368a;

    /* renamed from: b  reason: collision with root package name */
    private volatile Object f6369b;

    /* renamed from: c  reason: collision with root package name */
    private volatile a f6370c;

    /* loaded from: classes.dex */
    public static final class a<L> {

        /* renamed from: a  reason: collision with root package name */
        private final Object f6371a;

        /* renamed from: b  reason: collision with root package name */
        private final String f6372b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(L l10, String str) {
            this.f6371a = l10;
            this.f6372b = str;
        }

        public String a() {
            int identityHashCode = System.identityHashCode(this.f6371a);
            return this.f6372b + "@" + identityHashCode;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                a aVar = (a) obj;
                return this.f6371a == aVar.f6371a && this.f6372b.equals(aVar.f6372b);
            }
            return false;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f6371a) * 31) + this.f6372b.hashCode();
        }
    }

    /* loaded from: classes.dex */
    public interface b<L> {
        void a(L l10);

        void b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Looper looper, L l10, String str) {
        this.f6368a = new i3.a(looper);
        this.f6369b = b3.r.l(l10, "Listener must not be null");
        this.f6370c = new a(l10, b3.r.e(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Executor executor, L l10, String str) {
        this.f6368a = (Executor) b3.r.l(executor, "Executor must not be null");
        this.f6369b = b3.r.l(l10, "Listener must not be null");
        this.f6370c = new a(l10, b3.r.e(str));
    }

    public void a() {
        this.f6369b = null;
        this.f6370c = null;
    }

    public a<L> b() {
        return this.f6370c;
    }

    public void c(final b<? super L> bVar) {
        b3.r.l(bVar, "Notifier must not be null");
        this.f6368a.execute(new Runnable() { // from class: com.google.android.gms.common.api.internal.v
            @Override // java.lang.Runnable
            public final void run() {
                c.this.d(bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d(b bVar) {
        Object obj = this.f6369b;
        if (obj == null) {
            bVar.b();
            return;
        }
        try {
            bVar.a(obj);
        } catch (RuntimeException e10) {
            bVar.b();
            throw e10;
        }
    }
}
