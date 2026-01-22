package n6;

import android.app.Activity;
/* loaded from: classes.dex */
public final class z {

    /* renamed from: c  reason: collision with root package name */
    public static final a f12103c = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private f7.p f12104a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f12105b;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(String str, String str2);
    }

    /* loaded from: classes.dex */
    public static final class c implements b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b f12107b;

        c(b bVar) {
            this.f12107b = bVar;
        }

        @Override // n6.z.b
        public void a(String str, String str2) {
            z.this.f12105b = false;
            z.this.f12104a = null;
            this.f12107b.a(str, str2);
        }
    }

    public final f7.p c() {
        return this.f12104a;
    }

    public final int d(Activity activity) {
        kotlin.jvm.internal.k.e(activity, "activity");
        return androidx.core.content.a.a(activity, "android.permission.CAMERA") == 0 ? 1 : 2;
    }

    public final void e(Activity activity, y7.l<? super f7.p, o7.r> addPermissionListener, b callback) {
        kotlin.jvm.internal.k.e(activity, "activity");
        kotlin.jvm.internal.k.e(addPermissionListener, "addPermissionListener");
        kotlin.jvm.internal.k.e(callback, "callback");
        if (this.f12105b) {
            callback.a("CameraPermissionsRequestOngoing", "Another request is ongoing and multiple requests cannot be handled at once.");
        } else if (d(activity) == 1) {
            callback.a(null, null);
        } else {
            if (this.f12104a == null) {
                a0 a0Var = new a0(new c(callback));
                this.f12104a = a0Var;
                addPermissionListener.invoke(a0Var);
            }
            this.f12105b = true;
            androidx.core.app.b.u(activity, new String[]{"android.permission.CAMERA"}, 1926);
        }
    }
}
