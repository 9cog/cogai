package defpackage;

import com.google.android.libraries.assistant.soda.Soda;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.stream.IntStream;
import j$.util.stream.Stream;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.ToIntFunction;
/* compiled from: PG */
/* renamed from: hqd  reason: default package */
/* loaded from: classes.dex */
public final class hqd {
    public static final lob a = lob.m("com/google/android/libraries/assistant/soda/SodaDetectionHandler");
    private final boolean A;
    private final mmy B;
    public final String b;
    public final hpw c;
    public final mxv d;
    public final boolean e;
    public final kzi f;
    public final hpp g;
    public final mar h;
    private final String i;
    private final String j;
    private final String k;
    private final boolean l;
    private final boolean m;
    private final myy n;
    private final boolean o;
    private final mxu p;
    private final hqn q;
    private final mxy r;
    private final myq s;
    private final myt t;
    private final myx u;
    private final myn v;
    private final int w;
    private final kzi x;
    private final String y;
    private final String z;

    public hqd(hqc hqcVar, Map map, kzi kziVar, hpp hppVar, mar marVar) {
        this.i = hqcVar.a;
        this.j = hqcVar.b;
        this.k = hqcVar.c;
        this.B = hqcVar.j;
        this.b = hqcVar.k;
        this.l = hqcVar.d;
        this.m = hqcVar.e;
        this.n = hqcVar.f;
        this.o = hqcVar.g;
        this.p = hqcVar.h;
        this.c = hqcVar.l;
        this.q = hqcVar.m;
        this.r = hqcVar.n;
        this.s = hqcVar.o;
        this.t = hqcVar.p;
        this.u = hqcVar.r;
        this.d = hqcVar.s;
        this.v = hqcVar.q;
        this.w = hqcVar.i;
        this.x = kzi.g((hpx) map.get(hqcVar.t));
        this.y = hqcVar.u;
        this.z = hqcVar.v;
        this.e = hqcVar.w;
        this.A = hqcVar.x;
        this.f = kziVar;
        this.g = hppVar;
        this.h = new hrk(new hrr(new mbb(marVar), marVar), marVar);
    }

    public final mza a() {
        mnu b;
        mmy mmyVar = this.B;
        if (mmyVar != null && !mmyVar.u()) {
            b = hql.b(this.i, "", this.j, 1);
            if (!mmyVar.u()) {
                ((lnz) ((lnz) hql.a.f()).j("com/google/android/libraries/assistant/soda/SodaUtils", "createDefaultCoreConfigWithHotwordModel", 172, "SodaUtils.java")).s("Setting hotword model");
                mnu mnuVar = (mnu) mys.a.createBuilder();
                mns createBuilder = myr.a.createBuilder();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                myr myrVar = (myr) createBuilder.b;
                myrVar.b = 2;
                myrVar.c = mmyVar;
                mnuVar.ar(createBuilder);
                if (!b.b.isMutable()) {
                    b.o();
                }
                mza mzaVar = (mza) b.b;
                mys mysVar = (mys) mnuVar.m();
                mza mzaVar2 = mza.a;
                mysVar.getClass();
                mzaVar.d = mysVar;
                mzaVar.b |= 2;
            }
        } else {
            String str = this.i;
            String str2 = this.j;
            String str3 = this.k;
            b = hql.b(str, "", str2, 1);
            if (str3 != null && !str3.isEmpty()) {
                mnu mnuVar2 = (mnu) mys.a.createBuilder();
                mns createBuilder2 = myr.a.createBuilder();
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                myr myrVar2 = (myr) createBuilder2.b;
                myrVar2.b = 6;
                myrVar2.c = str3;
                mnuVar2.ar(createBuilder2);
                if (!b.b.isMutable()) {
                    b.o();
                }
                mza mzaVar3 = (mza) b.b;
                mys mysVar2 = (mys) mnuVar2.m();
                mza mzaVar4 = mza.a;
                mysVar2.getClass();
                mzaVar3.d = mysVar2;
                mzaVar3.b |= 2;
            }
        }
        mys mysVar3 = ((mza) b.b).d;
        if (mysVar3 == null) {
            mysVar3 = mys.a;
        }
        mnu mnuVar3 = (mnu) mysVar3.toBuilder();
        if (!mnuVar3.b.isMutable()) {
            mnuVar3.o();
        }
        mys mysVar4 = (mys) mnuVar3.b;
        mysVar4.b |= 4096;
        mysVar4.d = false;
        if (!b.b.isMutable()) {
            b.o();
        }
        mza mzaVar5 = (mza) b.b;
        mys mysVar5 = (mys) mnuVar3.m();
        mysVar5.getClass();
        mzaVar5.d = mysVar5;
        mzaVar5.b |= 2;
        myz myzVar = ((mza) b.b).e;
        if (myzVar == null) {
            myzVar = myz.a;
        }
        mnu mnuVar4 = (mnu) myzVar.toBuilder();
        if (!mnuVar4.b.isMutable()) {
            mnuVar4.o();
        }
        myz myzVar2 = (myz) mnuVar4.b;
        myzVar2.b |= 262144;
        myzVar2.g = false;
        if (!mnuVar4.b.isMutable()) {
            mnuVar4.o();
        }
        myz myzVar3 = (myz) mnuVar4.b;
        myzVar3.b |= 1048576;
        myzVar3.j = false;
        boolean z = this.l;
        if (!mnuVar4.b.isMutable()) {
            mnuVar4.o();
        }
        myz myzVar4 = (myz) mnuVar4.b;
        myzVar4.b |= 512;
        myzVar4.e = z;
        boolean z2 = this.m;
        if (!mnuVar4.b.isMutable()) {
            mnuVar4.o();
        }
        myz myzVar5 = (myz) mnuVar4.b;
        myzVar5.c |= 2048;
        myzVar5.t = z2;
        if (!mnuVar4.b.isMutable()) {
            mnuVar4.o();
        }
        myz myzVar6 = (myz) mnuVar4.b;
        myzVar6.c |= 4;
        myzVar6.r = false;
        if (!mnuVar4.b.isMutable()) {
            mnuVar4.o();
        }
        myz myzVar7 = (myz) mnuVar4.b;
        myzVar7.b |= 524288;
        myzVar7.h = false;
        mxu mxuVar = this.p;
        if (!mnuVar4.b.isMutable()) {
            mnuVar4.o();
        }
        myz myzVar8 = (myz) mnuVar4.b;
        myzVar8.k = mxuVar.m;
        myzVar8.b |= 4194304;
        boolean z3 = this.A;
        if (!mnuVar4.b.isMutable()) {
            mnuVar4.o();
        }
        myz myzVar9 = (myz) mnuVar4.b;
        myzVar9.c |= 256;
        myzVar9.s = z3;
        if (this.n != null) {
            if (!mnuVar4.b.isMutable()) {
                mnuVar4.o();
            }
            myz.a((myz) mnuVar4.b);
            myy myyVar = this.n;
            if (!mnuVar4.b.isMutable()) {
                mnuVar4.o();
            }
            myz myzVar10 = (myz) mnuVar4.b;
            myzVar10.n = myyVar.c;
            myzVar10.b |= 134217728;
            boolean z4 = this.o;
            if (!mnuVar4.b.isMutable()) {
                mnuVar4.o();
            }
            myz myzVar11 = (myz) mnuVar4.b;
            myzVar11.b |= 268435456;
            myzVar11.o = z4;
        }
        myq myqVar = this.s;
        if (myqVar != null) {
            if (!mnuVar4.b.isMutable()) {
                mnuVar4.o();
            }
            myz myzVar12 = (myz) mnuVar4.b;
            myzVar12.p = myqVar;
            myzVar12.c |= 1;
        }
        myt mytVar = this.t;
        if (mytVar != null) {
            if (!mnuVar4.b.isMutable()) {
                mnuVar4.o();
            }
            myz myzVar13 = (myz) mnuVar4.b;
            myzVar13.l = mytVar;
            myzVar13.b |= 8388608;
        }
        myn mynVar = this.v;
        if (mynVar != null) {
            if (!b.b.isMutable()) {
                b.o();
            }
            mza mzaVar6 = (mza) b.b;
            mzaVar6.l = mynVar;
            mzaVar6.b |= 262144;
        }
        myx myxVar = this.u;
        if (myxVar != null) {
            if (!mnuVar4.b.isMutable()) {
                mnuVar4.o();
            }
            myz myzVar14 = (myz) mnuVar4.b;
            myzVar14.m = myxVar;
            myzVar14.b |= 16777216;
        }
        if (!this.y.isEmpty()) {
            mns createBuilder3 = nao.a.createBuilder();
            if (!createBuilder3.b.isMutable()) {
                createBuilder3.o();
            }
            nao naoVar = (nao) createBuilder3.b;
            naoVar.b |= 1;
            naoVar.c = false;
            mns createBuilder4 = nap.a.createBuilder();
            String str4 = this.y;
            if (!createBuilder4.b.isMutable()) {
                createBuilder4.o();
            }
            nap napVar = (nap) createBuilder4.b;
            str4.getClass();
            napVar.b |= 2;
            napVar.c = str4;
            if (!createBuilder3.b.isMutable()) {
                createBuilder3.o();
            }
            nao naoVar2 = (nao) createBuilder3.b;
            nap napVar2 = (nap) createBuilder4.m();
            napVar2.getClass();
            naoVar2.d = napVar2;
            naoVar2.b |= 2;
            if (!mnuVar4.b.isMutable()) {
                mnuVar4.o();
            }
            myz myzVar15 = (myz) mnuVar4.b;
            nao naoVar3 = (nao) createBuilder3.m();
            naoVar3.getClass();
            myzVar15.d = naoVar3;
            myzVar15.b |= 256;
        }
        if (!this.z.isEmpty()) {
            String str5 = this.z;
            if (!mnuVar4.b.isMutable()) {
                mnuVar4.o();
            }
            myz myzVar16 = (myz) mnuVar4.b;
            str5.getClass();
            myzVar16.c |= 2;
            myzVar16.q = str5;
        }
        if (!b.b.isMutable()) {
            b.o();
        }
        mza mzaVar7 = (mza) b.b;
        myz myzVar17 = (myz) mnuVar4.m();
        myzVar17.getClass();
        mzaVar7.e = myzVar17;
        mzaVar7.b |= 4;
        nai naiVar = ((mza) b.b).k;
        if (naiVar == null) {
            naiVar = nai.a;
        }
        mns builder = naiVar.toBuilder();
        if (!builder.b.isMutable()) {
            builder.o();
        }
        mnz mnzVar = builder.b;
        nai naiVar2 = (nai) mnzVar;
        naiVar2.b |= 1;
        naiVar2.c = false;
        if (!mnzVar.isMutable()) {
            builder.o();
        }
        nai naiVar3 = (nai) builder.b;
        naiVar3.d = 0;
        naiVar3.b = 2 | naiVar3.b;
        if (!b.b.isMutable()) {
            b.o();
        }
        mza mzaVar8 = (mza) b.b;
        nai naiVar4 = (nai) builder.m();
        naiVar4.getClass();
        mzaVar8.k = naiVar4;
        mzaVar8.b |= 1024;
        mxy mxyVar = this.r;
        if (mxyVar != null) {
            if (!b.b.isMutable()) {
                b.o();
            }
            mza mzaVar9 = (mza) b.b;
            mzaVar9.j = mxyVar;
            mzaVar9.b |= 512;
        }
        if (this.i.isEmpty()) {
            if (!b.b.isMutable()) {
                b.o();
            }
            mza mzaVar10 = (mza) b.b;
            mzaVar10.e = null;
            mzaVar10.b &= -5;
        }
        if (this.b != null) {
            myu myuVar = ((mza) b.b).f;
            if (myuVar == null) {
                myuVar = myu.a;
            }
            String str6 = this.b;
            mns builder2 = myuVar.toBuilder();
            if (!builder2.b.isMutable()) {
                builder2.o();
            }
            myu myuVar2 = (myu) builder2.b;
            str6.getClass();
            moo mooVar = myuVar2.b;
            if (!mooVar.c()) {
                myuVar2.b = mnz.mutableCopy(mooVar);
            }
            myuVar2.b.add(str6);
            if (!b.b.isMutable()) {
                b.o();
            }
            mza mzaVar11 = (mza) b.b;
            myu myuVar3 = (myu) builder2.m();
            myuVar3.getClass();
            mzaVar11.f = myuVar3;
            mzaVar11.b |= 32;
        }
        myo myoVar = ((mza) b.b).c;
        if (myoVar == null) {
            myoVar = myo.a;
        }
        mns builder3 = myoVar.toBuilder();
        myo myoVar2 = ((mza) b.b).c;
        if (myoVar2 == null) {
            myoVar2 = myo.a;
        }
        mxx mxxVar = myoVar2.c;
        if (mxxVar == null) {
            mxxVar = mxx.a;
        }
        int i = this.w;
        mns builder4 = mxxVar.toBuilder();
        if (!builder4.b.isMutable()) {
            builder4.o();
        }
        mxx mxxVar2 = (mxx) builder4.b;
        mxxVar2.b |= 4;
        mxxVar2.e = i;
        if (!builder3.b.isMutable()) {
            builder3.o();
        }
        myo myoVar3 = (myo) builder3.b;
        mxx mxxVar3 = (mxx) builder4.m();
        mxxVar3.getClass();
        myoVar3.c = mxxVar3;
        myoVar3.b |= 1;
        if (!b.b.isMutable()) {
            b.o();
        }
        mza mzaVar12 = (mza) b.b;
        myo myoVar4 = (myo) builder3.m();
        myoVar4.getClass();
        mzaVar12.c = myoVar4;
        mzaVar12.b |= 1;
        mxv mxvVar = this.d;
        if (mxvVar != null) {
            if (!b.b.isMutable()) {
                b.o();
            }
            mza mzaVar13 = (mza) b.b;
            mzaVar13.h = mxvVar;
            mzaVar13.b |= 256;
        }
        return (mza) this.x.a(new kza() { // from class: hpy
            @Override // defpackage.kza
            public final Object a(Object obj) {
                return ((hpx) obj).a();
            }
        }).c((mza) b.m());
    }

    /* JADX WARN: Type inference failed for: r4v35, types: [hpq, java.lang.Object] */
    public final nat b() {
        hqi hqiVar;
        int sum;
        boolean z;
        nat natVar;
        Object ae;
        long nativeCreateSharedResources;
        Object ae2;
        lob lobVar = a;
        ((lnz) ((lnz) lobVar.f()).j("com/google/android/libraries/assistant/soda/SodaDetectionHandler", "connect", 202, "SodaDetectionHandler.java")).v("#connect: enableConcurrency: %b", Boolean.valueOf(this.e));
        if (this.e) {
            final hpp hppVar = this.g;
            String c = c();
            mza a2 = a();
            hqn hqnVar = this.q;
            hpw hpwVar = this.c;
            Optional ofNullable = Optional.ofNullable(hqnVar);
            ((lnz) ((lnz) hpp.a.f()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "connect", 154, "ConcurrentSodaManager.java")).s("#connect");
            synchronized (hppVar.h) {
                if (!hppVar.g(hpp.f(a2), c)) {
                    Map map = hppVar.i;
                    if (map.containsKey(c)) {
                        for (Map.Entry entry : ((Map) map.get(c)).entrySet()) {
                            hqi hqiVar2 = (hqi) entry.getValue();
                            if (hqiVar2.q()) {
                                ((lnz) ((lnz) hpp.a.f()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "stopOrDeleteSoda", 503, "ConcurrentSodaManager.java")).s("Stopping existing SODA instance.");
                                hqiVar2.n();
                            }
                            if (hqiVar2.s(a2)) {
                                ((lnz) ((lnz) hpp.a.h()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "stopOrDeleteSoda", 507, "ConcurrentSodaManager.java")).s("Removing existing SODA instance from the map.");
                                hppVar.e(c, hqiVar2.d());
                            }
                        }
                    }
                }
                Map map2 = hppVar.i;
                if (map2.containsKey(c)) {
                    for (Map.Entry entry2 : ((Map) map2.get(c)).entrySet()) {
                        hqiVar = (hqi) entry2.getValue();
                        if (!hqiVar.s(a2) && (!hppVar.g(hpp.f(a2), c) || hqiVar.p())) {
                            break;
                        }
                    }
                }
                hqiVar = null;
                ArrayList arrayList = new ArrayList();
                synchronized (hppVar.h) {
                    Stream flatMap = Collection.EL.stream(hppVar.i.keySet()).flatMap(new Function() { // from class: hpk
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo39andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            final String str = (String) obj;
                            return IntStream.CC.range(0, ((Map) hpp.this.i.get(str)).size()).mapToObj(new IntFunction() { // from class: hpn
                                @Override // java.util.function.IntFunction
                                public final Object apply(int i) {
                                    return str;
                                }
                            });
                        }

                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    int i = lgq.d;
                    arrayList.addAll((java.util.Collection) flatMap.collect(led.a));
                }
                if (hqiVar != null) {
                    hqiVar.i();
                    ((lnz) ((lnz) hpp.a.h()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "connect", 167, "ConcurrentSodaManager.java")).s("Reusing SODA");
                    Map map3 = (Map) hppVar.i.get(c);
                    map3.remove(hqiVar.d());
                    hqiVar.m(hpwVar);
                    map3.put(hpwVar, hqiVar);
                    myz myzVar = a2.e;
                    if (myzVar == null) {
                        myzVar = myz.a;
                    }
                    myq myqVar = myzVar.p;
                    if (myqVar == null) {
                        myqVar = myq.a;
                    }
                    mnx mnxVar = mym.b;
                    myqVar.c(mnxVar);
                    Object k = myqVar.i.k(mnxVar.d);
                    if (k == null) {
                        ae2 = mnxVar.b;
                    } else {
                        ae2 = mnxVar.ae(k);
                    }
                    int C = a.C(((mym) ae2).d);
                    if (C != 0 && C != 1) {
                        hppVar.o = hpwVar;
                    }
                    natVar = nat.NO_ERROR;
                    z = true;
                } else {
                    ((lnz) ((lnz) hpp.a.h()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "connect", 186, "ConcurrentSodaManager.java")).s("Creating SODA");
                    ((lnz) ((lnz) hpp.a.f()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "getSodaCount", 235, "ConcurrentSodaManager.java")).s("#getSodaCount");
                    synchronized (hppVar.h) {
                        sum = Collection.EL.stream(hppVar.i.values()).mapToInt(new ToIntFunction() { // from class: hpo
                            @Override // java.util.function.ToIntFunction
                            public final int applyAsInt(Object obj) {
                                return ((Map) obj).size();
                            }
                        }).sum();
                    }
                    z = false;
                    if (sum >= hppVar.g) {
                        ((lnz) ((lnz) hpp.a.h()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "createAndInitializeSoda", 556, "ConcurrentSodaManager.java")).s("Reached max concurrent sessions limit.");
                        natVar = nat.CONCURRENCY_LIMIT_REACHED;
                    } else {
                        myz myzVar2 = a2.e;
                        if (myzVar2 == null) {
                            myzVar2 = myz.a;
                        }
                        String str = myzVar2.f;
                        if (str.isEmpty()) {
                            ((lnz) ((lnz) hpp.a.h()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "createAndInitializeSoda", 565, "ConcurrentSodaManager.java")).s("SODA resources directory string is empty; skipping the check for the existence of LP");
                        } else {
                            String[] list = new File(str).list();
                            if (list != null) {
                                if (list.length == 0) {
                                }
                            }
                            ((lnz) ((lnz) hpp.a.g()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "createAndInitializeSoda", 569, "ConcurrentSodaManager.java")).s("Invalid config: empty SODA resources directory");
                            natVar = nat.INVALID_CONFIG;
                        }
                        ((lnz) ((lnz) hpp.a.f()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "createAndInitializeSoda", 573, "ConcurrentSodaManager.java")).v("Initializing SODA for %s", c);
                        final hqg hqgVar = new hqg((byte[]) null);
                        hqgVar.b(a2);
                        nai naiVar = a2.k;
                        if (naiVar == null) {
                            naiVar = nai.a;
                        }
                        if (naiVar.c) {
                            hppVar.f.isPresent();
                            ((lnz) ((lnz) hpp.a.g()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "createAndInitializeSoda", 582, "ConcurrentSodaManager.java")).s("No SodaTransportFactory provided but attempting to upload audios.");
                            natVar = nat.INVALID_CONFIG;
                        } else {
                            Optional empty = Optional.empty();
                            myz myzVar3 = a2.e;
                            if (myzVar3 == null) {
                                myzVar3 = myz.a;
                            }
                            myq myqVar2 = myzVar3.p;
                            if (myqVar2 == null) {
                                myqVar2 = myq.a;
                            }
                            mnx mnxVar2 = mym.b;
                            myqVar2.c(mnxVar2);
                            Object k2 = myqVar2.i.k(mnxVar2.d);
                            if (k2 == null) {
                                ae = mnxVar2.b;
                            } else {
                                ae = mnxVar2.ae(k2);
                            }
                            int C2 = a.C(((mym) ae).d);
                            if (C2 == 0) {
                                C2 = 1;
                            }
                            if (C2 == 3) {
                                ((lnz) ((lnz) hpp.a.f()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "createAndInitializeSoda", 597, "ConcurrentSodaManager.java")).s("Diarization session is being resumed - cancelling timeout.");
                                empty = Optional.of(Long.valueOf(hppVar.a()));
                                hppVar.c();
                                nativeCreateSharedResources = hppVar.l;
                            } else {
                                nativeCreateSharedResources = Soda.nativeCreateSharedResources(hppVar);
                            }
                            Objects.requireNonNull(hqgVar);
                            ofNullable.ifPresent(new Consumer() { // from class: hpj
                                @Override // java.util.function.Consumer
                                public final void accept(Object obj) {
                                    hqg.this.c((hqn) obj);
                                }

                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                    return Consumer$CC.$default$andThen(this, consumer);
                                }
                            });
                            Soda soda = new Soda(hppVar.b, hppVar.c, hppVar.d, nativeCreateSharedResources);
                            soda.m(hpwVar);
                            nat b = nat.b(soda.g(hqgVar.a()).c);
                            if (b == null) {
                                b = nat.NO_ERROR;
                            }
                            ((lnz) ((lnz) hpp.a.f()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "createAndInitializeSoda", 614, "ConcurrentSodaManager.java")).v("Initialized SODA with status: %s", b);
                            if (b != nat.NO_ERROR) {
                                hppVar.d(soda, false);
                            } else {
                                if (C2 != 1) {
                                    hppVar.e.isPresent();
                                    if (empty.isPresent()) {
                                        hppVar.e.get().c(((Long) empty.get()).longValue());
                                    }
                                    hppVar.l = 0L;
                                    hppVar.n = c;
                                    hppVar.o = hpwVar;
                                }
                                synchronized (hppVar.h) {
                                    if (hppVar.i.containsKey(c)) {
                                        ((Map) hppVar.i.get(c)).put(hpwVar, soda);
                                    } else {
                                        HashMap hashMap = new HashMap();
                                        hashMap.put(hpwVar, soda);
                                        hppVar.i.put(c, hashMap);
                                    }
                                }
                            }
                            natVar = b;
                        }
                    }
                }
                hppVar.p.isPresent();
                hppVar.p.get();
                mns createBuilder = nca.a.createBuilder();
                mns createBuilder2 = ncb.a.createBuilder();
                mns createBuilder3 = nbz.a.createBuilder();
                mns createBuilder4 = nbp.a.createBuilder();
                mns createBuilder5 = nbq.a.createBuilder();
                if (!createBuilder5.b.isMutable()) {
                    createBuilder5.o();
                }
                mnz mnzVar = createBuilder5.b;
                nbq nbqVar = (nbq) mnzVar;
                c.getClass();
                nbqVar.b |= 1;
                nbqVar.c = c;
                if (!mnzVar.isMutable()) {
                    createBuilder5.o();
                }
                nbq nbqVar2 = (nbq) createBuilder5.b;
                moo mooVar = nbqVar2.e;
                if (!mooVar.c()) {
                    nbqVar2.e = mnz.mutableCopy(mooVar);
                }
                mmh.addAll(arrayList, nbqVar2.e);
                if (!createBuilder5.b.isMutable()) {
                    createBuilder5.o();
                }
                mnz mnzVar2 = createBuilder5.b;
                nbq nbqVar3 = (nbq) mnzVar2;
                nbqVar3.d = natVar.o;
                nbqVar3.b |= 2;
                if (!mnzVar2.isMutable()) {
                    createBuilder5.o();
                }
                nbq nbqVar4 = (nbq) createBuilder5.b;
                nbqVar4.b |= 4;
                nbqVar4.f = z;
                if (!createBuilder4.b.isMutable()) {
                    createBuilder4.o();
                }
                nbp nbpVar = (nbp) createBuilder4.b;
                nbq nbqVar5 = (nbq) createBuilder5.m();
                nbqVar5.getClass();
                nbpVar.c = nbqVar5;
                nbpVar.b = 1;
                if (!createBuilder3.b.isMutable()) {
                    createBuilder3.o();
                }
                nbz nbzVar = (nbz) createBuilder3.b;
                nbp nbpVar2 = (nbp) createBuilder4.m();
                nbpVar2.getClass();
                nbzVar.c = nbpVar2;
                nbzVar.b = 9;
                if (!createBuilder2.b.isMutable()) {
                    createBuilder2.o();
                }
                ncb ncbVar = (ncb) createBuilder2.b;
                nbz nbzVar2 = (nbz) createBuilder3.m();
                nbzVar2.getClass();
                ncbVar.c = nbzVar2;
                ncbVar.b |= 2;
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                nca ncaVar = (nca) createBuilder.b;
                ncb ncbVar2 = (ncb) createBuilder2.m();
                ncbVar2.getClass();
                ncaVar.c = ncbVar2;
                ncaVar.b |= 1;
                nca ncaVar2 = (nca) createBuilder.m();
                mns createBuilder6 = myd.a.createBuilder();
                if (!createBuilder6.b.isMutable()) {
                    createBuilder6.o();
                }
                myd mydVar = (myd) createBuilder6.b;
                mydVar.b |= 1;
                mydVar.c = "SODA_CLEARCUT";
                mmy byteString = ncaVar2.toByteString();
                if (!createBuilder6.b.isMutable()) {
                    createBuilder6.o();
                }
                myd mydVar2 = (myd) createBuilder6.b;
                mydVar2.b |= 2;
                mydVar2.d = byteString;
                myd mydVar3 = (myd) createBuilder6.m();
            }
            return natVar;
        } else if (!h()) {
            ((lnz) ((lnz) lobVar.h()).j("com/google/android/libraries/assistant/soda/SodaDetectionHandler", "connect", 212, "SodaDetectionHandler.java")).s("Not connecting: SODA not present");
            return nat.UNDEFINED_BEHAVIOR;
        } else if (((hqi) this.f.b()).q()) {
            ((lnz) ((lnz) lobVar.h()).j("com/google/android/libraries/assistant/soda/SodaDetectionHandler", "connect", 219, "SodaDetectionHandler.java")).s("Not connecting: SODA already initialized");
            return nat.DOUBLE_INIT;
        } else {
            if (this.i.isEmpty()) {
                ((lnz) ((lnz) lobVar.h()).j("com/google/android/libraries/assistant/soda/SodaDetectionHandler", "connect", 227, "SodaDetectionHandler.java")).s("SODA resources directory string is empty; skipping the check for the existence of LP");
            } else {
                String[] list2 = new File(this.i).list();
                if (list2 == null || list2.length == 0) {
                    ((lnz) ((lnz) lobVar.g()).j("com/google/android/libraries/assistant/soda/SodaDetectionHandler", "connect", 230, "SodaDetectionHandler.java")).s("Invalid config: empty SODA resources directory");
                    return nat.INVALID_CONFIG;
                }
            }
            ((lnz) ((lnz) lobVar.f()).j("com/google/android/libraries/assistant/soda/SodaDetectionHandler", "connect", 234, "SodaDetectionHandler.java")).s("Initializing SODA");
            mza a3 = a();
            hqg hqgVar2 = new hqg((byte[]) null);
            hqgVar2.b(a3);
            hqn hqnVar2 = this.q;
            if (hqnVar2 != null) {
                hqgVar2.c(hqnVar2);
            }
            if (this.c != null) {
                ((hqi) this.f.b()).m(this.c);
            } else {
                ((lnz) ((lnz) lobVar.h()).j("com/google/android/libraries/assistant/soda/SodaDetectionHandler", "connect", 257, "SodaDetectionHandler.java")).s("No soda callback provided. Events will not be reported back");
            }
            nat b2 = nat.b(((hqi) this.f.b()).g(hqgVar2.a()).c);
            if (b2 == null) {
                b2 = nat.NO_ERROR;
            }
            ((lnz) ((lnz) lobVar.f()).j("com/google/android/libraries/assistant/soda/SodaDetectionHandler", "connect", 263, "SodaDetectionHandler.java")).v("Initialized SODA with status: %s", b2);
            return b2;
        }
    }

    public final String c() {
        mxy mxyVar = this.r;
        if (mxyVar != null) {
            return mxyVar.f;
        }
        return "";
    }

    public final void d() {
        if (this.e) {
            hpp hppVar = this.g;
            String c = c();
            hpw hpwVar = this.c;
            ((lnz) ((lnz) hpp.a.f()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "cancelTimeout", 328, "ConcurrentSodaManager.java")).s("#cancelTimeout");
            synchronized (hppVar.h) {
                hqi b = hppVar.b(c, hpwVar);
                if (b != null) {
                    b.i();
                }
            }
        } else if (g()) {
            ((hqi) this.f.b()).i();
        }
    }

    public final void e(mnj mnjVar) {
        if (this.e) {
            final hpp hppVar = this.g;
            final String c = c();
            final hpw hpwVar = this.c;
            ((lnz) ((lnz) hpp.a.f()).j("com/google/android/libraries/assistant/soda/ConcurrentSodaManager", "scheduleTimeout", 310, "ConcurrentSodaManager.java")).s("#scheduleTimeout");
            synchronized (hppVar.h) {
                qo qoVar = (qo) hppVar.k.get(c);
                if (qoVar != null) {
                    qoVar.c(null);
                }
                hppVar.k.remove(c);
                man manVar = (man) hppVar.j.remove(c);
                hqi b = hppVar.b(c, hpwVar);
                if (b != null) {
                    b.l(mnjVar, new Runnable() { // from class: hpi
                        @Override // java.lang.Runnable
                        public final void run() {
                            hpp.this.e(c, hpwVar);
                        }
                    });
                }
            }
        } else if (g()) {
            ((hqi) this.f.b()).l(mnjVar, new hqa(this, 0));
        }
    }

    public final void f() {
        this.h.a(kwy.d(new hqa(this, 1)));
    }

    public final boolean g() {
        if (h() && ((hqi) this.f.b()).q()) {
            return true;
        }
        return false;
    }

    public final boolean h() {
        return this.f.e();
    }
}
