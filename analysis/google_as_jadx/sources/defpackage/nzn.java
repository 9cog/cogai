package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.graphics.RectF;
import android.location.Location;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.textclassifier.TextClassificationSessionId;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.DesugarArrays;
import j$.util.concurrent.ConcurrentHashMap;
import j$.util.concurrent.ConcurrentMap;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* compiled from: PG */
/* renamed from: nzn  reason: default package */
/* loaded from: classes.dex */
public final class nzn {
    public static nzn d;
    public final Object a;
    public final Object b;
    public final Object c;

    public nzn(Context context, LocationManager locationManager) {
        this.a = new dy();
        this.b = context;
        this.c = locationManager;
    }

    public static final void L(heq heqVar) {
        ogo.e(heqVar, "population");
    }

    public static final void M(heq heqVar) {
        ogo.e(heqVar, "population");
    }

    public static final /* synthetic */ void N(heq heqVar) {
        ogo.e(heqVar, "population");
        L(heqVar);
    }

    public static nzn ac(Class cls) {
        return new apv(cls).d();
    }

    private final Method ae(Class cls) {
        Object obj;
        Method af = af(cls, (String) this.b, (Class[]) this.c);
        if (af != null && (obj = this.a) != null) {
            if (!((Class) obj).isAssignableFrom(af.getReturnType())) {
                return null;
            }
        }
        return af;
    }

    private static Method af(Class cls, String str, Class[] clsArr) {
        if (cls == null) {
            return null;
        }
        try {
            if ((cls.getModifiers() & 1) == 0) {
                return af(cls.getSuperclass(), str, clsArr);
            }
            Method method = cls.getMethod(str, clsArr);
            try {
                if (1 != (method.getModifiers() & 1)) {
                    return null;
                }
            } catch (NoSuchMethodException unused) {
            }
            return method;
        } catch (NoSuchMethodException unused2) {
            return null;
        }
    }

    private static final Uri ag(Uri uri) {
        return uri.buildUpon().fragment(null).build();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.Map, java.lang.Object] */
    private final jyx ah(String str) {
        jyx jyxVar = (jyx) this.c.get(str);
        if (jyxVar != null) {
            return jyxVar;
        }
        throw new jxy(String.format("Requested backend isn't registered: %s", str));
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.Map, java.lang.Object] */
    private final lgq ai(Uri uri) {
        lgq lgqVar;
        int i = lgq.d;
        lgl lglVar = new lgl();
        Pattern pattern = jyf.a;
        lgl lglVar2 = new lgl();
        String encodedFragment = uri.getEncodedFragment();
        if (!TextUtils.isEmpty(encodedFragment) && encodedFragment.startsWith("transform=")) {
            lgqVar = lgq.i(mjx.f("+").d().a(encodedFragment.substring(10)));
        } else {
            lgqVar = lmc.a;
        }
        int size = lgqVar.size();
        for (int i2 = 0; i2 < size; i2++) {
            String str = (String) lgqVar.get(i2);
            Matcher matcher = jyf.a.matcher(str);
            if (matcher.matches()) {
                lglVar2.h(matcher.group(1));
            } else {
                throw new IllegalArgumentException("Invalid fragment spec: ".concat(String.valueOf(str)));
            }
        }
        lgq f = lglVar2.f();
        int i3 = ((lmc) f).c;
        for (int i4 = 0; i4 < i3; i4++) {
            String str2 = (String) f.get(i4);
            hfc hfcVar = (hfc) this.a.get(str2);
            if (hfcVar != null) {
                lglVar.h(hfcVar);
            } else {
                throw new jxy("Requested transform isn't registered: " + str2 + ": " + String.valueOf(uri));
            }
        }
        return lglVar.f().bv();
    }

    private final mby aj(Uri uri) {
        lgq ai = ai(uri);
        nlg nlgVar = new nlg(null);
        nlgVar.c = this;
        nlgVar.e = ah(uri.getScheme());
        nlgVar.d = this.b;
        nlgVar.a = ai;
        nlgVar.f = uri;
        if (!ai.isEmpty()) {
            ArrayList arrayList = new ArrayList(uri.getPathSegments());
            if (!arrayList.isEmpty() && !uri.getPath().endsWith("/")) {
                String str = (String) arrayList.get(arrayList.size() - 1);
                ListIterator listIterator = ai.listIterator(ai.size());
                while (listIterator.hasPrevious()) {
                    hfc hfcVar = (hfc) listIterator.previous();
                }
                arrayList.set(arrayList.size() - 1, str);
                uri = uri.buildUpon().path(TextUtils.join("/", arrayList)).encodedFragment(null).build();
            }
        }
        nlgVar.b = uri;
        return new mby(nlgVar);
    }

    public static boolean e(mer merVar) {
        mpe d2;
        if (merVar.c() || (d2 = merVar.d()) == null || d2.a()) {
            return true;
        }
        return false;
    }

    public final synchronized dyw A(dyt dytVar) {
        return ((dyy) this.b).a(dytVar);
    }

    public final synchronized void B() {
        ((dyy) this.b).b();
        Object obj = this.a;
        if (!((mns) obj).a.isMutable()) {
            ((mns) obj).b = ((mns) obj).l();
        } else {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
    }

    public final void C(String str, String str2) {
        mns createBuilder = fpd.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        fpd fpdVar = (fpd) mnzVar;
        fpdVar.b |= 1;
        fpdVar.c = str;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        Object obj = this.a;
        fpd fpdVar2 = (fpd) createBuilder.b;
        fpdVar2.b |= 2;
        fpdVar2.d = str2;
        mns mnsVar = (mns) obj;
        if (!mnsVar.b.isMutable()) {
            mnsVar.o();
        }
        fph fphVar = (fph) mnsVar.b;
        fpd fpdVar3 = (fpd) createBuilder.m();
        fph fphVar2 = fph.a;
        fpdVar3.getClass();
        fphVar.a();
        fphVar.e.add(fpdVar3);
    }

    public final synchronized void D(dyt dytVar, dyw dywVar) {
        ((dyy) this.b).c(dytVar, dywVar);
    }

    public final void E(String str) {
        mns mnsVar = (mns) this.a;
        mnz mnzVar = mnsVar.b;
        int i = ((fph) mnzVar).c;
        if (!mnzVar.isMutable()) {
            mnsVar.o();
        }
        mnz mnzVar2 = mnsVar.b;
        fph fphVar = (fph) mnzVar2;
        fphVar.c = 1;
        fphVar.b = 1 | fphVar.b;
        if (!mnzVar2.isMutable()) {
            mnsVar.o();
        }
        fph fphVar2 = (fph) mnsVar.b;
        str.getClass();
        fphVar2.b |= 2;
        fphVar2.d = str;
    }

    public final void F(ofi ofiVar) {
        String str = (String) ofiVar.a();
        if (ogy.v(str)) {
            return;
        }
        ((lpf) this.c).l().v("[PecanDumpSys]: %s", str);
        Instant now = Instant.now();
        ogo.d(now, "instant(...)");
        Object obj = this.b;
        fzv fzvVar = new fzv(now, str);
        synchronized (obj) {
            if (((ArrayList) ((out) obj).b).size() < 200) {
                ((ArrayList) ((out) obj).b).add(fzvVar);
            } else {
                ((ArrayList) ((out) obj).b).set(((out) obj).a, fzvVar);
            }
            ((out) obj).a = (((out) obj).a + 1) % 200;
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.Map, java.lang.Object] */
    public final fml G(String str) {
        fml fmlVar;
        synchronized (this.a) {
            fmlVar = (fml) this.b.get(str);
        }
        return fmlVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Map, java.lang.Object] */
    public final void H(String str, PendingIntent pendingIntent) {
        synchronized (this.a) {
            fml fmlVar = (fml) this.c.remove(pendingIntent);
            if (fmlVar != null) {
                this.b.put(str, fmlVar);
            }
        }
    }

    public final synchronized double I(RectF rectF) {
        ((RectF) this.b).set((RectF) this.a);
        if (((RectF) this.b).contains(rectF)) {
            return 1.0d;
        }
        ((RectF) this.b).set(rectF);
        if (((RectF) this.b).intersect((RectF) this.a)) {
            return dor.V((RectF) this.b) / dor.V((RectF) this.a);
        }
        return 0.0d;
    }

    public final boolean J() {
        if ((((foo) this.c).b & 2) != 0 && !((RectF) this.a).isEmpty()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Map, java.lang.Object] */
    public final dsm K(Class cls) {
        Object obj = this.c.get(cls);
        if (obj != null) {
            return ((dqy) obj).a();
        }
        String str = "Provider for DAO " + cls.getName() + " not present.";
        ((lpe) ((lns) this.a).g()).v("%s", str);
        throw new IllegalArgumentException(str);
    }

    public final dkb O() {
        return new dkb(((dkb) this.c).b);
    }

    public final boolean P(dkb dkbVar) {
        if (!((lgq) this.b).isEmpty() && ((dkb) this.a).equals(dkbVar)) {
            return true;
        }
        return false;
    }

    public final boolean Q(dkb dkbVar) {
        if (!((lgq) this.b).isEmpty() && ((dkb) this.c).equals(dkbVar)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.concurrent.ConcurrentMap] */
    public final dhg R(chv chvVar, final ixb ixbVar) {
        return new dhn((dho) ConcurrentMap.EL.computeIfAbsent(this.c, chvVar, new Function() { // from class: dhl
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, maq] */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                chv chvVar2 = chv.AUDIO_SOURCE_MEDIA;
                int ordinal = ((chv) obj).ordinal();
                nzn nznVar = nzn.this;
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        ixb ixbVar2 = ixbVar;
                        return new dhp(new ixf((Context) nznVar.a, ixbVar2, nznVar.b));
                    }
                    throw new IllegalArgumentException("audioSource should be AUDIO_SOURCE_VOICE_CALL or AUDIO_SOURCE_VOIP_CALL");
                }
                return new dhp(new ixc((Context) nznVar.a));
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, okh] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0, types: [hcl, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object S(boq boqVar, bqi bqiVar, long j, oei oeiVar) {
        bzg bzgVar;
        int i;
        man manVar;
        if (oeiVar instanceof bzg) {
            bzgVar = (bzg) oeiVar;
            int i2 = bzgVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bzgVar.b = i2 - Integer.MIN_VALUE;
                Object obj = bzgVar.a;
                oeq oeqVar = oeq.a;
                i = bzgVar.b;
                if (i == 0) {
                    if (i == 1) {
                        obr.k(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    obr.k(obj);
                    final bzi bziVar = new bzi(bqiVar.b(), j);
                    final bqu a = bqu.a(boqVar.a(), -1);
                    Object obj2 = this.a;
                    ?? r0 = this.c;
                    final dyt dytVar = bzi.a;
                    final nzn nznVar = (nzn) obj2;
                    final ?? r8 = ((ndp) nznVar.c).a;
                    if (r8 == 0) {
                        manVar = mgb.I(false);
                    } else {
                        mbc mbcVar = new mbc();
                        final long hashCode = mbcVar.hashCode();
                        Object obj3 = nznVar.b;
                        ogo.e(r0, "scope");
                        hcb hcbVar = (hcb) obj3;
                        hcbVar.f.put(Long.valueOf(hashCode), mbcVar);
                        if (!hcbVar.g.contains(Integer.valueOf(r0.hashCode()))) {
                            hcbVar.g.add(Integer.valueOf(r0.hashCode()));
                            jef jefVar = (jef) hcbVar.e.a();
                            if (jefVar != 0) {
                                jefVar.a(r0, new hca(hcbVar));
                            }
                        }
                        nznVar.a.execute(new Runnable() { // from class: hby
                            @Override // java.lang.Runnable
                            public final void run() {
                                man a2;
                                boolean f = r8.f(a, dytVar, bziVar);
                                mns createBuilder = jdy.a.createBuilder();
                                if (!createBuilder.b.isMutable()) {
                                    createBuilder.o();
                                }
                                long j2 = hashCode;
                                mnz mnzVar = createBuilder.b;
                                jdy jdyVar = (jdy) mnzVar;
                                jdyVar.b |= 1;
                                jdyVar.c = j2;
                                if (!mnzVar.isMutable()) {
                                    createBuilder.o();
                                }
                                nzn nznVar2 = nzn.this;
                                jdy jdyVar2 = (jdy) createBuilder.b;
                                jdyVar2.b |= 2;
                                jdyVar2.d = f;
                                jdy jdyVar3 = (jdy) createBuilder.m();
                                ogo.e(jdyVar3, "response");
                                hcb hcbVar2 = (hcb) nznVar2.b;
                                jea jeaVar = (jea) hcbVar2.d.a();
                                if (jeaVar != null && (a2 = jeaVar.a(hcbVar2.b, jdyVar3)) != null) {
                                    lph lphVar = hcb.a;
                                    ogo.d(lphVar, "logger");
                                    doz.j(lphVar, a2, "StreamProcessorResponse", hcbVar2.c);
                                }
                            }
                        });
                        manVar = mbcVar;
                    }
                    bzgVar.b = 1;
                    obj = kr.w(manVar, bzgVar);
                    if (obj == oeqVar) {
                        return oeqVar;
                    }
                }
                ogo.d(obj, "await(...)");
                return obj;
            }
        }
        bzgVar = new bzg(this, oeiVar);
        Object obj4 = bzgVar.a;
        oeq oeqVar2 = oeq.a;
        i = bzgVar.b;
        if (i == 0) {
        }
        ogo.d(obj4, "await(...)");
        return obj4;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Map, java.lang.Object] */
    public final fnv T() {
        return new fnv((foy) ((mns) this.c).m(), this.b, this.a);
    }

    public final String U() {
        String uuid = ((UUID) this.b).toString();
        ogo.d(uuid, "id.toString()");
        return uuid;
    }

    public final void V(Menu menu, MenuInflater menuInflater) {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((bd) ((pac) it.next()).a).S(menu, menuInflater);
        }
    }

    public final void W(Menu menu) {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            ((bd) ((pac) it.next()).a).U(menu);
        }
    }

    public final boolean X(MenuItem menuItem) {
        Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
        while (it.hasNext()) {
            if (((bd) ((pac) it.next()).a).T(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public final void Y(rj rjVar) {
        ((ArrayList) this.a).clear();
        int size = rjVar.aI.size();
        for (int i = 0; i < size; i++) {
            ri riVar = (ri) rjVar.aI.get(i);
            if (riVar.M() == 3 || riVar.N() == 3) {
                ((ArrayList) this.a).add(riVar);
            }
        }
        rjVar.c();
    }

    public final boolean Z(si siVar, ri riVar, int i) {
        boolean z;
        boolean z2;
        ((rq) this.c).i = riVar.M();
        ((rq) this.c).j = riVar.N();
        ((rq) this.c).a = riVar.j();
        rq rqVar = (rq) this.c;
        rqVar.b = riVar.h();
        rqVar.g = false;
        rqVar.h = i;
        int i2 = rqVar.i;
        int i3 = rqVar.j;
        if (i2 == 3 && riVar.X > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (i3 == 3 && riVar.X > 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && riVar.u[0] == 4) {
            rqVar.i = 1;
        }
        if (z2 && riVar.u[1] == 4) {
            rqVar.j = 1;
        }
        siVar.a(riVar, rqVar);
        riVar.C(((rq) this.c).c);
        riVar.x(((rq) this.c).d);
        rq rqVar2 = (rq) this.c;
        riVar.F = rqVar2.f;
        riVar.u(rqVar2.e);
        rq rqVar3 = (rq) this.c;
        rqVar3.h = 0;
        return rqVar3.g;
    }

    public final Object a(Object obj, Object... objArr) {
        try {
            Method ae = ae(obj.getClass());
            if (ae != null) {
                try {
                    return ae.invoke(obj, objArr);
                } catch (IllegalAccessException e) {
                    AssertionError assertionError = new AssertionError("Unexpectedly could not call: ".concat(ae.toString()));
                    assertionError.initCause(e);
                    throw assertionError;
                }
            }
            Object obj2 = this.b;
            String valueOf = String.valueOf(obj);
            throw new AssertionError("Method " + ((String) obj2) + " not supported for object " + valueOf);
        } catch (InvocationTargetException e2) {
            Throwable targetException = e2.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError2 = new AssertionError("Unexpected exception");
            assertionError2.initCause(targetException);
            throw assertionError2;
        }
    }

    public final void aa(rj rjVar, int i, int i2, int i3) {
        int i4 = rjVar.ac;
        int i5 = rjVar.ad;
        rjVar.B(0);
        rjVar.A(0);
        rjVar.C(i2);
        rjVar.x(i3);
        rjVar.B(i4);
        rjVar.A(i5);
        Object obj = this.b;
        ((rj) obj).b = i;
        ((rp) obj).T();
    }

    public final Location ab(String str) {
        try {
            if (((LocationManager) this.c).isProviderEnabled(str)) {
                return ((LocationManager) this.c).getLastKnownLocation(str);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, lab] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, lab] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, man] */
    public final void ad(bdy bdyVar, pac pacVar, Parcelable parcelable) {
        boolean z;
        boolean z2;
        boolean z3;
        bd bdVar = (bd) this.a.a();
        boolean z4 = false;
        if (!bdVar.Y() && !bdVar.t) {
            z = true;
        } else {
            z = false;
        }
        hgz.an(z, "Called when state-loss is possible.");
        kyb kybVar = (kyb) this.c.a();
        kyb.g();
        qb qbVar = kybVar.a;
        if (qbVar.a) {
            qc.b(qbVar);
        }
        int i = qbVar.d;
        int i2 = 0;
        while (true) {
            if (i2 < i) {
                if (qbVar.c[i2] == pacVar) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        hgz.an(z2, "Callback not registered.");
        int a = kybVar.a.a(i2);
        final kye kyeVar = new kye(a, parcelable, bdyVar.a);
        kyb.g();
        if (qc.a(kybVar.a, a) != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        hgz.an(z3, "Callback not registered.");
        if (kybVar.c != null) {
            z4 = true;
        }
        hgz.an(z4, "Listening outside of callback window.");
        hgz.an(kybVar.g, "Executing tasks from lifecycle methods is disallowed since it can result in unnecessary operations during configuration changes or other lifecycle transitions.");
        hgz.an(!kybVar.i, "Calling listen() from FutureCallbackRegistry callbacks is disallowed because hopping through the UI thread adds extra latency. Chain the new Future to the original Future using Futures.transformAsync instead.");
        kxs kxsVar = kybVar.d;
        kyeVar.c.c(new Runnable() { // from class: kyc
            @Override // java.lang.Runnable
            public final void run() {
                kye.this.a();
            }
        }, lzj.a);
        kybVar.b.add(kyeVar);
        kyeVar.c(kybVar);
        if (!kyeVar.b()) {
            pac pacVar2 = (pac) qc.a(kybVar.a, a);
            kybVar.h(kyeVar);
        }
    }

    public final boolean b(Object obj) {
        if (ae(obj.getClass()) != null) {
            return true;
        }
        return false;
    }

    public final void c(Object obj, Object... objArr) {
        try {
            Method ae = ae(obj.getClass());
            if (ae == null) {
                return;
            }
            try {
                ae.invoke(obj, objArr);
            } catch (IllegalAccessException unused) {
            }
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public final boolean d() {
        boolean z;
        synchronized (this.b) {
            z = !((IdentityHashMap) this.b).isEmpty();
        }
        return z;
    }

    public final IllegalArgumentException f() {
        Object obj = this.c;
        Object obj2 = this.a;
        Object obj3 = this.b;
        String valueOf = String.valueOf(obj3);
        String valueOf2 = String.valueOf(obj2);
        String valueOf3 = String.valueOf(obj3);
        String valueOf4 = String.valueOf(obj);
        return new IllegalArgumentException("Multiple entries with same key: " + valueOf + "=" + valueOf2 + " and " + valueOf3 + "=" + valueOf4);
    }

    public final void g(kbo kboVar, boolean z) {
        mwh mwhVar;
        String ax = hgz.ax(kboVar.f);
        kcj v = kbi.a.c.v((Context) this.b, (String) this.a, kboVar.b, ax);
        mns createBuilder = mwi.a.createBuilder();
        long epochMilli = hnd.K().toEpochMilli() - kboVar.d;
        long seconds = TimeUnit.MILLISECONDS.toSeconds(epochMilli);
        long nanos = TimeUnit.MILLISECONDS.toNanos(epochMilli - (TimeUnit.SECONDS.toMillis(1L) * seconds));
        mns createBuilder2 = mnj.a.createBuilder();
        if (!createBuilder2.b.isMutable()) {
            createBuilder2.o();
        }
        mnz mnzVar = createBuilder2.b;
        ((mnj) mnzVar).b = seconds;
        int i = (int) nanos;
        if (!mnzVar.isMutable()) {
            createBuilder2.o();
        }
        ((mnj) createBuilder2.b).c = i;
        mnj mnjVar = (mnj) createBuilder2.m();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        mwi mwiVar = (mwi) mnzVar2;
        mnjVar.getClass();
        mwiVar.e = mnjVar;
        mwiVar.b |= 1;
        int i2 = kboVar.g;
        int i3 = i2 - 1;
        if (i2 != 0) {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            if (i3 != 5) {
                                Log.e("SurveyAnswerTransmitter", "Invalid survey answer type specified.");
                            } else {
                                mwg mwgVar = mwg.a;
                                if (!createBuilder.b.isMutable()) {
                                    createBuilder.o();
                                }
                                mwi mwiVar2 = (mwi) createBuilder.b;
                                mwgVar.getClass();
                                mwiVar2.d = mwgVar;
                                mwiVar2.c = 6;
                            }
                        } else {
                            mwe mweVar = kboVar.a;
                            if (!mnzVar2.isMutable()) {
                                createBuilder.o();
                            }
                            mwi mwiVar3 = (mwi) createBuilder.b;
                            mweVar.getClass();
                            mwiVar3.d = mweVar;
                            mwiVar3.c = 5;
                        }
                    } else {
                        mns createBuilder3 = mvy.a.createBuilder();
                        boolean z2 = kboVar.e;
                        if (!createBuilder3.b.isMutable()) {
                            createBuilder3.o();
                        }
                        ((mvy) createBuilder3.b).b = z2;
                        mvy mvyVar = (mvy) createBuilder3.m();
                        if (!createBuilder.b.isMutable()) {
                            createBuilder.o();
                        }
                        mwi mwiVar4 = (mwi) createBuilder.b;
                        mvyVar.getClass();
                        mwiVar4.d = mvyVar;
                        mwiVar4.c = 4;
                    }
                } else {
                    mns createBuilder4 = mwf.a.createBuilder();
                    mwr mwrVar = kboVar.c;
                    if (mwrVar != null) {
                        if (!z) {
                            mns builder = mwrVar.toBuilder();
                            if (!builder.b.isMutable()) {
                                builder.o();
                            }
                            mwr mwrVar2 = (mwr) builder.b;
                            mwrVar2.c = null;
                            mwrVar2.b &= -2;
                            mwrVar = (mwr) builder.m();
                        }
                        if (!createBuilder4.b.isMutable()) {
                            createBuilder4.o();
                        }
                        mwf mwfVar = (mwf) createBuilder4.b;
                        mwrVar.getClass();
                        mwfVar.c = mwrVar;
                        mwfVar.b |= 2;
                    }
                    mwf mwfVar2 = (mwf) createBuilder4.m();
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    mwi mwiVar5 = (mwi) createBuilder.b;
                    mwfVar2.getClass();
                    mwiVar5.d = mwfVar2;
                    mwiVar5.c = 3;
                }
            } else {
                Object obj = this.c;
                if (((kbt) kbl.a.e.get(((mxc) obj).b)) == kbt.EMBEDDED) {
                    mns createBuilder5 = mwh.a.createBuilder();
                    if (!createBuilder5.b.isMutable()) {
                        createBuilder5.o();
                    }
                    mwh mwhVar2 = (mwh) createBuilder5.b;
                    mwhVar2.c = a.H(3);
                    mwhVar2.b |= 1;
                    mwhVar = (mwh) createBuilder5.m();
                } else {
                    mwhVar = mwh.a;
                }
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                mwi mwiVar6 = (mwi) createBuilder.b;
                mwhVar.getClass();
                mwiVar6.d = mwhVar;
                mwiVar6.c = 2;
            }
            Object obj2 = this.c;
            long j = kcu.a;
            if (obj2 != null) {
                mxc mxcVar = (mxc) obj2;
                if (!mxcVar.b.isEmpty() && !mxcVar.c.u()) {
                    mns createBuilder6 = mvg.a.createBuilder();
                    Object obj3 = this.c;
                    if (!createBuilder6.b.isMutable()) {
                        createBuilder6.o();
                    }
                    mvg mvgVar = (mvg) createBuilder6.b;
                    obj3.getClass();
                    mvgVar.d = (mxc) obj3;
                    mvgVar.b |= 2;
                    mwi mwiVar7 = (mwi) createBuilder.m();
                    if (!createBuilder6.b.isMutable()) {
                        createBuilder6.o();
                    }
                    mvg mvgVar2 = (mvg) createBuilder6.b;
                    mwiVar7.getClass();
                    mvgVar2.c = mwiVar7;
                    mvgVar2.b |= 1;
                    mvg mvgVar3 = (mvg) createBuilder6.m();
                    kcs kcsVar = new kcs();
                    if (mvgVar3 == null) {
                        Log.e("NetworkCallerHttp", "Survey record event request was null");
                    } else {
                        kbv.a().execute(new kbz(v, mvgVar3, kcsVar, 1));
                    }
                    kboVar.a = mwe.a;
                    kboVar.g = 1;
                    return;
                }
            }
            Log.e("SurveyAnswerTransmitter", "Session is invalid, dropping event.");
            kboVar.a = mwe.a;
            kboVar.g = 1;
            return;
        }
        throw null;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [jyx, java.lang.Object] */
    public final long h(Uri uri) {
        mby aj = aj(uri);
        return aj.e.q((Uri) aj.f);
    }

    public final Iterable i(Uri uri) {
        jyx ah = ah(uri.getScheme());
        lgq<hfc> ai = ai(uri);
        ArrayList arrayList = new ArrayList();
        String encodedFragment = uri.getEncodedFragment();
        for (Uri uri2 : ah.i(ag(uri))) {
            Uri build = uri2.buildUpon().encodedFragment(encodedFragment).build();
            if (!ai.isEmpty()) {
                ArrayList arrayList2 = new ArrayList(build.getPathSegments());
                if (!arrayList2.isEmpty() && !build.getPath().endsWith("/")) {
                    String str = (String) hgz.v(arrayList2);
                    for (hfc hfcVar : ai) {
                    }
                    arrayList2.set(arrayList2.size() - 1, str);
                    build = build.buildUpon().path(TextUtils.join("/", arrayList2)).build();
                }
            }
            arrayList.add(build);
        }
        return arrayList;
    }

    public final Object j(Uri uri, jxh jxhVar) {
        return jxhVar.a(aj(uri));
    }

    public final void k(Uri uri) {
        ah(uri.getScheme()).j(ag(uri));
    }

    public final void l(Uri uri) {
        ah(uri.getScheme()).k(ag(uri));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [jyx, java.lang.Object] */
    public final void m(Uri uri) {
        mby aj = aj(uri);
        aj.e.l((Uri) aj.f);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [jyx, java.lang.Object] */
    public final void n(Uri uri, Uri uri2) {
        mby aj = aj(uri);
        Object obj = aj.e;
        mby aj2 = aj(uri2);
        if (obj == aj2.e) {
            aj.e.m((Uri) aj.f, (Uri) aj2.f);
            return;
        }
        throw new jxy("Cannot rename file across backends");
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [jyx, java.lang.Object] */
    public final boolean o(Uri uri) {
        mby aj = aj(uri);
        return aj.e.g((Uri) aj.f);
    }

    public final boolean p(Uri uri) {
        return ah(uri.getScheme()).n(ag(uri));
    }

    @Deprecated
    public final void q(Uri uri) {
        if (!o(uri)) {
            return;
        }
        if (!p(uri)) {
            m(uri);
            return;
        }
        for (Uri uri2 : i(uri)) {
            q(uri2);
        }
        l(uri);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Map, java.lang.Object] */
    public final void r(jga... jgaVarArr) {
        ogo.e(jgaVarArr, "flavors");
        for (jga jgaVar : jgaVarArr) {
            ?? r3 = this.c;
            jgd jgdVar = jgd.a;
            if (!r3.containsKey(jgaVar)) {
                this.c.put(jgaVar, jgdVar);
            } else {
                throw new IllegalArgumentException(a.al(jgaVar, "Flavor ", " configured more than once."));
            }
        }
    }

    public final void s(String str) {
        ((jbg) this.b).d = str;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, java.lang.Iterable] */
    public final void t(izd izdVar, Duration duration, oft oftVar) {
        ogo.e(izdVar, "schema");
        ogo.e(duration, "maxAge");
        ogo.e(izdVar, "dataTypeDescriptor");
        ogo.e(duration, "maxAge");
        mby mbyVar = new mby(izdVar, izdVar.a, duration);
        oftVar.a(mbyVar);
        Object obj = mbyVar.c;
        String str = (String) obj;
        ((jbg) this.b).b.add(new jbb(str, ((Duration) mbyVar.b).toMillis(), obr.as(mbyVar.d), obr.as(mbyVar.a), obr.as(mbyVar.e)));
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.Map, java.lang.Object] */
    public final man u(Object obj) {
        mbc mbcVar;
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/base/TaskRunner", "cancel", 167, "TaskRunner.java")).v("Canceling task for: %s", w(obj));
        synchronized (this.c) {
            imx imxVar = (imx) this.c.get(obj);
            if (imxVar != null) {
                synchronized (imxVar) {
                    mbcVar = imxVar.b;
                    if (mbcVar == null) {
                        imxVar.c.b();
                        imxVar.b = new mbc();
                        mbcVar = imxVar.b;
                    }
                }
                return mbcVar;
            }
            return mgb.I(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, maq] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.concurrent.Executor, java.lang.Object] */
    public final man v(final Object obj, final imw imwVar) {
        final imx imxVar;
        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/base/TaskRunner", "execute", 118, "TaskRunner.java")).v("Executing task for %s", w(obj));
        synchronized (this.c) {
            imxVar = (imx) this.c.get(obj);
            if (imxVar == null) {
                imxVar = new imx();
                this.c.put(obj, imxVar);
                final man b = this.b.b(new Callable() { // from class: imu
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        imw imwVar2 = imwVar;
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        Object a = imwVar2.a(imxVar.c);
                        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/base/TaskRunner", "execute", 136, "TaskRunner.java")).F("Executed task for %s in %d ms.", nzn.this.w(obj), SystemClock.elapsedRealtime() - elapsedRealtime);
                        return a;
                    }
                });
                imxVar.a = mgb.T(b).b(new lzb() { // from class: imv
                    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.Map, java.lang.Object] */
                    @Override // defpackage.lzb
                    public final man a() {
                        nzn nznVar = nzn.this;
                        Object obj2 = obj;
                        ((lpe) ilj.a.l().j("com/google/android/libraries/micore/superpacks/base/TaskRunner", "execute", 147, "TaskRunner.java")).v("Task completed for: %s", nznVar.w(obj2));
                        synchronized (nznVar.c) {
                            nznVar.c.remove(obj2);
                        }
                        imx imxVar2 = imxVar;
                        synchronized (imxVar2) {
                            mbc mbcVar = imxVar2.b;
                            if (mbcVar != null) {
                                mbcVar.d(null);
                            }
                        }
                        return b;
                    }
                }, this.b);
            }
        }
        return mgb.J(imxVar.a);
    }

    public final String w(Object obj) {
        Object obj2 = this.a;
        String obj3 = obj.toString();
        if (obj2 != null) {
            return a.ap(obj3, (String) obj2, ":");
        }
        return obj3;
    }

    public final void x(Object obj) {
        ((CopyOnWriteArrayList) this.b).add(obj);
    }

    public final Collection y(TextClassificationSessionId textClassificationSessionId) {
        if (!((LinkedHashMap) this.a).containsKey(textClassificationSessionId)) {
            ((LinkedHashMap) this.a).put(textClassificationSessionId, new ArraySet());
        }
        return (Collection) ((LinkedHashMap) this.a).get(textClassificationSessionId);
    }

    public final void z(String str, TextClassificationSessionId textClassificationSessionId) {
        if (str != null && textClassificationSessionId != null) {
            synchronized (this.c) {
                y(textClassificationSessionId).add(str);
            }
        }
    }

    public nzn(Context context, iyh iyhVar, nzn nznVar) {
        this.b = context;
        this.c = iyhVar;
        this.a = nznVar;
    }

    public nzn(Context context, maq maqVar, crk crkVar) {
        this.c = context;
        this.a = maqVar;
        this.b = crkVar;
    }

    public nzn(byy byyVar, nzn nznVar, okh okhVar) {
        ogo.e(byyVar, "inputSessionManager");
        ogo.e(nznVar, "streamProcessor");
        ogo.e(okhVar, "scope");
        this.b = byyVar;
        this.a = nznVar;
        this.c = okhVar;
    }

    public nzn(efw efwVar, Context context, mar marVar) {
        this.a = efwVar;
        this.c = context;
        this.b = marVar;
    }

    public nzn(hdy hdyVar, Set set, Set set2) {
        this.b = hdyVar;
        this.a = set;
        this.c = set2;
    }

    public nzn(iet ietVar, huz huzVar, iez iezVar) {
        this.a = ietVar;
        this.b = huzVar;
        this.c = iezVar;
    }

    public nzn(Object obj, Object obj2, Object obj3) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public nzn(Object obj, Object obj2, Object obj3, byte[] bArr) {
        this.b = obj;
        this.c = obj2;
        this.a = obj3;
    }

    public nzn(Object obj, Object obj2, Object obj3, char[] cArr) {
        this.b = obj;
        this.a = obj2;
        this.c = obj3;
    }

    public nzn(UUID uuid, awp awpVar, Set set) {
        ogo.e(uuid, "id");
        ogo.e(awpVar, "workSpec");
        this.b = uuid;
        this.a = awpVar;
        this.c = set;
    }

    public nzn(lhz lhzVar, lhz lhzVar2, lhz lhzVar3) {
        this.a = lhzVar;
        this.c = lhzVar2;
        this.b = lhzVar3;
    }

    public nzn(mns mnsVar, Map map, Map map2) {
        this.c = mnsVar;
        this.b = map;
        this.a = map2;
    }

    public nzn(ndp ndpVar, Executor executor, hcb hcbVar) {
        this.c = ndpVar;
        this.a = executor;
        this.b = hcbVar;
    }

    public nzn() {
        this.c = new Object();
        this.b = new gmz();
        this.a = new gna();
    }

    public nzn(Context context, kzi kziVar, Executor executor) {
        this.c = executor;
        this.b = izc.j(executor);
        this.a = new izc(executor, new igt(kziVar, context));
    }

    public nzn(Context context, maq maqVar) {
        this.a = context;
        this.b = maqVar;
        this.c = new ConcurrentHashMap();
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List, java.lang.Object] */
    public nzn(List list) {
        this.b = list;
        this.c = new ArrayList(list.size());
        this.a = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.c.add(((bcp) ((hmf) list.get(i)).c).a());
            this.a.add(((bcl) ((hmf) list.get(i)).d).a());
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List, java.lang.Object] */
    public nzn(List list, List list2, List list3) {
        this.c = new HashMap();
        this.a = new HashMap();
        this.b = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jyx jyxVar = (jyx) it.next();
            if (TextUtils.isEmpty(jyxVar.f())) {
                Log.w("MobStore.FileStorage", "Cannot register backend, name empty");
            } else {
                jyx jyxVar2 = (jyx) this.c.put(jyxVar.f(), jyxVar);
                if (jyxVar2 != null) {
                    String canonicalName = jyxVar2.getClass().getCanonicalName();
                    String canonicalName2 = jyxVar.getClass().getCanonicalName();
                    throw new IllegalArgumentException("Cannot override Backend " + canonicalName + " with " + canonicalName2);
                }
            }
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            hfc hfcVar = (hfc) it2.next();
            if (TextUtils.isEmpty("compress")) {
                Log.w("MobStore.FileStorage", "Cannot register transform, name empty");
            } else {
                hfc hfcVar2 = (hfc) this.a.put("compress", hfcVar);
                if (hfcVar2 != null) {
                    String canonicalName3 = hfcVar2.getClass().getCanonicalName();
                    String canonicalName4 = hfcVar.getClass().getCanonicalName();
                    throw new IllegalArgumentException("Cannot to override Transform " + canonicalName3 + " with " + canonicalName4);
                }
            }
        }
        this.b.addAll(list3);
    }

    public nzn(Executor executor, byte[] bArr) {
        this.b = new CopyOnWriteArrayList();
        this.c = new CopyOnWriteArrayList();
        this.a = executor;
    }

    public nzn(obt obtVar, obt obtVar2, obt obtVar3, byte[] bArr) {
        obtVar.getClass();
        this.c = obtVar;
        obtVar2.getClass();
        this.a = obtVar2;
        obtVar3.getClass();
        this.b = obtVar3;
    }

    public nzn(obt obtVar, obt obtVar2, obt obtVar3, byte[] bArr, byte[] bArr2) {
        obtVar.getClass();
        this.c = obtVar;
        obtVar2.getClass();
        this.b = obtVar2;
        obtVar3.getClass();
        this.a = obtVar3;
    }

    public nzn(rj rjVar) {
        this.a = new ArrayList();
        this.c = new rq();
        this.b = rjVar;
    }

    public nzn(int[] iArr) {
        boolean z;
        hgz.V(iArr, "arrLineNumber should not be null", new Object[0]);
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= iArr.length) {
                z = true;
                break;
            }
            int i3 = iArr[i];
            if (i3 <= i2) {
                z = false;
                break;
            } else {
                i++;
                i2 = i3;
            }
        }
        Object[] objArr = new Object[0];
        if (z) {
            Stream mapToObj = DesugarArrays.stream(iArr).mapToObj(new IntFunction() { // from class: dmd
                @Override // java.util.function.IntFunction
                public final Object apply(int i4) {
                    return new dkb(i4);
                }
            });
            int i4 = lgq.d;
            lgq lgqVar = (lgq) mapToObj.collect(led.a);
            this.b = lgqVar;
            this.c = (dkb) lgqVar.get(0);
            this.a = (dkb) hgz.v(lgqVar);
            return;
        }
        throw new laj(hgz.X("arrLineNumber should be positive and incremental", objArr));
    }

    public nzn(Runnable runnable) {
        this.b = new CopyOnWriteArrayList();
        this.c = new HashMap();
        this.a = runnable;
    }

    public nzn(maq maqVar, String str) {
        this.c = new HashMap();
        this.b = maqVar;
        this.a = str;
    }

    public nzn(apv apvVar) {
        this(apvVar.a, apvVar.b, apvVar.c);
    }

    public nzn(foo fooVar) {
        this.b = new RectF();
        this.c = fooVar;
        RectF rectF = new RectF();
        this.a = rectF;
        if ((fooVar.b & 2) != 0) {
            fpg fpgVar = fooVar.d;
            dor.Y(fpgVar == null ? fpg.a : fpgVar, rectF);
        }
    }

    public nzn(String str) {
        this.a = str;
        this.b = new jbg(str);
        this.c = new LinkedHashMap();
    }

    public nzn(jgz jgzVar, String str, String str2, boolean z) {
        this.c = jgzVar;
        this.a = str;
        Context context = jgzVar.b;
        Pattern pattern = jxl.a;
        jxk jxkVar = new jxk(context);
        jxkVar.c("phenotype");
        jxkVar.d(str2 + "/" + str + ".pb");
        if (z) {
            int i = hsw.a;
            jxkVar.e();
        }
        this.b = jxkVar.a();
    }

    public nzn(byte[] bArr) {
        this.c = new fqs();
        this.b = new fqt();
        this.a = new Object();
    }

    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, java.lang.Iterable] */
    public nzn(char[] cArr) {
        this.a = flz.a;
        Set aW = obr.aW(new dqy[]{new dsp(), new dsr(), new dst(), new dsv(), new dsx(), new dtb(), new dtd(), new dtf(), new dth(), new dtj(), new dtl(), new dtn(), new dtp(), new dtr(), new dtt(), new dsz(), new dtv(), new dtx(), new dtz(), new dub()});
        this.b = aW;
        LinkedHashMap linkedHashMap = new LinkedHashMap(ogl.i(obr.B(obr.aC(aW)), 16));
        for (Object obj : aW) {
            linkedHashMap.put(((dqy) obj).b(), obj);
        }
        this.c = linkedHashMap;
        ((lpf) this.a).l().s("NoOp SimpleStorage.");
        for (dqy dqyVar : this.b) {
            ((lpf) this.a).l().G("DAO Provider %s, providing %s.", dqyVar.getClass().getName(), dqyVar.b().getName());
        }
    }

    public nzn(lph lphVar, Duration duration, lxu lxuVar) {
        ogo.e(lphVar, "logger");
        ogo.e(duration, "ttl");
        ogo.e(lxuVar, "timeSource");
        this.c = lphVar;
        this.a = duration;
        this.b = new out((byte[]) null);
    }

    public nzn(fhq fhqVar) {
        this.b = new dyy();
        mns createBuilder = fph.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        fph fphVar = (fph) createBuilder.b;
        fphVar.c = 0;
        fphVar.b |= 1;
        this.a = createBuilder;
        this.c = fhqVar;
    }

    public nzn(aaz aazVar, lab labVar, final lab labVar2, kxs kxsVar) {
        hgz.an(aazVar.a == aay.INITIALIZED, "FutureCallbackRegistry must be created in onCreate of the Activity/Fragment.");
        this.a = labVar;
        this.b = kxsVar;
        this.c = hgz.W(new lab() { // from class: kxt
            @Override // defpackage.lab
            public final Object a() {
                kyb kybVar = (kyb) ((acj) labVar2.a()).a(kyb.class);
                kybVar.d = (kxs) nzn.this.b;
                return kybVar;
            }
        });
        aazVar.a(new kxv(this));
    }

    public nzn(obt obtVar, obt obtVar2, obt obtVar3) {
        obtVar.getClass();
        this.c = obtVar;
        obtVar2.getClass();
        this.a = obtVar2;
        obtVar3.getClass();
        this.b = obtVar3;
    }

    public nzn(Executor executor) {
        this.b = new IdentityHashMap();
        this.a = new ArrayList();
        this.c = executor;
    }
}
