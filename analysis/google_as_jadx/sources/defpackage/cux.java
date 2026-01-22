package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.as.R;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Predicate$CC;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Predicate;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: cux  reason: default package */
/* loaded from: classes.dex */
public final class cux implements cuf {
    public static final lph a = flc.a;
    public static final lhz b = lhz.M(chz.LAUGHTER, chz.CLAPPING, chz.CHEERING, chz.APPLAUSE, chz.MUSIC);
    private final cvx A;
    private final Optional B;
    private final Optional C;
    private Optional K;
    private volatile boolean L;
    private boolean M;
    private final iru N;
    public final cji c;
    public final cvb d;
    public final Optional e;
    public final cqm f;
    public final Optional g;
    public final maq h;
    public Optional w;
    private final Context x;
    private final cuh y;
    private final cue z;
    private final AtomicBoolean D = new AtomicBoolean(false);
    public final AtomicBoolean i = new AtomicBoolean(false);
    private final AtomicBoolean E = new AtomicBoolean(false);
    public final AtomicReference j = new AtomicReference(Locale.ROOT);
    public final AtomicReference k = new AtomicReference(Locale.ROOT);
    private final AtomicReference F = new AtomicReference(null);
    public final AtomicReference l = new AtomicReference(lmi.a);
    public final HashSet m = new HashSet();
    public final List n = new ArrayList();
    private final List G = new ArrayList();
    private int H = 1;
    public int o = 0;
    public int p = 0;
    public int q = 0;
    public int r = 0;
    public int s = 0;
    public long t = 0;
    public Optional u = Optional.empty();
    public Optional v = Optional.empty();
    private Optional I = Optional.empty();
    private final Optional J = Optional.empty();

    public cux(Context context, cji cjiVar, cuh cuhVar, cue cueVar, cvb cvbVar, iru iruVar, cvx cvxVar, cqm cqmVar, Optional optional, Optional optional2, Optional optional3, Optional optional4, maq maqVar) {
        Optional.empty();
        this.K = Optional.empty();
        this.L = true;
        this.M = false;
        this.w = Optional.empty();
        this.x = context;
        this.c = cjiVar;
        this.y = cuhVar;
        this.z = cueVar;
        this.d = cvbVar;
        this.N = iruVar;
        this.A = cvxVar;
        this.f = cqmVar;
        this.g = optional;
        this.e = optional2;
        this.B = optional3;
        this.C = optional4;
        this.h = new hsx(maqVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04cd  */
    /* JADX WARN: Type inference failed for: r0v41, types: [java.util.Collection, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final cvv l() {
        boolean z;
        mzw mzwVar;
        moo mooVar;
        String str;
        mzw mzwVar2;
        naf nafVar;
        mzw mzwVar3;
        moo mooVar2;
        String str2;
        boolean z2;
        moo<mzq> mooVar3;
        String str3;
        boolean z3;
        Optional optional;
        Optional optional2;
        Duration duration;
        Duration duration2;
        lgq lgqVar;
        Optional optional3;
        Optional optional4;
        cvv cvvVar;
        lgl lglVar;
        int i;
        int i2;
        moo mooVar4;
        boolean z4;
        Duration duration3;
        mzk mzkVar;
        mzk mzkVar2;
        cvx cvxVar = this.A;
        mzz mzzVar = cvxVar.c;
        int i3 = mzzVar.b;
        if (i3 == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            mooVar = ((mzk) mzzVar.c).c;
        } else {
            if (i3 == 2) {
                mzwVar = (mzw) mzzVar.c;
            } else {
                mzwVar = mzw.a;
            }
            mooVar = mzwVar.c;
        }
        if (!mooVar.isEmpty()) {
            str = ((String) mooVar.get(0)).trim();
        } else {
            str = "";
        }
        if (!cvxVar.g() && !cvxVar.e() && !cvxVar.f()) {
            cvvVar = new cvv(str, Optional.empty(), Optional.empty());
        } else {
            if (z) {
                mzz mzzVar2 = cvxVar.c;
                if (mzzVar2.b == 1) {
                    mzkVar2 = (mzk) mzzVar2.c;
                } else {
                    mzkVar2 = mzk.a;
                }
                nafVar = mzkVar2.f;
                if (nafVar == null) {
                    nafVar = naf.a;
                }
            } else {
                mzz mzzVar3 = cvxVar.c;
                if (mzzVar3.b == 2) {
                    mzwVar2 = (mzw) mzzVar3.c;
                } else {
                    mzwVar2 = mzw.a;
                }
                nafVar = mzwVar2.e;
                if (nafVar == null) {
                    nafVar = naf.a;
                }
            }
            if (z) {
                mzz mzzVar4 = cvxVar.c;
                if (mzzVar4.b == 1) {
                    mzkVar = (mzk) mzzVar4.c;
                } else {
                    mzkVar = mzk.a;
                }
                mooVar2 = mzkVar.d;
            } else {
                mzz mzzVar5 = cvxVar.c;
                if (mzzVar5.b == 2) {
                    mzwVar3 = (mzw) mzzVar5.c;
                } else {
                    mzwVar3 = mzw.a;
                }
                mooVar2 = mzwVar3.d;
            }
            Duration plusMillis = lxt.a(nafVar.c).plusMillis(cvxVar.k);
            Duration plusMillis2 = lxt.a(nafVar.d).plusMillis(cvxVar.k);
            lpe lpeVar = (lpe) ((lpe) cvx.a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser", "getFusedResult", 314, "TimelineFuser.java");
            Long valueOf = Long.valueOf(plusMillis.toMillis());
            Long valueOf2 = Long.valueOf(plusMillis2.toMillis());
            if (true != z) {
                str2 = "partial";
            } else {
                str2 = "final";
            }
            lpeVar.L("[EC-DEBUG]: getStyledFusedResult(): [%d-%d] asrText[%s]: %s", valueOf, valueOf2, str2, str);
            String str4 = cvxVar.c.f;
            boolean isEmpty = str.isEmpty();
            Optional empty = Optional.empty();
            Optional empty2 = Optional.empty();
            if (z) {
                int length = str.length();
                if (cvxVar.g() && !cvxVar.e.isEmpty() && !cvxVar.g.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    HashSet hashSet = new HashSet();
                    synchronized (cvxVar.j) {
                        Iterator it = cvxVar.e.iterator();
                        optional = empty;
                        int i4 = 0;
                        int i5 = 0;
                        int i6 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                Iterator it2 = it;
                                ced cedVar = (ced) it.next();
                                if (cvx.c(cedVar)) {
                                    optional2 = empty2;
                                    z2 = z;
                                    if (i4 == cvxVar.g.size()) {
                                        mooVar3 = mooVar2;
                                        str3 = str4;
                                        z3 = isEmpty;
                                        break;
                                    }
                                    int i7 = i5;
                                    int i8 = i6;
                                    while (i7 < mooVar2.size() && i7 < ((Integer) cvxVar.g.get(i4)).intValue()) {
                                        i7++;
                                        i8 = Math.min(i8 + ((String) ((mzq) mooVar2.get(i7)).c.get(0)).length() + 1, length);
                                        str4 = str4;
                                    }
                                    String str5 = str4;
                                    if (i7 == ((Integer) cvxVar.g.get(i4)).intValue()) {
                                        cvxVar.b(arrayList, cedVar, i8, hashSet);
                                        duration3 = plusMillis;
                                        mooVar4 = mooVar2;
                                        z4 = isEmpty;
                                        ((lpe) ((lpe) cvx.a.c()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser", "calculateOverlappingVocalBurstPositionsInFinalResult", 475, "TimelineFuser.java")).K("[EC-DEBUG]: update final vocal burst position %s[%d][%d]", cedVar.a, Integer.valueOf(i7), Integer.valueOf(i8));
                                    } else {
                                        mooVar4 = mooVar2;
                                        z4 = isEmpty;
                                        duration3 = plusMillis;
                                        if (i7 < ((Integer) cvxVar.g.get(i4)).intValue()) {
                                            if (((Duration) cedVar.c.get()).compareTo(plusMillis2.plus(cvx.b)) < 0) {
                                                cvxVar.b(arrayList, cedVar, length, hashSet);
                                                ((lpe) ((lpe) cvx.a.c()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser", "calculateOverlappingVocalBurstPositionsInFinalResult", 488, "TimelineFuser.java")).v("[EC-DEBUG]: update final vocal burst position %s in the end", cedVar.a);
                                            }
                                        }
                                    }
                                    i4++;
                                    i6 = i8;
                                    i5 = i7;
                                    empty2 = optional2;
                                    it = it2;
                                    z = z2;
                                    str4 = str5;
                                    plusMillis = duration3;
                                    mooVar2 = mooVar4;
                                    isEmpty = z4;
                                } else {
                                    it = it2;
                                }
                            } else {
                                z2 = z;
                                mooVar3 = mooVar2;
                                str3 = str4;
                                z3 = isEmpty;
                                optional2 = empty2;
                                break;
                            }
                        }
                        duration = plusMillis;
                    }
                    lgqVar = lgq.j(arrayList);
                } else {
                    z2 = z;
                    mooVar3 = mooVar2;
                    str3 = str4;
                    z3 = isEmpty;
                    optional = empty;
                    optional2 = empty2;
                    duration = plusMillis;
                    int i9 = lgq.d;
                    lgqVar = lmc.a;
                }
            } else {
                z2 = z;
                mooVar3 = mooVar2;
                str3 = str4;
                z3 = isEmpty;
                optional = empty;
                optional2 = empty2;
                duration = plusMillis;
                int length2 = str.length();
                if (cvxVar.g() && !cvxVar.e.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    HashSet hashSet2 = new HashSet();
                    cvxVar.g.clear();
                    synchronized (cvxVar.j) {
                        if (z3) {
                            for (ced cedVar2 : cvxVar.e) {
                                if (cvx.c(cedVar2)) {
                                    cvxVar.b(arrayList2, cedVar2, 0, hashSet2);
                                    cvxVar.g.add(0);
                                }
                            }
                            lgqVar = lgq.j(arrayList2);
                        } else {
                            int i10 = 0;
                            int i11 = 0;
                            int i12 = 0;
                            for (mzq mzqVar : mooVar3) {
                                if (i10 >= cvxVar.e.size()) {
                                    break;
                                }
                                Duration duration4 = duration;
                                Duration plus = Duration.ofMillis(mzqVar.d).plus(duration4);
                                while (i10 < cvxVar.e.size()) {
                                    ced cedVar3 = (ced) cvxVar.e.get(i10);
                                    if (((Duration) cedVar3.c.get()).compareTo(plus) > 0) {
                                        break;
                                    }
                                    if (cvx.c(cedVar3)) {
                                        cvxVar.b(arrayList2, cedVar3, i12, hashSet2);
                                        cvxVar.g.add(Integer.valueOf(i11));
                                    }
                                    i10++;
                                }
                                i11++;
                                i12 = Math.min(i12 + ((String) mzqVar.c.get(0)).length() + 1, length2);
                                duration = duration4;
                            }
                            duration2 = duration;
                            while (i10 < cvxVar.e.size()) {
                                ced cedVar4 = (ced) cvxVar.e.get(i10);
                                if (cvx.c(cedVar4)) {
                                    cvxVar.b(arrayList2, cedVar4, length2, hashSet2);
                                    cvxVar.g.add(Integer.valueOf(i11));
                                }
                                i10++;
                            }
                            lgqVar = lgq.j(arrayList2);
                        }
                    }
                } else {
                    duration2 = duration;
                    int i13 = lgq.d;
                    lgqVar = lmc.a;
                }
                if (lgqVar.isEmpty()) {
                    optional3 = Optional.of(lgqVar);
                } else {
                    optional3 = optional2;
                }
                if (cvxVar.f() && !z3 && !mooVar3.isEmpty() && lxt.a(cvxVar.d.b.b).plusMillis(cvxVar.l).equals(duration2) && Locale.forLanguageTag(str3).equals(Locale.US)) {
                    lglVar = new lgl();
                    int i14 = 0;
                    for (i = 0; i < cvxVar.d.b.d.size(); i++) {
                        cdo cdoVar = cvxVar.d;
                        if (i >= 0 && i < cdoVar.b.d.size()) {
                            int i15 = 0;
                            for (int i16 = 0; i16 < ((ncd) cdoVar.b.d.get(i)).d.size(); i16++) {
                                i15 += ((String) ((ncd) cdoVar.b.d.get(i)).d.get(i16)).length() + 1;
                            }
                            i2 = i15 - 1;
                        } else {
                            i2 = 0;
                        }
                        int i17 = i14 + i2;
                        if (i17 > str.length()) {
                            ((lpe) ((lpe) cvx.a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser", "getStyledFusedResult", 405, "TimelineFuser.java")).M("[EC-DEBUG]: arousal: %f, threshold: %f, segment=[%d,%d], out of index with asrText.length() = %d", Float.valueOf(cvxVar.d.c(i)), Float.valueOf(cvxVar.a()), Integer.valueOf(i14), Integer.valueOf(i17), Integer.valueOf(str.length()));
                        } else {
                            ((lpe) ((lpe) cvx.a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser", "getStyledFusedResult", 415, "TimelineFuser.java")).M("[EC-DEBUG]: arousal: %f, threshold: %f, segment=[%d,%d], string = %s", Float.valueOf(cvxVar.d.c(i)), Float.valueOf(cvxVar.a()), Integer.valueOf(i14), Integer.valueOf(i17), str.substring(i14, i17));
                            if (cvxVar.d.c(i) >= cvxVar.a()) {
                                lglVar.h(new chd(i14, i17));
                            }
                            i14 += i2 + 1;
                        }
                    }
                    if (!lglVar.f().isEmpty() && str.length() == i14 - 1) {
                        optional4 = Optional.of(lglVar.f());
                        cvv cvvVar2 = new cvv(str, optional3, optional4);
                        if (z2) {
                            synchronized (cvxVar.j) {
                                cvx.h(cvxVar.e, plusMillis2.plus(cvx.b));
                                cvxVar.g.clear();
                            }
                            cvxVar.c = mzz.a;
                        }
                        cvvVar = cvvVar2;
                    }
                }
                optional4 = optional;
                cvv cvvVar22 = new cvv(str, optional3, optional4);
                if (z2) {
                }
                cvvVar = cvvVar22;
            }
            duration2 = duration;
            if (lgqVar.isEmpty()) {
            }
            if (cvxVar.f()) {
                lglVar = new lgl();
                int i142 = 0;
                while (i < cvxVar.d.b.d.size()) {
                }
                if (!lglVar.f().isEmpty()) {
                    optional4 = Optional.of(lglVar.f());
                    cvv cvvVar222 = new cvv(str, optional3, optional4);
                    if (z2) {
                    }
                    cvvVar = cvvVar222;
                }
            }
            optional4 = optional;
            cvv cvvVar2222 = new cvv(str, optional3, optional4);
            if (z2) {
            }
            cvvVar = cvvVar2222;
        }
        if (!cvvVar.b.isEmpty() && !((lgq) cvvVar.b.get()).isEmpty()) {
            Optional optional5 = cvvVar.b;
            if (optional5.isEmpty()) {
                optional5 = Optional.empty();
            } else {
                int size = ((lgq) optional5.get()).size();
                if (size != 0 && ((cht) ((lgq) optional5.get()).get(0)).b == 0 && ((cht) ((lgq) optional5.get()).get(0)).a.equals(this.F.get())) {
                    optional5 = size == 1 ? Optional.empty() : Optional.of((lgq) Collection.EL.stream(optional5.get()).skip(1L).collect(led.a));
                }
            }
            if (!optional5.isPresent() || ((lgq) optional5.get()).size() != ((lgq) cvvVar.b.get()).size()) {
                return new cvv(cvvVar.a, optional5, cvvVar.c);
            }
        }
        return cvvVar;
    }

    private static mzz m(mzz mzzVar, long j, long j2) {
        boolean z;
        mzw mzwVar;
        naf nafVar;
        mzw mzwVar2;
        mzw mzwVar3;
        mzk mzkVar;
        mzk mzkVar2;
        long j3 = j - j2;
        if (j3 != 0) {
            int i = mzzVar.b;
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                nafVar = ((mzk) mzzVar.c).f;
                if (nafVar == null) {
                    nafVar = naf.a;
                }
            } else {
                if (i == 2) {
                    mzwVar = (mzw) mzzVar.c;
                } else {
                    mzwVar = mzw.a;
                }
                nafVar = mzwVar.e;
                if (nafVar == null) {
                    nafVar = naf.a;
                }
            }
            long j4 = j3 * 1000;
            long j5 = nafVar.c + j4;
            long j6 = nafVar.d + j4;
            mnu mnuVar = (mnu) mzzVar.toBuilder();
            if (z) {
                if (mzzVar.b == 1) {
                    mzkVar = (mzk) mzzVar.c;
                } else {
                    mzkVar = mzk.a;
                }
                mnu mnuVar2 = (mnu) mzkVar.toBuilder();
                if (mzzVar.b == 1) {
                    mzkVar2 = (mzk) mzzVar.c;
                } else {
                    mzkVar2 = mzk.a;
                }
                naf nafVar2 = mzkVar2.f;
                if (nafVar2 == null) {
                    nafVar2 = naf.a;
                }
                mns builder = nafVar2.toBuilder();
                if (!builder.b.isMutable()) {
                    builder.o();
                }
                mnz mnzVar = builder.b;
                naf nafVar3 = (naf) mnzVar;
                nafVar3.b |= 4;
                nafVar3.c = j5;
                if (!mnzVar.isMutable()) {
                    builder.o();
                }
                naf nafVar4 = (naf) builder.b;
                nafVar4.b |= 16;
                nafVar4.d = j6;
                naf nafVar5 = (naf) builder.m();
                if (!mnuVar2.b.isMutable()) {
                    mnuVar2.o();
                }
                mzk mzkVar3 = (mzk) mnuVar2.b;
                nafVar5.getClass();
                mzkVar3.f = nafVar5;
                mzkVar3.b |= 128;
                mzk mzkVar4 = (mzk) mnuVar2.m();
                if (!mnuVar.b.isMutable()) {
                    mnuVar.o();
                }
                mzz mzzVar2 = (mzz) mnuVar.b;
                mzkVar4.getClass();
                mzzVar2.c = mzkVar4;
                mzzVar2.b = 1;
            } else {
                if (mzzVar.b == 2) {
                    mzwVar2 = (mzw) mzzVar.c;
                } else {
                    mzwVar2 = mzw.a;
                }
                mnu mnuVar3 = (mnu) mzwVar2.toBuilder();
                if (mzzVar.b == 2) {
                    mzwVar3 = (mzw) mzzVar.c;
                } else {
                    mzwVar3 = mzw.a;
                }
                naf nafVar6 = mzwVar3.e;
                if (nafVar6 == null) {
                    nafVar6 = naf.a;
                }
                mns builder2 = nafVar6.toBuilder();
                if (!builder2.b.isMutable()) {
                    builder2.o();
                }
                mnz mnzVar2 = builder2.b;
                naf nafVar7 = (naf) mnzVar2;
                nafVar7.b |= 4;
                nafVar7.c = j5;
                if (!mnzVar2.isMutable()) {
                    builder2.o();
                }
                naf nafVar8 = (naf) builder2.b;
                nafVar8.b |= 16;
                nafVar8.d = j6;
                naf nafVar9 = (naf) builder2.m();
                if (!mnuVar3.b.isMutable()) {
                    mnuVar3.o();
                }
                mzw mzwVar4 = (mzw) mnuVar3.b;
                nafVar9.getClass();
                mzwVar4.e = nafVar9;
                mzwVar4.b |= 2;
                mzw mzwVar5 = (mzw) mnuVar3.m();
                if (!mnuVar.b.isMutable()) {
                    mnuVar.o();
                }
                mzz mzzVar3 = (mzz) mnuVar.b;
                mzwVar5.getClass();
                mzzVar3.c = mzwVar5;
                mzzVar3.b = 2;
            }
            return (mzz) mnuVar.m();
        }
        return mzzVar;
    }

    private final void n(int i, String str, boolean z, cvv cvvVar) {
        boolean z2;
        this.C.isPresent();
        boolean isEmpty = TextUtils.isEmpty(str);
        cho h = chu.h();
        if (!isEmpty && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        h.d(z2);
        h.e(str);
        h.f(i);
        h.g(Optional.of(j()));
        h.c(cvvVar.c);
        h.a = cvvVar.b;
        chp b2 = h.b();
        boolean z3 = !z;
        if (this.N.c(b2) == 2) {
            this.y.a(b2);
            if (this.c.O()) {
                this.E.set(TextUtils.isEmpty(str));
                int length = str.length();
                Optional optional = cvvVar.b;
                if (!z) {
                    if (optional.isEmpty()) {
                        this.F.set(null);
                    } else {
                        int size = ((lgq) optional.get()).size() - 1;
                        if (((cht) ((lgq) optional.get()).get(size)).b != length) {
                            this.F.set(null);
                        } else {
                            this.F.set(((cht) ((lgq) optional.get()).get(size)).a);
                        }
                    }
                }
            }
            this.I = Optional.empty();
            if (!isEmpty && !z) {
                this.p += str.length();
                cvvVar.b.ifPresent(new Consumer(this) { // from class: cup
                    public final /* synthetic */ cux a;

                    {
                        this.a = this;
                    }

                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        if (r2 != 0) {
                            this.a.s += ((lgq) obj).size();
                            return;
                        }
                        this.a.r += ((lgq) obj).size();
                    }

                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        if (r2 != 0) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                cvvVar.c.ifPresent(new Consumer(this) { // from class: cup
                    public final /* synthetic */ cux a;

                    {
                        this.a = this;
                    }

                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        if (r2 != 0) {
                            this.a.s += ((lgq) obj).size();
                            return;
                        }
                        this.a.r += ((lgq) obj).size();
                    }

                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        if (r2 != 0) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            }
        }
        this.L = z3;
    }

    private final void o(Locale locale, boolean z) {
        this.h.execute(new cut(this, locale, z, 0));
    }

    private final boolean p() {
        if (this.c.O() && this.c.ag() && this.A.g() && !this.i.get() && ((Locale) this.j.get()).equals(Locale.US)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x013b, code lost:
        if (r6.c < 0) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0151, code lost:
        if (r6.c >= 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0153, code lost:
        r19.w.ifPresent(new defpackage.cur(r20, r5, 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x015d, code lost:
        return;
     */
    /* JADX WARN: Type inference failed for: r0v11, types: [cqn, java.lang.Object] */
    @Override // defpackage.dza
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(dyz dyzVar, mzz mzzVar) {
        Optional empty;
        mzw mzwVar;
        boolean isEmpty = TextUtils.isEmpty(dyzVar.a);
        if (!isEmpty || !this.L) {
            cvb cvbVar = this.d;
            if (cvbVar.e.c.get()) {
                if (!TextUtils.isEmpty(dyzVar.a)) {
                    cvbVar.i.d();
                }
                cvbVar.g = !dyzVar.b;
                if (!dyzVar.b && cvbVar.f) {
                    ((lpe) ((lpe) cvb.a.f()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsModelsStateMachine", "update", 98, "CaptionsModelsStateMachine.java")).t("Forcing ASR restart (final event observed following the %d minutes timeout)", cvbVar.b.k());
                    cvbVar.d(cvbVar.e);
                }
                lph lphVar = a;
                ((lpe) ((lpe) ((lpe) lphVar.f()).g(2, TimeUnit.MINUTES)).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl", "onAsrResult", 223, "CaptionsEventFuserImpl.java")).s("onAsrResult(): receive ASR result in EC flow");
                Optional optional = dyzVar.c;
                optional.isPresent();
                if (((Long) optional.get()).longValue() >= 5000) {
                    ((lpe) ((lpe) ((lpe) lphVar.h()).g(2, TimeUnit.MINUTES)).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl", "onAsrResult", 228, "CaptionsEventFuserImpl.java")).v("onAsrResult(): ASR latency %d millis exceeded the limit", optional.get());
                }
                ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl", "onAsrResult", 231, "CaptionsEventFuserImpl.java")).v("onAsrResult(): detected ASR latency of: %d millis", optional.get());
                this.C.isPresent();
                this.t += ((Long) optional.get()).longValue();
                this.q++;
                String str = mzzVar.f;
                if (this.c.O() && this.A.f() && !this.i.get() && ((Locale) this.j.get()).equals(Locale.US) && Locale.forLanguageTag(str).equals(Locale.US)) {
                    cvx cvxVar = this.A;
                    mzz m = m(mzzVar, cvxVar.k, cvxVar.l);
                    int i = m.b;
                    if (i == 1) {
                        naf nafVar = ((mzk) m.c).f;
                        if (nafVar == null) {
                            nafVar = naf.a;
                        }
                    } else {
                        if (i == 2) {
                            mzwVar = (mzw) m.c;
                        } else {
                            mzwVar = mzw.a;
                        }
                        naf nafVar2 = mzwVar.e;
                        if (nafVar2 == null) {
                            nafVar2 = naf.a;
                        }
                    }
                }
                boolean z = dyzVar.b;
                String str2 = dyzVar.a;
                if (this.v.isPresent()) {
                    try {
                        str2 = this.v.get().b(str2, z);
                    } catch (Throwable th) {
                        ((lpe) ((lpe) ((lpe) a.h()).i(th)).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl", "onAsrResult", (char) 259, "CaptionsEventFuserImpl.java")).s("onAsrResult(): error while punctuating text");
                    }
                } else {
                    Instant now = Instant.now();
                    if (this.K.isPresent() && this.u.isPresent()) {
                        str2 = ((csx) this.u.get()).a(str2, (String) this.K.get());
                    }
                    ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl", "onAsrResult", 264, "CaptionsEventFuserImpl.java")).u("onAsrResult(): Flicker reduce run duration: %s ms", Duration.between(now, Instant.now()).toMillis());
                    if (z) {
                        empty = Optional.of(str2);
                    } else {
                        empty = Optional.empty();
                    }
                    this.K = empty;
                }
                if (this.i.get()) {
                    this.h.execute(new cut(this, str2, z, 1));
                } else if (this.c.O()) {
                    this.A.c = mzzVar;
                    cvv l = l();
                    n(this.H, l.a, z, l);
                } else {
                    n(this.H, str2, z, new cvv("", Optional.empty(), Optional.empty()));
                }
                if (!isEmpty && !z) {
                    this.H++;
                    ((lpe) ((lpe) a.c()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl", "onAsrResult", 289, "CaptionsEventFuserImpl.java")).s("onAsrResult(): Final recognition event was received");
                    return;
                }
                return;
            }
            ((lpe) ((lpe) cvb.a.c()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsModelsStateMachine", "update", 86, "CaptionsModelsStateMachine.java")).s("canProcessAsrRecognitionEvent(): ASR result reported after ASR was turned off.");
        }
    }

    @Override // defpackage.cdp
    public final void aU(cdo cdoVar, mzz mzzVar) {
        boolean z;
        if (mzzVar != null) {
            ((lpe) ((lpe) ((lpe) a.f()).g(2, TimeUnit.MINUTES)).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl", "onEmotionResult", 479, "CaptionsEventFuserImpl.java")).s("onEmotionResult(): receive emotion recognition result");
            cvx cvxVar = this.A;
            mzz m = m(mzzVar, cvxVar.l, cvxVar.k);
            cvx cvxVar2 = this.A;
            cvxVar2.c = m;
            cvxVar2.d = cdoVar;
            if (mzzVar.b == 1) {
                z = true;
            } else {
                z = false;
            }
            cvv l = l();
            n(this.H, l.a, !z, l);
            if (z) {
                this.H++;
            }
        }
    }

    @Override // defpackage.cdp
    public final void b(cdn cdnVar) {
        int i;
        int i2 = cdnVar.a;
        if (i2 == 0) {
            i = 35;
        } else {
            int i3 = i2 - 1;
            i = i3 != 0 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? 30 : 29 : 28 : 27 : 26;
        }
        this.y.b(new cug("Error running Emotion Recognition", cdnVar, i));
    }

    @Override // defpackage.dza
    public final void c(dzj dzjVar) {
        Locale d;
        if (!this.D.get()) {
            if (!this.d.e.c.get()) {
                ((lpe) ((lpe) cvb.a.c()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsModelsStateMachine", "update", 111, "CaptionsModelsStateMachine.java")).s("canProcessLangIdRecognitionEvent(): Lang id result reported after ASR was turned off.");
            } else {
                dzi dziVar = dzjVar.b;
                if (dziVar == dzi.SWITCH_ERROR) {
                    ((lpe) ((lpe) a.g()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl", "onLangIdRecognitionEvent", 318, "CaptionsEventFuserImpl.java")).v("onLangIdRecognitionEvent(): ASR switch failed, resources for locale %s are corrupted.", dzjVar.a);
                    return;
                }
                if (dziVar != dzi.SWITCH_SKIPPED_NO_LP && dziVar != dzi.NO_SWITCH_NOT_DOWNLOADED) {
                    d = dzjVar.a;
                } else {
                    d = clu.d(dzjVar.a, this.x.getResources().getConfiguration().getLocales(), this.c);
                }
                this.B.ifPresent(new cur(d, dziVar, 0));
                if (dziVar == dzi.SWITCH_SUCCEEDED) {
                    o(d, false);
                    return;
                }
                return;
            }
        }
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl", "onLangIdRecognitionEvent", 309, "CaptionsEventFuserImpl.java")).v("onLangIdRecognitionEvent(): got locale %s but was ignored.", dzjVar.a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.D.set(true);
        cvb cvbVar = this.d;
        cvbVar.e.g.set(false);
        cvbVar.a();
        if (this.c.O()) {
            cvx cvxVar = this.A;
            cvxVar.c = mzz.a;
            cvxVar.d = cdo.d();
            cvxVar.e.clear();
            cvxVar.g.clear();
            cvxVar.h = Duration.ZERO;
        }
        this.h.execute(new Runnable() { // from class: cuq
            @Override // java.lang.Runnable
            public final void run() {
                cux.this.k();
            }
        });
    }

    @Override // defpackage.cef
    public final void d(ceb cebVar) {
        this.y.b(new cug("Error running Sound Recognition", cebVar, cug.a(cebVar.a)));
        this.z.a(cebVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0381 A[Catch: all -> 0x04ad, TryCatch #1 {, blocks: (B:81:0x0209, B:82:0x020d, B:84:0x0214, B:86:0x0226, B:88:0x0242, B:90:0x02fa, B:91:0x0305, B:93:0x030d, B:94:0x0318, B:100:0x037b, B:102:0x0381, B:103:0x03aa, B:95:0x0322, B:97:0x032a, B:99:0x0375, B:98:0x035a, B:105:0x03d2), top: B:152:0x0209 }] */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03aa A[Catch: all -> 0x04ad, TryCatch #1 {, blocks: (B:81:0x0209, B:82:0x020d, B:84:0x0214, B:86:0x0226, B:88:0x0242, B:90:0x02fa, B:91:0x0305, B:93:0x030d, B:94:0x0318, B:100:0x037b, B:102:0x0381, B:103:0x03aa, B:95:0x0322, B:97:0x032a, B:99:0x0375, B:98:0x035a, B:105:0x03d2), top: B:152:0x0209 }] */
    /* JADX WARN: Type inference failed for: r3v46, types: [java.lang.Object, cua] */
    @Override // defpackage.cef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(cee ceeVar) {
        boolean z;
        ced cedVar;
        int i;
        lph lphVar = a;
        ((lpe) ((lpe) ((lpe) lphVar.f()).g(2, TimeUnit.MINUTES)).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl", "onSoundRecognitionEvent", 349, "CaptionsEventFuserImpl.java")).s("onSoundRecognitionEvent(): receive sound recognition result in EC flow");
        if (this.e.isPresent() && !this.M && this.e.get().b(ceeVar)) {
            this.M = true;
            this.y.c(cui.a);
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsEventFuserImpl", "onSoundRecognitionEvent", 358, "CaptionsEventFuserImpl.java")).s("onSoundRecognitionEvent(): CALL_ANSWERED event is identified and reported");
        }
        if (p()) {
            final cvx cvxVar = this.A;
            if (cvxVar.g() && !ceeVar.a.isEmpty()) {
                Object obj = cvxVar.j;
                Optional empty = Optional.empty();
                synchronized (obj) {
                    lnr listIterator = ceeVar.a.listIterator();
                    while (true) {
                        if (!listIterator.hasNext()) {
                            break;
                        }
                        ced cedVar2 = (ced) listIterator.next();
                        if (!cedVar2.a.equals(chz.SPEECH) && !((Boolean) cedVar2.j.orElse(true)).booleanValue()) {
                            empty = Optional.of(cedVar2);
                            break;
                        }
                    }
                    empty.ifPresent(new Consumer() { // from class: cvu
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj2) {
                            cvx cvxVar2 = cvx.this;
                            ced cedVar3 = (ced) obj2;
                            if (cvxVar2.e.isEmpty()) {
                                ((lpe) ((lpe) cvx.a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser", "addSoundRecognitionResult", 208, "TimelineFuser.java")).L("[EC-DEBUG]: addSoundRecognitionResult(): add sound result:[%d-%d] %s(%f)", Long.valueOf(((Duration) cedVar3.c.get()).toMillis()), Long.valueOf(((Duration) cedVar3.d.get()).toMillis()), cedVar3.a, Float.valueOf(cedVar3.b));
                                cvxVar2.e.add(cedVar3);
                                return;
                            }
                            ced cedVar4 = (ced) hgz.v(cvxVar2.e);
                            if (cedVar4.a.equals(cedVar3.a)) {
                                if (((Duration) cedVar4.d.get()).equals(cedVar3.c.get())) {
                                    ((lpe) ((lpe) cvx.a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser", "addSoundRecognitionResult", 222, "TimelineFuser.java")).P("[EC-DEBUG]: addSoundRecognitionResult(): merge sound previous result:[%d-%d] %s(%f), current result:[%d-%d] %s(%f)", Long.valueOf(((Duration) cedVar4.c.get()).toMillis()), Long.valueOf(((Duration) cedVar4.d.get()).toMillis()), cedVar4.a, Float.valueOf(cedVar4.b), Long.valueOf(((Duration) cedVar3.c.get()).toMillis()), Long.valueOf(((Duration) cedVar3.d.get()).toMillis()), cedVar3.a, Float.valueOf(cedVar3.b));
                                    cec cecVar = new cec(null);
                                    cecVar.g(cedVar3.a);
                                    cecVar.i(cedVar3.b);
                                    cecVar.k((Duration) cedVar4.c.get());
                                    cecVar.b((Duration) cedVar3.d.get());
                                    cecVar.h((Float) cedVar3.e.get());
                                    cecVar.j((Integer) cedVar3.f.get());
                                    cecVar.d((Integer) cedVar3.g.get());
                                    cecVar.f((Boolean) cedVar3.h.get());
                                    cecVar.l((Boolean) cedVar3.i.get());
                                    cecVar.e((Boolean) cedVar3.j.get());
                                    cecVar.c(Integer.valueOf(((Integer) cedVar4.k.orElse(1)).intValue() + 1));
                                    ced a2 = cecVar.a();
                                    ((lpe) ((lpe) cvx.a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser", "addSoundRecognitionResult", 248, "TimelineFuser.java")).L("[EC-DEBUG]: addSoundRecognitionResult(): merge sound result:[%d-%d] %s(%f)", Long.valueOf(((Duration) a2.c.get()).toMillis()), Long.valueOf(((Duration) a2.d.get()).toMillis()), a2.a, Float.valueOf(a2.b));
                                    List list = cvxVar2.e;
                                    list.set(list.size() - 1, a2);
                                    return;
                                }
                            }
                            ((lpe) ((lpe) cvx.a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser", "addSoundRecognitionResult", 258, "TimelineFuser.java")).L("[EC-DEBUG]: addSoundRecognitionResult(): add sound result:[%d-%d] %s(%f)", Long.valueOf(((Duration) cedVar3.c.get()).toMillis()), Long.valueOf(((Duration) cedVar3.d.get()).toMillis()), cedVar3.a, Float.valueOf(cedVar3.b));
                            cvxVar2.e.add(cedVar3);
                        }

                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                            return Consumer$CC.$default$andThen(this, consumer);
                        }
                    });
                }
                if (empty.isPresent()) {
                    cvv l = l();
                    if (!TextUtils.isEmpty(l.a) || l.b.isPresent()) {
                        n(this.H, l.a, true, l);
                    }
                }
            }
        }
        cvb cvbVar = this.d;
        lgq lgqVar = ceeVar.a;
        int size = lgqVar.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                chz chzVar = ((ced) lgqVar.get(i2)).a;
                i2++;
                if (chzVar == chz.SPEECH) {
                    cvbVar.c();
                    cvbVar.h.d();
                    cvbVar.i.b();
                    if (cvbVar.i.e()) {
                        z = true;
                    } else {
                        lgq lgqVar2 = ceeVar.a;
                        int size2 = lgqVar2.size();
                        int i3 = 0;
                        while (i3 < size2) {
                            boolean booleanValue = ((Boolean) ((ced) lgqVar2.get(i3)).j.orElse(true)).booleanValue();
                            i3++;
                            if (booleanValue) {
                                ((lpe) ((lpe) cvb.a.c()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/CaptionsModelsStateMachine", "update", 148, "CaptionsModelsStateMachine.java")).s("[EC-DEBUG]: AS event comes with speech event");
                            }
                        }
                        z = true;
                    }
                }
            } else {
                chx chxVar = cvbVar.h;
                if (!chxVar.e()) {
                    chxVar.b();
                    if (cvbVar.h.e()) {
                        cvbVar.b();
                    }
                }
            }
        }
        cvbVar.i.a();
        z = true;
        if (this.c.T() && z) {
            if (!p() || !this.E.get()) {
                Locale e = clu.e(j());
                String u = ws.u(this.x, e, R.string.captions_non_transcribable_speech_format, ((Locale) this.j.get()).getDisplayLanguage(e));
                cho h = chu.h();
                h.d(true);
                h.e(u);
                h.f(this.H);
                chp b2 = h.b();
                if (this.N.c(b2) == 2) {
                    this.y.a(b2);
                }
            }
        } else if (z && this.c.ag() && this.L && this.A.e() && !ceeVar.a.isEmpty()) {
            cvx cvxVar2 = this.A;
            lgq lgqVar3 = ceeVar.a;
            Optional empty2 = Optional.empty();
            lgq lgqVar4 = (lgq) Collection.EL.stream(lgqVar3).filter(new Predicate() { // from class: cuu
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    return Predicate$CC.$default$and(this, predicate);
                }

                public final /* synthetic */ Predicate negate() {
                    return Predicate$CC.$default$negate(this);
                }

                public final /* synthetic */ Predicate or(Predicate predicate) {
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj2) {
                    ced cedVar3 = (ced) obj2;
                    lph lphVar2 = cux.a;
                    if (cedVar3.j.isPresent() && ((Boolean) cedVar3.j.get()).booleanValue()) {
                        return true;
                    }
                    if (!cedVar3.j.isEmpty()) {
                        return false;
                    }
                    if (cux.b.contains(cedVar3.a)) {
                        return true;
                    }
                    return false;
                }
            }).collect(led.a);
            lgl lglVar = new lgl();
            synchronized (cvxVar2.j) {
                lnr listIterator2 = lgqVar4.listIterator();
                while (listIterator2.hasNext()) {
                    ced cedVar3 = (ced) listIterator2.next();
                    String c = cedVar3.c();
                    if (cvxVar2.f.containsKey(c)) {
                        if (((Duration) ((ced) cvxVar2.f.get(c)).d.get()).equals(cedVar3.c.get())) {
                            ((lpe) ((lpe) cvx.a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser", "addBackgroundSoundsAndSmooth", 127, "TimelineFuser.java")).v("addBackgroundSoundsAndSmooth(): Found consecutive match for %s.", c);
                            ced cedVar4 = (ced) cvxVar2.f.get(c);
                            i = ((Integer) cedVar4.k.orElse(1)).intValue() + 1;
                            cec cecVar = new cec(null);
                            cecVar.g(cedVar3.a);
                            cecVar.i(cedVar3.b);
                            cecVar.k((Duration) cedVar4.c.get());
                            cecVar.b((Duration) cedVar3.d.get());
                            cecVar.h((Float) cedVar3.e.orElse(Float.valueOf(0.0f)));
                            cecVar.j((Integer) cedVar3.f.orElse(1));
                            cecVar.d((Integer) cedVar3.g.orElse(0));
                            cecVar.f((Boolean) cedVar3.h.orElse(false));
                            cecVar.l((Boolean) cedVar3.i.orElse(false));
                            cecVar.e((Boolean) cedVar3.j.orElse(true));
                            cecVar.c(Integer.valueOf(i));
                            if (cedVar4.c.isPresent()) {
                                cecVar.k((Duration) cedVar4.c.get());
                            }
                            if (cedVar4.d.isPresent()) {
                                cecVar.b((Duration) cedVar4.d.get());
                            }
                            cvxVar2.f.put(c, cecVar.a());
                            if (!cvx.d(cedVar3, i)) {
                                lglVar.h(cedVar3);
                                ((lpe) ((lpe) cvx.a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser", "addBackgroundSoundsAndSmooth", 174, "TimelineFuser.java")).G("addBackgroundSoundsAndSmooth(): %s passed smoothing at start time %s", cedVar3.c(), cedVar3.c.get());
                            } else {
                                ((lpe) ((lpe) cvx.a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser", "addBackgroundSoundsAndSmooth", 178, "TimelineFuser.java")).G("addBackgroundSoundsAndSmooth(): %s did not pass smoothing at start time %s", cedVar3.c(), cedVar3.c.get());
                            }
                        }
                    }
                    if (cvxVar2.f.containsKey(c)) {
                        ((lpe) ((lpe) cvx.a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser", "addBackgroundSoundsAndSmooth", 159, "TimelineFuser.java")).K("addBackgroundSoundsAndSmooth(): %s is not consecutive. Last occurrence ends at %s, current start time: %s", c, ((ced) cvxVar2.f.get(c)).d.get(), cedVar3.c.get());
                    } else {
                        ((lpe) ((lpe) cvx.a.e()).j("com/google/android/apps/miphone/aiai/captions/runner/ecimpl/TimelineFuser", "addBackgroundSoundsAndSmooth", 166, "TimelineFuser.java")).v("addBackgroundSoundsAndSmooth(): first time seeing %s", c);
                    }
                    cvxVar2.f.put(c, cedVar3);
                    i = 1;
                    if (!cvx.d(cedVar3, i)) {
                    }
                }
            }
            lgq C = lgq.C(new cuw(), lglVar.f());
            lmc lmcVar = (lmc) C;
            if (lmcVar.c > 0) {
                cedVar = (ced) C.get(0);
            } else {
                cedVar = null;
            }
            if (lmcVar.c >= 2) {
                empty2 = Optional.of(((ced) C.get(1)).a);
            }
            if (cedVar != null) {
                chz chzVar2 = cedVar.a;
                chz chzVar3 = chz.APPLAUSE;
                if (chzVar2 == chzVar3) {
                    chzVar2 = chz.CHEERING;
                    empty2 = Optional.of(chzVar3);
                } else if (empty2.isPresent() && empty2.get() == chz.APPLAUSE) {
                    empty2 = Optional.empty();
                }
                chi g = chu.g();
                g.f(chzVar2);
                g.c(j());
                g.d(empty2);
                g.e(cedVar.c);
                chj b3 = g.b();
                if (this.N.c(b3) == 2) {
                    this.y.a(b3);
                    if (this.c.O() && this.E.get()) {
                        this.E.set(false);
                        this.H++;
                        cvx cvxVar3 = this.A;
                        synchronized (cvxVar3.j) {
                            if (!cvxVar3.h.isZero()) {
                                cvx.h(cvxVar3.e, cvxVar3.h);
                            }
                        }
                    }
                    this.F.set(null);
                    if (this.I.isEmpty() || !cedVar.a.equals(this.I.get())) {
                        this.I = Optional.of(cedVar.a);
                        this.o++;
                        return;
                    }
                    return;
                }
                this.J.isPresent();
            }
        }
    }

    @Override // defpackage.cef
    public final boolean f() {
        return this.e.isPresent();
    }

    @Override // defpackage.cuf
    public final lgq g() {
        return lgq.j(this.n);
    }

    @Override // defpackage.cuf
    public final lgq h() {
        return lgq.j(this.G);
    }

    @Override // defpackage.cuf
    public final void i(Locale locale) {
        o(locale, true);
    }

    public final Locale j() {
        AtomicReference atomicReference;
        if (this.i.get()) {
            atomicReference = this.k;
        } else {
            atomicReference = this.j;
        }
        return (Locale) atomicReference.get();
    }

    public final void k() {
        if (this.i.getAndSet(false)) {
            this.g.ifPresent(new cus(0));
        }
        cun cunVar = new cun((Locale) this.j.get(), (Locale) this.k.get(), this.i.get(), Instant.now().toEpochMilli());
        if (!this.G.isEmpty() && cunVar.a((cun) hgz.v(this.G))) {
            return;
        }
        this.G.add(cunVar);
    }

    @Override // defpackage.dza
    public final void b(dzl dzlVar) {
        this.y.b(new cug("Error running ASR", dzlVar, cug.b(dzlVar.a)));
        this.z.a(dzlVar);
    }
}
