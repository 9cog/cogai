package defpackage;

import j$.util.DesugarCollections;
import j$.util.DesugarTimeZone;
import java.util.GregorianCalendar;
import java.util.Map;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: PG */
/* renamed from: ifq  reason: default package */
/* loaded from: classes.dex */
public final class ifq implements iez {
    public static final /* synthetic */ int d = 0;
    private static final TimeZone e = DesugarTimeZone.getTimeZone("UTC");
    public final Executor a;
    public final Random b;
    public final kas c;

    public ifq(kas kasVar, Executor executor, Random random) {
        this.c = kasVar;
        this.a = executor;
        this.b = random;
    }

    public static long f(long j) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(e);
        gregorianCalendar.setTimeInMillis(j);
        gregorianCalendar.set(11, 0);
        gregorianCalendar.set(12, 0);
        gregorianCalendar.set(13, 0);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    @Override // defpackage.iez
    public final man a() {
        int i = lgq.d;
        AtomicReference atomicReference = new AtomicReference(lmc.a);
        return knj.C(this.c.b(new ifm(atomicReference, 5), this.a), kwy.a(new ifm(atomicReference, 6)), this.a);
    }

    @Override // defpackage.iez
    public final man b() {
        AtomicReference atomicReference = new AtomicReference(kyi.a);
        return knj.C(this.c.b(new ifm(atomicReference, 3), lzj.a), new ifm(atomicReference, 4), lzj.a);
    }

    @Override // defpackage.iez
    public final man c(final String str) {
        final AtomicReference atomicReference = new AtomicReference(kyi.a);
        return knj.C(this.c.b(new kza() { // from class: ifl
            @Override // defpackage.kza
            public final Object a(Object obj) {
                hvv hvvVar = (hvv) obj;
                long j = hfc.j();
                kzi kziVar = kyi.a;
                Map unmodifiableMap = DesugarCollections.unmodifiableMap(hvvVar.g);
                String str2 = str;
                if (unmodifiableMap.containsKey(str2)) {
                    kziVar = kzi.h(Long.valueOf(mrc.a((mqg) DesugarCollections.unmodifiableMap(hvvVar.g).get(str2))));
                }
                mns builder = hvvVar.toBuilder();
                mqg b = mrc.b(j);
                b.getClass();
                if (!builder.b.isMutable()) {
                    builder.o();
                }
                hvv hvvVar2 = (hvv) builder.b;
                mpf mpfVar = hvvVar2.g;
                if (!mpfVar.b) {
                    hvvVar2.g = mpfVar.a();
                }
                hvvVar2.g.put(str2, b);
                if (!builder.b.isMutable()) {
                    builder.o();
                }
                hvv hvvVar3 = (hvv) builder.b;
                hvvVar3.c = null;
                hvvVar3.b &= -2;
                hvv hvvVar4 = (hvv) builder.m();
                if (kziVar.e()) {
                    atomicReference.set(kzi.h(Long.valueOf(TimeUnit.MILLISECONDS.toHours(j - ((Long) kziVar.b()).longValue()))));
                }
                return hvvVar4;
            }
        }, lzj.a), new ifm(atomicReference, 0), lzj.a);
    }

    @Override // defpackage.iez
    public final man d() {
        return knj.D(this.c.a(), new ifn(this, 1), this.a);
    }

    @Override // defpackage.iez
    public final man e(hvn hvnVar) {
        return this.c.b(new ifm(hvnVar, 1), this.a);
    }
}
