package f2;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.IntentSender;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.pichillilorenzo.flutter_inappwebview_android.R;
import java.security.SecureRandom;
import java.util.Objects;
import t3.g;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class j implements p {

    /* renamed from: a  reason: collision with root package name */
    private final Context f8770a;

    /* renamed from: b  reason: collision with root package name */
    private final t3.e f8771b;

    /* renamed from: c  reason: collision with root package name */
    private final t3.b f8772c;

    /* renamed from: d  reason: collision with root package name */
    private final b0 f8773d;

    /* renamed from: e  reason: collision with root package name */
    private final int f8774e = s();

    /* renamed from: f  reason: collision with root package name */
    private final t f8775f;

    /* renamed from: g  reason: collision with root package name */
    private e2.a f8776g;

    /* renamed from: h  reason: collision with root package name */
    private c0 f8777h;

    /* loaded from: classes.dex */
    class a extends t3.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ t f8778a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f8779b;

        a(t tVar, Context context) {
            this.f8778a = tVar;
            this.f8779b = context;
        }

        @Override // t3.e
        public synchronized void a(LocationAvailability locationAvailability) {
            if (!locationAvailability.b() && !j.this.r(this.f8779b) && j.this.f8776g != null) {
                j.this.f8776g.a(e2.b.locationServicesDisabled);
            }
        }

        @Override // t3.e
        public synchronized void b(LocationResult locationResult) {
            if (j.this.f8777h == null) {
                Log.e("FlutterGeolocator", "LocationCallback was called with empty locationResult or no positionChangedCallback was registered.");
                j.this.f8772c.c(j.this.f8771b);
                if (j.this.f8776g != null) {
                    j.this.f8776g.a(e2.b.errorWhileAcquiringPosition);
                }
                return;
            }
            Location b10 = locationResult.b();
            if (b10 == null) {
                return;
            }
            if (b10.getExtras() == null) {
                b10.setExtras(Bundle.EMPTY);
            }
            if (this.f8778a != null) {
                b10.getExtras().putBoolean("geolocator_use_mslAltitude", this.f8778a.d());
            }
            j.this.f8773d.f(b10);
            j.this.f8777h.a(b10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8781a;

        static {
            int[] iArr = new int[l.values().length];
            f8781a = iArr;
            try {
                iArr[l.lowest.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8781a[l.low.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8781a[l.medium.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public j(Context context, t tVar) {
        this.f8770a = context;
        this.f8772c = t3.f.a(context);
        this.f8775f = tVar;
        this.f8773d = new b0(context, tVar);
        this.f8771b = new a(tVar, context);
    }

    private static LocationRequest o(t tVar) {
        if (Build.VERSION.SDK_INT < 33) {
            return p(tVar);
        }
        LocationRequest.a aVar = new LocationRequest.a(0L);
        if (tVar != null) {
            aVar.j(y(tVar.a()));
            aVar.d(tVar.c());
            aVar.i(tVar.c());
            aVar.h((float) tVar.b());
        }
        return aVar.a();
    }

    private static LocationRequest p(t tVar) {
        LocationRequest b10 = LocationRequest.b();
        if (tVar != null) {
            b10.A(y(tVar.a()));
            b10.z(tVar.c());
            b10.y(tVar.c() / 2);
            b10.B((float) tVar.b());
        }
        return b10;
    }

    private static t3.g q(LocationRequest locationRequest) {
        g.a aVar = new g.a();
        aVar.a(locationRequest);
        return aVar.b();
    }

    private synchronized int s() {
        return new SecureRandom().nextInt(65536);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t(e2.a aVar, Exception exc) {
        Log.e("Geolocator", "Error trying to get last the last known GPS location");
        if (aVar != null) {
            aVar.a(e2.b.errorWhileAcquiringPosition);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void u(u uVar, w3.l lVar) {
        if (!lVar.m()) {
            uVar.a(e2.b.locationServicesDisabled);
        }
        t3.h hVar = (t3.h) lVar.j();
        if (hVar == null) {
            uVar.a(e2.b.locationServicesDisabled);
            return;
        }
        t3.j b10 = hVar.b();
        boolean z9 = true;
        boolean z10 = b10 != null && b10.e();
        boolean z11 = b10 != null && b10.h();
        if (!z10 && !z11) {
            z9 = false;
        }
        uVar.b(z9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(t3.h hVar) {
        x(this.f8775f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(Activity activity, e2.a aVar, Exception exc) {
        if (exc instanceof z2.j) {
            if (activity == null) {
                aVar.a(e2.b.locationServicesDisabled);
                return;
            }
            z2.j jVar = (z2.j) exc;
            if (jVar.b() == 6) {
                try {
                    jVar.c(activity, this.f8774e);
                    return;
                } catch (IntentSender.SendIntentException unused) {
                }
            }
        } else if (((z2.b) exc).b() == 8502) {
            x(this.f8775f);
            return;
        }
        aVar.a(e2.b.locationServicesDisabled);
    }

    @SuppressLint({"MissingPermission"})
    private void x(t tVar) {
        LocationRequest o10 = o(tVar);
        this.f8773d.h();
        this.f8772c.e(o10, this.f8771b, Looper.getMainLooper());
    }

    private static int y(l lVar) {
        int i10 = b.f8781a[lVar.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                return i10 != 3 ? 100 : 102;
            }
            return 104;
        }
        return R.styleable.AppCompatTheme_textAppearanceListItemSmall;
    }

    @Override // f2.p
    @SuppressLint({"MissingPermission"})
    public void a(final Activity activity, c0 c0Var, final e2.a aVar) {
        this.f8777h = c0Var;
        this.f8776g = aVar;
        t3.f.b(this.f8770a).b(q(o(this.f8775f))).g(new w3.h() { // from class: f2.h
            @Override // w3.h
            public final void a(Object obj) {
                j.this.v((t3.h) obj);
            }
        }).e(new w3.g() { // from class: f2.i
            @Override // w3.g
            public final void d(Exception exc) {
                j.this.w(activity, aVar, exc);
            }
        });
    }

    @Override // f2.p
    public boolean b(int i10, int i11) {
        if (i10 == this.f8774e) {
            if (i11 == -1) {
                t tVar = this.f8775f;
                if (tVar == null || this.f8777h == null || this.f8776g == null) {
                    return false;
                }
                x(tVar);
                return true;
            }
            e2.a aVar = this.f8776g;
            if (aVar != null) {
                aVar.a(e2.b.locationServicesDisabled);
            }
        }
        return false;
    }

    @Override // f2.p
    public void c(final u uVar) {
        t3.f.b(this.f8770a).b(new g.a().b()).c(new w3.f() { // from class: f2.e
            @Override // w3.f
            public final void a(w3.l lVar) {
                j.u(u.this, lVar);
            }
        });
    }

    @Override // f2.p
    @SuppressLint({"MissingPermission"})
    public void d(final c0 c0Var, final e2.a aVar) {
        w3.l<Location> g10 = this.f8772c.g();
        Objects.requireNonNull(c0Var);
        g10.g(new w3.h() { // from class: f2.f
            @Override // w3.h
            public final void a(Object obj) {
                c0.this.a((Location) obj);
            }
        }).e(new w3.g() { // from class: f2.g
            @Override // w3.g
            public final void d(Exception exc) {
                j.t(e2.a.this, exc);
            }
        });
    }

    @Override // f2.p
    public void e() {
        this.f8773d.i();
        this.f8772c.c(this.f8771b);
    }

    public /* synthetic */ boolean r(Context context) {
        return o.a(this, context);
    }
}
