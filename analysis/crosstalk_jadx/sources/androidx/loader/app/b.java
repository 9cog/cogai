package androidx.loader.app;

import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.lifecycle.h0;
import androidx.lifecycle.j0;
import androidx.lifecycle.l;
import androidx.lifecycle.r;
import androidx.lifecycle.s;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import l0.h;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class b extends androidx.loader.app.a {

    /* renamed from: c  reason: collision with root package name */
    static boolean f4664c = false;

    /* renamed from: a  reason: collision with root package name */
    private final l f4665a;

    /* renamed from: b  reason: collision with root package name */
    private final C0060b f4666b;

    /* loaded from: classes.dex */
    public static class a<D> extends r<D> {

        /* renamed from: l  reason: collision with root package name */
        private final int f4667l;

        /* renamed from: m  reason: collision with root package name */
        private final Bundle f4668m;

        /* renamed from: n  reason: collision with root package name */
        private l f4669n;

        @Override // androidx.lifecycle.LiveData
        protected void j() {
            if (b.f4664c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            throw null;
        }

        @Override // androidx.lifecycle.LiveData
        protected void k() {
            if (b.f4664c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public void m(s<? super D> sVar) {
            super.m(sVar);
            this.f4669n = null;
        }

        @Override // androidx.lifecycle.r, androidx.lifecycle.LiveData
        public void o(D d10) {
            super.o(d10);
        }

        q1.a<D> p(boolean z9) {
            if (b.f4664c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            throw null;
        }

        public void q(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f4667l);
            printWriter.print(" mArgs=");
            printWriter.println(this.f4668m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println((Object) null);
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("  ");
            throw null;
        }

        void r() {
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f4667l);
            sb.append(" : ");
            w0.b.a(null, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* renamed from: androidx.loader.app.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static class C0060b extends f0 {

        /* renamed from: f  reason: collision with root package name */
        private static final g0.b f4670f = new a();

        /* renamed from: d  reason: collision with root package name */
        private h<a> f4671d = new h<>();

        /* renamed from: e  reason: collision with root package name */
        private boolean f4672e = false;

        /* renamed from: androidx.loader.app.b$b$a */
        /* loaded from: classes.dex */
        static class a implements g0.b {
            a() {
            }

            @Override // androidx.lifecycle.g0.b
            public <T extends f0> T a(Class<T> cls) {
                return new C0060b();
            }

            @Override // androidx.lifecycle.g0.b
            public /* synthetic */ f0 b(Class cls, p1.a aVar) {
                return h0.b(this, cls, aVar);
            }
        }

        C0060b() {
        }

        static C0060b g(j0 j0Var) {
            return (C0060b) new g0(j0Var, f4670f).a(C0060b.class);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.lifecycle.f0
        public void d() {
            super.d();
            int n10 = this.f4671d.n();
            for (int i10 = 0; i10 < n10; i10++) {
                this.f4671d.p(i10).p(true);
            }
            this.f4671d.d();
        }

        public void f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f4671d.n() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i10 = 0; i10 < this.f4671d.n(); i10++) {
                    a p10 = this.f4671d.p(i10);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f4671d.k(i10));
                    printWriter.print(": ");
                    printWriter.println(p10.toString());
                    p10.q(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        void h() {
            int n10 = this.f4671d.n();
            for (int i10 = 0; i10 < n10; i10++) {
                this.f4671d.p(i10).r();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(l lVar, j0 j0Var) {
        this.f4665a = lVar;
        this.f4666b = C0060b.g(j0Var);
    }

    @Override // androidx.loader.app.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f4666b.f(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.a
    public void c() {
        this.f4666b.h();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((int) RecognitionOptions.ITF);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        w0.b.a(this.f4665a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
