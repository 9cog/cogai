package z2;

import a3.c0;
import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import b3.e;
import b3.r;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.c;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
import java.util.Collections;
import z2.a;
import z2.a.d;
/* loaded from: classes.dex */
public abstract class e<O extends a.d> {

    /* renamed from: a  reason: collision with root package name */
    private final Context f16772a;

    /* renamed from: b  reason: collision with root package name */
    private final String f16773b;

    /* renamed from: c  reason: collision with root package name */
    private final z2.a f16774c;

    /* renamed from: d  reason: collision with root package name */
    private final a.d f16775d;

    /* renamed from: e  reason: collision with root package name */
    private final a3.b f16776e;

    /* renamed from: f  reason: collision with root package name */
    private final Looper f16777f;

    /* renamed from: g  reason: collision with root package name */
    private final int f16778g;

    /* renamed from: h  reason: collision with root package name */
    private final f f16779h;

    /* renamed from: i  reason: collision with root package name */
    private final a3.j f16780i;

    /* renamed from: j  reason: collision with root package name */
    protected final com.google.android.gms.common.api.internal.b f16781j;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: c  reason: collision with root package name */
        public static final a f16782c = new C0233a().a();

        /* renamed from: a  reason: collision with root package name */
        public final a3.j f16783a;

        /* renamed from: b  reason: collision with root package name */
        public final Looper f16784b;

        /* renamed from: z2.e$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0233a {

            /* renamed from: a  reason: collision with root package name */
            private a3.j f16785a;

            /* renamed from: b  reason: collision with root package name */
            private Looper f16786b;

            public a a() {
                if (this.f16785a == null) {
                    this.f16785a = new a3.a();
                }
                if (this.f16786b == null) {
                    this.f16786b = Looper.getMainLooper();
                }
                return new a(this.f16785a, this.f16786b);
            }
        }

        private a(a3.j jVar, Account account, Looper looper) {
            this.f16783a = jVar;
            this.f16784b = looper;
        }
    }

    private e(Context context, Activity activity, z2.a aVar, a.d dVar, a aVar2) {
        r.l(context, "Null context is not permitted.");
        r.l(aVar, "Api must not be null.");
        r.l(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context context2 = (Context) r.l(context.getApplicationContext(), "The provided context did not have an application context.");
        this.f16772a = context2;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : m(context);
        this.f16773b = attributionTag;
        this.f16774c = aVar;
        this.f16775d = dVar;
        this.f16777f = aVar2.f16784b;
        a3.b a10 = a3.b.a(aVar, dVar, attributionTag);
        this.f16776e = a10;
        this.f16779h = new a3.o(this);
        com.google.android.gms.common.api.internal.b t9 = com.google.android.gms.common.api.internal.b.t(context2);
        this.f16781j = t9;
        this.f16778g = t9.k();
        this.f16780i = aVar2.f16783a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            com.google.android.gms.common.api.internal.k.u(activity, t9, a10);
        }
        t9.F(this);
    }

    public e(Context context, z2.a<O> aVar, O o10, a aVar2) {
        this(context, null, aVar, o10, aVar2);
    }

    private final w3.l t(int i10, com.google.android.gms.common.api.internal.g gVar) {
        w3.m mVar = new w3.m();
        this.f16781j.B(this, i10, gVar, mVar, this.f16780i);
        return mVar.a();
    }

    protected e.a h() {
        Account b10;
        GoogleSignInAccount a10;
        GoogleSignInAccount a11;
        e.a aVar = new e.a();
        a.d dVar = this.f16775d;
        if (!(dVar instanceof a.d.b) || (a11 = ((a.d.b) dVar).a()) == null) {
            a.d dVar2 = this.f16775d;
            b10 = dVar2 instanceof a.d.InterfaceC0232a ? ((a.d.InterfaceC0232a) dVar2).b() : null;
        } else {
            b10 = a11.b();
        }
        aVar.d(b10);
        a.d dVar3 = this.f16775d;
        aVar.c((!(dVar3 instanceof a.d.b) || (a10 = ((a.d.b) dVar3).a()) == null) ? Collections.emptySet() : a10.s());
        aVar.e(this.f16772a.getClass().getName());
        aVar.b(this.f16772a.getPackageName());
        return aVar;
    }

    @ResultIgnorabilityUnspecified
    public <TResult, A extends a.b> w3.l<TResult> i(com.google.android.gms.common.api.internal.g<A, TResult> gVar) {
        return t(2, gVar);
    }

    @ResultIgnorabilityUnspecified
    public <TResult, A extends a.b> w3.l<TResult> j(com.google.android.gms.common.api.internal.g<A, TResult> gVar) {
        return t(0, gVar);
    }

    @ResultIgnorabilityUnspecified
    public <A extends a.b> w3.l<Void> k(com.google.android.gms.common.api.internal.f<A, ?> fVar) {
        r.k(fVar);
        r.l(fVar.f6381a.b(), "Listener has already been released.");
        r.l(fVar.f6382b.a(), "Listener has already been released.");
        return this.f16781j.v(this, fVar.f6381a, fVar.f6382b, fVar.f6383c);
    }

    @ResultIgnorabilityUnspecified
    public w3.l<Boolean> l(c.a<?> aVar, int i10) {
        r.l(aVar, "Listener key cannot be null.");
        return this.f16781j.w(this, aVar, i10);
    }

    protected String m(Context context) {
        return null;
    }

    public final a3.b<O> n() {
        return this.f16776e;
    }

    protected String o() {
        return this.f16773b;
    }

    public <L> com.google.android.gms.common.api.internal.c<L> p(L l10, String str) {
        return com.google.android.gms.common.api.internal.d.a(l10, this.f16777f, str);
    }

    public final int q() {
        return this.f16778g;
    }

    public final a.f r(Looper looper, com.google.android.gms.common.api.internal.r rVar) {
        a.f b10 = ((a.AbstractC0231a) r.k(this.f16774c.a())).b(this.f16772a, looper, h().a(), this.f16775d, rVar, rVar);
        String o10 = o();
        if (o10 != null && (b10 instanceof b3.c)) {
            ((b3.c) b10).O(o10);
        }
        if (o10 != null && (b10 instanceof a3.g)) {
            ((a3.g) b10).r(o10);
        }
        return b10;
    }

    public final c0 s(Context context, Handler handler) {
        return new c0(context, handler, h().a());
    }
}
