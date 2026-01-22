package z2;

import android.accounts.Account;
import android.content.Context;
import android.os.Looper;
import b3.c;
import b3.r;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import java.util.Set;
import z2.a.d;
import z2.f;
/* loaded from: classes.dex */
public final class a<O extends d> {

    /* renamed from: a  reason: collision with root package name */
    private final AbstractC0231a f16766a;

    /* renamed from: b  reason: collision with root package name */
    private final g f16767b;

    /* renamed from: c  reason: collision with root package name */
    private final String f16768c;

    /* renamed from: z2.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0231a<T extends f, O> extends e<T, O> {
        public T a(Context context, Looper looper, b3.e eVar, O o10, a3.c cVar, a3.h hVar) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }

        @Deprecated
        public T b(Context context, Looper looper, b3.e eVar, O o10, f.a aVar, f.b bVar) {
            return a(context, looper, eVar, o10, aVar, bVar);
        }
    }

    /* loaded from: classes.dex */
    public interface b {
    }

    /* loaded from: classes.dex */
    public static class c<C extends b> {
    }

    /* loaded from: classes.dex */
    public interface d {

        /* renamed from: a  reason: collision with root package name */
        public static final c f16769a = new c(null);

        /* renamed from: z2.a$d$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public interface InterfaceC0232a extends d {
            Account b();
        }

        /* loaded from: classes.dex */
        public interface b extends d {
            GoogleSignInAccount a();
        }

        /* loaded from: classes.dex */
        public static final class c implements d {
            private c() {
            }

            /* synthetic */ c(o oVar) {
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class e<T extends b, O> {
    }

    /* loaded from: classes.dex */
    public interface f extends b {
        Set<Scope> a();

        void b(String str);

        boolean c();

        String d();

        void e();

        boolean g();

        void h(c.e eVar);

        void i(b3.k kVar, Set<Scope> set);

        boolean j();

        int k();

        void l(c.InterfaceC0076c interfaceC0076c);

        y2.c[] m();

        String n();

        boolean o();
    }

    /* loaded from: classes.dex */
    public static final class g<C extends f> extends c<C> {
    }

    public <C extends f> a(String str, AbstractC0231a<C, O> abstractC0231a, g<C> gVar) {
        r.l(abstractC0231a, "Cannot construct an Api with a null ClientBuilder");
        r.l(gVar, "Cannot construct an Api with a null ClientKey");
        this.f16768c = str;
        this.f16766a = abstractC0231a;
        this.f16767b = gVar;
    }

    public final AbstractC0231a a() {
        return this.f16766a;
    }

    public final String b() {
        return this.f16768c;
    }
}
