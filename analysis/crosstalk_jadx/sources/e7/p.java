package e7;

import android.annotation.SuppressLint;
import android.os.Build;
import android.util.DisplayMetrics;
import f7.a;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
/* loaded from: classes.dex */
public class p {

    /* renamed from: b  reason: collision with root package name */
    private static final a f8504b = new a();

    /* renamed from: a  reason: collision with root package name */
    public final f7.a<Object> f8505a;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final ConcurrentLinkedQueue<b> f8506a = new ConcurrentLinkedQueue<>();

        /* renamed from: b  reason: collision with root package name */
        private b f8507b;

        /* renamed from: c  reason: collision with root package name */
        private b f8508c;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: e7.p$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0114a implements a.e {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b f8509a;

            C0114a(b bVar) {
                this.f8509a = bVar;
            }

            @Override // f7.a.e
            public void a(Object obj) {
                a.this.f8506a.remove(this.f8509a);
                if (a.this.f8506a.isEmpty()) {
                    return;
                }
                r6.b.b("SettingsChannel", "The queue becomes empty after removing config generation " + String.valueOf(this.f8509a.f8512a));
            }
        }

        /* loaded from: classes.dex */
        public static class b {

            /* renamed from: c  reason: collision with root package name */
            private static int f8511c = Integer.MIN_VALUE;

            /* renamed from: a  reason: collision with root package name */
            public final int f8512a;

            /* renamed from: b  reason: collision with root package name */
            private final DisplayMetrics f8513b;

            public b(DisplayMetrics displayMetrics) {
                int i10 = f8511c;
                f8511c = i10 + 1;
                this.f8512a = i10;
                this.f8513b = displayMetrics;
            }
        }

        public a.e b(b bVar) {
            this.f8506a.add(bVar);
            b bVar2 = this.f8508c;
            this.f8508c = bVar;
            if (bVar2 == null) {
                return null;
            }
            return new C0114a(bVar2);
        }

        public b c(int i10) {
            b bVar;
            StringBuilder sb;
            String valueOf;
            if (this.f8507b == null) {
                this.f8507b = this.f8506a.poll();
            }
            while (true) {
                bVar = this.f8507b;
                if (bVar == null || bVar.f8512a >= i10) {
                    break;
                }
                this.f8507b = this.f8506a.poll();
            }
            if (bVar == null) {
                sb = new StringBuilder();
                sb.append("Cannot find config with generation: ");
                sb.append(String.valueOf(i10));
                valueOf = ", after exhausting the queue.";
            } else if (bVar.f8512a == i10) {
                return bVar;
            } else {
                sb = new StringBuilder();
                sb.append("Cannot find config with generation: ");
                sb.append(String.valueOf(i10));
                sb.append(", the oldest config is now: ");
                valueOf = String.valueOf(this.f8507b.f8512a);
            }
            sb.append(valueOf);
            r6.b.b("SettingsChannel", sb.toString());
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final f7.a<Object> f8514a;

        /* renamed from: b  reason: collision with root package name */
        private Map<String, Object> f8515b = new HashMap();

        /* renamed from: c  reason: collision with root package name */
        private DisplayMetrics f8516c;

        b(f7.a<Object> aVar) {
            this.f8514a = aVar;
        }

        public void a() {
            r6.b.f("SettingsChannel", "Sending message: \ntextScaleFactor: " + this.f8515b.get("textScaleFactor") + "\nalwaysUse24HourFormat: " + this.f8515b.get("alwaysUse24HourFormat") + "\nplatformBrightness: " + this.f8515b.get("platformBrightness"));
            DisplayMetrics displayMetrics = this.f8516c;
            if (!p.c() || displayMetrics == null) {
                this.f8514a.c(this.f8515b);
                return;
            }
            a.b bVar = new a.b(displayMetrics);
            a.e<Object> b10 = p.f8504b.b(bVar);
            this.f8515b.put("configurationId", Integer.valueOf(bVar.f8512a));
            this.f8514a.d(this.f8515b, b10);
        }

        public b b(boolean z9) {
            this.f8515b.put("brieflyShowPassword", Boolean.valueOf(z9));
            return this;
        }

        public b c(DisplayMetrics displayMetrics) {
            this.f8516c = displayMetrics;
            return this;
        }

        public b d(boolean z9) {
            this.f8515b.put("nativeSpellCheckServiceDefined", Boolean.valueOf(z9));
            return this;
        }

        public b e(c cVar) {
            this.f8515b.put("platformBrightness", cVar.name);
            return this;
        }

        public b f(float f10) {
            this.f8515b.put("textScaleFactor", Float.valueOf(f10));
            return this;
        }

        public b g(boolean z9) {
            this.f8515b.put("alwaysUse24HourFormat", Boolean.valueOf(z9));
            return this;
        }
    }

    /* loaded from: classes.dex */
    public enum c {
        light("light"),
        dark("dark");
        
        public String name;

        c(String str) {
            this.name = str;
        }
    }

    public p(t6.a aVar) {
        this.f8505a = new f7.a<>(aVar, "flutter/settings", f7.f.f8861a);
    }

    public static DisplayMetrics b(int i10) {
        a.b c10 = f8504b.c(i10);
        if (c10 == null) {
            return null;
        }
        return c10.f8513b;
    }

    @SuppressLint({"AnnotateVersionCheck"})
    public static boolean c() {
        return Build.VERSION.SDK_INT >= 34;
    }

    public b d() {
        return new b(this.f8505a);
    }
}
