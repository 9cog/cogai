package defpackage;

import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
/* compiled from: PG */
/* renamed from: loh  reason: default package */
/* loaded from: classes.dex */
public abstract class loh implements loq, lpo {
    private static final String a = new String();
    public final long b;
    public log c;
    public loy d;
    private final Level e;
    private lok f;
    private lqp g;
    private Object[] h;

    /* JADX INFO: Access modifiers changed from: protected */
    public loh(Level level) {
        long b = lqn.b();
        this.c = null;
        this.f = null;
        this.d = null;
        this.g = null;
        this.h = null;
        lre.m(level, "level");
        this.e = level;
        this.b = b;
    }

    private final void Z(String str, Object... objArr) {
        this.h = objArr;
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj instanceof loc) {
                objArr[i] = ((loc) obj).a();
            }
        }
        if (str != a) {
            this.g = new lqp(a(), str);
        }
        lrm k = lqn.k();
        if (!k.a()) {
            lrm lrmVar = (lrm) l().d(lof.h);
            if (lrmVar != null && !lrmVar.a()) {
                k = k.a() ? lrmVar : new lrm(new lrk(k.c, lrmVar.c));
            }
            p(lof.h, k);
        }
        lns c = c();
        try {
            lrz a2 = lrz.a();
            int i2 = a2.a + 1;
            a2.a = i2;
            if (i2 != 0) {
                if (i2 <= 100) {
                    c.a.a(this);
                } else {
                    lns.j("unbounded recursion in log statement", this);
                }
                if (a2 != null) {
                    a2.close();
                    return;
                }
                return;
            }
            throw new AssertionError("Overflow of RecursionDepth (possible error in core library)");
        } catch (RuntimeException e) {
            try {
                c.a.e(e, this);
            } catch (lpq e2) {
                throw e2;
            } catch (RuntimeException e3) {
                String name = e3.getClass().getName();
                String message = e3.getMessage();
                lns.j(name + ": " + message, this);
                try {
                    e3.printStackTrace(System.err);
                } catch (RuntimeException unused) {
                }
            }
        }
    }

    private final boolean aa() {
        lol lolVar;
        log logVar;
        boolean z = true;
        if (this.f == null) {
            this.f = lqn.g().a(loh.class, 1);
        }
        if (this.f != lok.a) {
            lolVar = this.f;
            log logVar2 = this.c;
            if (logVar2 != null && logVar2.b > 0) {
                lre.m(lolVar, "logSiteKey");
                int i = logVar2.b;
                for (int i2 = 0; i2 < i; i2++) {
                    if (lof.f.equals(logVar2.c(i2))) {
                        Object e = logVar2.e(i2);
                        if (e instanceof lor) {
                            lolVar = ((lor) e).b();
                        } else {
                            lolVar = new lpc(lolVar, e);
                        }
                    }
                }
            }
        } else {
            lolVar = null;
        }
        boolean b = b(lolVar);
        loy loyVar = this.d;
        if (loyVar != null) {
            lox loxVar = (lox) lox.a.b(lolVar, this.c);
            int incrementAndGet = loxVar.c.incrementAndGet();
            int i3 = -1;
            if (loyVar != loy.c && loxVar.b.compareAndSet(false, true)) {
                try {
                    loyVar.a();
                    loxVar.b.set(false);
                    loxVar.c.addAndGet(-incrementAndGet);
                    i3 = (-1) + incrementAndGet;
                } catch (Throwable th) {
                    loxVar.b.set(false);
                    throw th;
                }
            }
            if (b && i3 > 0 && (logVar = this.c) != null) {
                logVar.f(lof.e, Integer.valueOf(i3));
            }
            if (i3 < 0) {
                z = false;
            }
            return b & z;
        }
        return b;
    }

    @Override // defpackage.loq
    public final void A(String str, int i, boolean z) {
        if (aa()) {
            Z(str, Integer.valueOf(i), Boolean.valueOf(z));
        }
    }

    @Override // defpackage.loq
    public final void B(String str, long j, int i) {
        if (aa()) {
            Z(str, Long.valueOf(j), Integer.valueOf(i));
        }
    }

    @Override // defpackage.loq
    public final void C(String str, long j, long j2) {
        if (aa()) {
            Z(str, Long.valueOf(j), Long.valueOf(j2));
        }
    }

    @Override // defpackage.loq
    public final void D(String str, long j, Object obj) {
        if (aa()) {
            Z(str, Long.valueOf(j), obj);
        }
    }

    @Override // defpackage.loq
    public final void E(String str, Object obj, int i) {
        if (aa()) {
            Z(str, obj, Integer.valueOf(i));
        }
    }

    @Override // defpackage.loq
    public final void F(String str, Object obj, long j) {
        if (aa()) {
            Z(str, obj, Long.valueOf(j));
        }
    }

    @Override // defpackage.loq
    public final void G(String str, Object obj, Object obj2) {
        if (aa()) {
            Z(str, obj, obj2);
        }
    }

    @Override // defpackage.loq
    public final void H(String str, Object obj, boolean z) {
        if (aa()) {
            Z(str, obj, Boolean.valueOf(z));
        }
    }

    @Override // defpackage.loq
    public final void I(String str, boolean z, long j) {
        if (aa()) {
            Z(str, Boolean.valueOf(z), Long.valueOf(j));
        }
    }

    @Override // defpackage.loq
    public final void J(String str, boolean z, boolean z2) {
        if (aa()) {
            Z(str, Boolean.valueOf(z), Boolean.valueOf(z2));
        }
    }

    @Override // defpackage.loq
    public final void K(String str, Object obj, Object obj2, Object obj3) {
        if (aa()) {
            Z(str, obj, obj2, obj3);
        }
    }

    @Override // defpackage.loq
    public final void L(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (aa()) {
            Z(str, obj, obj2, obj3, obj4);
        }
    }

    @Override // defpackage.loq
    public final void M(String str, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        if (aa()) {
            Z(str, obj, obj2, obj3, obj4, obj5);
        }
    }

    @Override // defpackage.loq
    public final void N(String str, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        if (aa()) {
            Z(str, obj, obj2, obj3, obj4, obj5, obj6);
        }
    }

    @Override // defpackage.loq
    public final void O(String str, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        if (aa()) {
            Z(str, obj, obj2, obj3, obj4, obj5, obj6, obj7);
        }
    }

    @Override // defpackage.loq
    public final void P(String str, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8) {
        if (aa()) {
            Z(str, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8);
        }
    }

    @Override // defpackage.loq
    public final void Q(String str, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        if (aa()) {
            Z(str, obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10);
        }
    }

    @Override // defpackage.loq
    public final void R(String str, Object[] objArr) {
        if (aa()) {
            Z(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // defpackage.loq
    public final boolean S() {
        if (!T() && !c().k(this.e)) {
            return false;
        }
        return true;
    }

    @Override // defpackage.lpo
    public final boolean T() {
        if (this.c != null && Boolean.TRUE.equals(this.c.d(lof.g))) {
            return true;
        }
        return false;
    }

    @Override // defpackage.lpo
    public final Object[] U() {
        boolean z;
        if (this.g != null) {
            z = true;
        } else {
            z = false;
        }
        lre.k(z, "cannot get arguments unless a template context exists");
        Object[] objArr = this.h;
        if (objArr != null) {
            return objArr;
        }
        throw new IllegalStateException("cannot get arguments before calling log()");
    }

    @Override // defpackage.loq
    public final void V(float f, float f2) {
        if (aa()) {
            Z("animateScaling(): scaling from %f to %f", Float.valueOf(f), Float.valueOf(f2));
        }
    }

    @Override // defpackage.loq
    public final void W(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object... objArr) {
        if (aa()) {
            Object[] objArr2 = new Object[12];
            objArr2[0] = obj;
            objArr2[1] = obj2;
            objArr2[2] = obj3;
            objArr2[3] = obj4;
            objArr2[4] = obj5;
            objArr2[5] = obj6;
            objArr2[6] = obj7;
            objArr2[7] = obj8;
            objArr2[8] = obj9;
            objArr2[9] = obj10;
            System.arraycopy(objArr, 0, objArr2, 10, 2);
            Z("fromSharedPreferences(): Instantiated prefs: |hideProfanity: %s| showSoundLabels: %s| isLangIdEnabled: %s| showEcEffects: %s| showEmotionalIntensity: %s| enable call captions state: %s| enable typed input for calls: %s| preferred tts voice: %s| did use call captions before: %s| last confirmation dialog choice: %s(time=%s, package=%s)| ", objArr2);
        }
    }

    @Override // defpackage.loq
    public final void X(boolean z, int i) {
        if (aa()) {
            Z("TtsSynthesizerImpl::onInit(): status: %s(%d).", Boolean.valueOf(z), Integer.valueOf(i));
        }
    }

    @Override // defpackage.loq
    public final void Y(Object obj) {
        if (aa()) {
            Z("CaptionsNonPersistentProcessPrefsImpl::setHatsSurveyByTypeIsPrompted: %b (%s)", true, obj);
        }
    }

    protected abstract lru a();

    protected boolean b(lol lolVar) {
        throw null;
    }

    protected abstract lns c();

    protected abstract loq d();

    @Override // defpackage.lpo
    public final long e() {
        return this.b;
    }

    @Override // defpackage.lpo
    public final lok f() {
        lok lokVar = this.f;
        if (lokVar != null) {
            return lokVar;
        }
        throw new IllegalStateException("cannot request log site information prior to postProcess()");
    }

    @Override // defpackage.loq
    public final loq g(int i, TimeUnit timeUnit) {
        if (T()) {
            return d();
        }
        lot lotVar = lof.d;
        lon lonVar = lnx.a;
        p(lotVar, new lnw(i, timeUnit));
        return d();
    }

    @Override // defpackage.loq
    public final loq h(lot lotVar, Object obj) {
        lre.m(lotVar, "metadata key");
        if (obj != null) {
            p(lotVar, obj);
        }
        return d();
    }

    @Override // defpackage.loq
    public final loq i(Throwable th) {
        return h(lof.a, th);
    }

    @Override // defpackage.loq
    public final loq j(String str, String str2, int i, String str3) {
        lok lokVar = lok.a;
        loj lojVar = new loj(str, str2, i, str3);
        if (this.f == null) {
            this.f = lojVar;
        }
        return d();
    }

    @Override // defpackage.loq
    public final loq k(lpd lpdVar) {
        lre.m(lpdVar, "stack size");
        if (lpdVar != lpd.NONE) {
            p(lof.i, lpdVar);
        }
        return d();
    }

    @Override // defpackage.lpo
    public final lpt l() {
        log logVar = this.c;
        if (logVar != null) {
            return logVar;
        }
        return lps.a;
    }

    @Override // defpackage.lpo
    public final lqp m() {
        return this.g;
    }

    @Override // defpackage.lpo
    public final Object n() {
        boolean z;
        if (this.g == null) {
            z = true;
        } else {
            z = false;
        }
        lre.k(z, "cannot get literal argument if a template context exists");
        Object[] objArr = this.h;
        if (objArr != null) {
            return objArr[0];
        }
        throw new IllegalStateException("cannot get literal argument before calling log()");
    }

    @Override // defpackage.lpo
    public final Level o() {
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void p(lot lotVar, Object obj) {
        if (this.c == null) {
            this.c = new log();
        }
        this.c.f(lotVar, obj);
    }

    @Override // defpackage.loq
    public final void q() {
        if (aa()) {
            Z(a, "");
        }
    }

    @Override // defpackage.loq
    public final void r(Object obj) {
        if (aa()) {
            Z("%s", obj);
        }
    }

    @Override // defpackage.loq
    public final void s(String str) {
        if (aa()) {
            Z(a, str);
        }
    }

    @Override // defpackage.loq
    public final void t(String str, int i) {
        if (aa()) {
            Z(str, Integer.valueOf(i));
        }
    }

    @Override // defpackage.loq
    public final void u(String str, long j) {
        if (aa()) {
            Z(str, Long.valueOf(j));
        }
    }

    @Override // defpackage.loq
    public final void v(String str, Object obj) {
        if (aa()) {
            Z(str, obj);
        }
    }

    @Override // defpackage.loq
    public final void w(String str, float f, int i) {
        if (aa()) {
            Z(str, Float.valueOf(f), Integer.valueOf(i));
        }
    }

    @Override // defpackage.loq
    public final void x(String str, int i, int i2) {
        if (aa()) {
            Z(str, Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    @Override // defpackage.loq
    public final void y(String str, int i, long j) {
        if (aa()) {
            Z(str, Integer.valueOf(i), Long.valueOf(j));
        }
    }

    @Override // defpackage.loq
    public final void z(String str, int i, Object obj) {
        if (aa()) {
            Z(str, Integer.valueOf(i), obj);
        }
    }
}
