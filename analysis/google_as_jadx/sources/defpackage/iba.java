package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: iba  reason: default package */
/* loaded from: classes.dex */
public final class iba {
    public static volatile boolean a = false;
    public final Context b;
    public final iet c;
    public final hzv d;
    public final hzw e;
    public final icb f;
    public final icd g;
    public final hym h;
    public final kzi i;
    public final Executor j;
    public final kzi k;
    public final huz l;
    public final iez m;
    public final izc n;
    public final jzm o;
    public final nzn p;

    public iba(Context context, iet ietVar, icb icbVar, icd icdVar, hzv hzvVar, hzw hzwVar, hym hymVar, jzm jzmVar, izc izcVar, nzn nznVar, kzi kziVar, Executor executor, kzi kziVar2, huz huzVar, iez iezVar) {
        this.b = context;
        this.c = ietVar;
        this.f = icbVar;
        this.g = icdVar;
        this.d = hzvVar;
        this.e = hzwVar;
        this.h = hymVar;
        this.o = jzmVar;
        this.n = izcVar;
        this.p = nznVar;
        this.i = kziVar;
        this.j = executor;
        this.k = kziVar2;
        this.l = huzVar;
        this.m = iezVar;
    }

    public static final man f(hvj hvjVar) {
        long j = hvjVar.s;
        return mai.a;
    }

    public final man a() {
        return knj.D(this.f.b(), new iar(this, 0), this.j);
    }

    public final man b(boolean z, lzc lzcVar) {
        int i = iey.a;
        return knj.D(e(), new iay(this, z, lzcVar, 1), this.j);
    }

    public final man c(final hvs hvsVar, final kzi kziVar, final lzc lzcVar) {
        String str = hvsVar.c;
        String str2 = hvsVar.d;
        int i = iey.a;
        return knj.D(e(), new lzc() { // from class: ias
            @Override // defpackage.lzc
            public final man a(Object obj) {
                Void r3 = (Void) obj;
                return iba.this.d.e(hvsVar, (hvl) kziVar.d(), lzcVar);
            }
        }, this.j);
    }

    public final man d(hvs hvsVar, boolean z) {
        String str = hvsVar.c;
        String str2 = hvsVar.d;
        int i = iey.a;
        return knj.D(e(), new iay(this, hvsVar, z, 0), this.j);
    }

    public final man e() {
        if (a) {
            return mai.a;
        }
        return ihe.d(mai.a).f(new iar(this, 6), this.j).f(new iar(this, 7), this.j).f(new iar(this, 8), this.j).f(new iar(this, 9), this.j).e(new iaq(6), this.j);
    }
}
