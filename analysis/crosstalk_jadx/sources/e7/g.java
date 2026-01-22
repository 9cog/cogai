package e7;

import f7.t;
import java.util.Locale;
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private b f8422a;

    /* renamed from: b  reason: collision with root package name */
    private b f8423b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f8424c;

    /* renamed from: d  reason: collision with root package name */
    private final f7.a<String> f8425d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8426a;

        static {
            int[] iArr = new int[b.values().length];
            f8426a = iArr;
            try {
                iArr[b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8426a[b.INACTIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8426a[b.HIDDEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8426a[b.PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8426a[b.DETACHED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public enum b {
        DETACHED,
        RESUMED,
        INACTIVE,
        HIDDEN,
        PAUSED
    }

    public g(f7.a<String> aVar) {
        this.f8422a = null;
        this.f8423b = null;
        this.f8424c = true;
        this.f8425d = aVar;
    }

    public g(t6.a aVar) {
        this(new f7.a(aVar, "flutter/lifecycle", t.f8881b));
    }

    private void g(b bVar, boolean z9) {
        b bVar2 = this.f8422a;
        if (bVar2 == bVar && z9 == this.f8424c) {
            return;
        }
        if (bVar == null && bVar2 == null) {
            this.f8424c = z9;
            return;
        }
        b bVar3 = null;
        int i10 = a.f8426a[bVar.ordinal()];
        if (i10 == 1) {
            bVar3 = z9 ? b.RESUMED : b.INACTIVE;
        } else if (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5) {
            bVar3 = bVar;
        }
        this.f8422a = bVar;
        this.f8424c = z9;
        if (bVar3 == this.f8423b) {
            return;
        }
        String str = "AppLifecycleState." + bVar3.name().toLowerCase(Locale.ROOT);
        r6.b.f("LifecycleChannel", "Sending " + str + " message.");
        this.f8425d.c(str);
        this.f8423b = bVar3;
    }

    public void a() {
        g(this.f8422a, true);
    }

    public void b() {
        g(b.DETACHED, this.f8424c);
    }

    public void c() {
        g(b.INACTIVE, this.f8424c);
    }

    public void d() {
        g(b.PAUSED, this.f8424c);
    }

    public void e() {
        g(b.RESUMED, this.f8424c);
    }

    public void f() {
        g(this.f8422a, false);
    }
}
