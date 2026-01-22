package defpackage;

import android.content.ComponentName;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Trace;
import android.text.TextUtils;
import j$.util.Collection;
import j$.util.Comparator;
import j$.util.Objects;
import j$.util.function.BiFunction$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collector;
import j$.util.stream.Stream;
import j$.util.stream.StreamSupport;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
/* compiled from: PG */
/* renamed from: gzx  reason: default package */
/* loaded from: classes.dex */
public final class gzx implements brk {
    private final gzc c;
    private final boolean d;
    private lgy e;
    private gzt f;
    private final bdy g;
    private static final lph b = flh.a;
    public static final dyt a = new dyu(dyv.class, "has_label");

    public gzx(bdy bdyVar, gzc gzcVar, boolean z) {
        this.g = bdyVar;
        this.c = gzcVar;
        this.d = z;
    }

    private final synchronized gzt c() {
        Stream stream;
        if (this.f == null) {
            moo mooVar = this.c.a().b;
            Function identity = Function$CC.identity();
            Function identity2 = Function$CC.identity();
            if (mooVar instanceof Collection) {
                stream = Collection.EL.stream(mooVar);
            } else {
                stream = StreamSupport.stream(new luo(mooVar.iterator()), false);
            }
            luq luqVar = new luq(stream, identity, identity2);
            luq luqVar2 = new luq(luqVar.b, luqVar.c.mo39andThen(new Function() { // from class: gzp
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    int i = r1;
                    if (i != 0) {
                        if (i != 1) {
                            return Function$CC.$default$andThen(this, function);
                        }
                        return Function$CC.$default$andThen(this, function);
                    }
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    int i = r1;
                    if (i != 0) {
                        if (i != 1) {
                            mfk mfkVar = ((mfc) obj).g;
                            if (mfkVar == null) {
                                return mfk.a;
                            }
                            return mfkVar;
                        }
                        return ((mfp) obj).d;
                    }
                    int i2 = gzt.a;
                    return Collection.EL.stream(((mfp) obj).c);
                }

                public final /* synthetic */ Function compose(Function function) {
                    int i = r1;
                    if (i != 0) {
                        if (i != 1) {
                            return Function$CC.$default$compose(this, function);
                        }
                        return Function$CC.$default$compose(this, function);
                    }
                    return Function$CC.$default$compose(this, function);
                }
            }), luqVar.d);
            final Function function = new Function() { // from class: gzp
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function2) {
                    int i = r1;
                    if (i != 0) {
                        if (i != 1) {
                            return Function$CC.$default$andThen(this, function2);
                        }
                        return Function$CC.$default$andThen(this, function2);
                    }
                    return Function$CC.$default$andThen(this, function2);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    int i = r1;
                    if (i != 0) {
                        if (i != 1) {
                            mfk mfkVar = ((mfc) obj).g;
                            if (mfkVar == null) {
                                return mfk.a;
                            }
                            return mfkVar;
                        }
                        return ((mfp) obj).d;
                    }
                    int i2 = gzt.a;
                    return Collection.EL.stream(((mfp) obj).c);
                }

                public final /* synthetic */ Function compose(Function function2) {
                    int i = r1;
                    if (i != 0) {
                        if (i != 1) {
                            return Function$CC.$default$compose(this, function2);
                        }
                        return Function$CC.$default$compose(this, function2);
                    }
                    return Function$CC.$default$compose(this, function2);
                }
            };
            final BiFunction biFunction = new BiFunction() { // from class: luh
                public final /* synthetic */ BiFunction andThen(Function function2) {
                    int i = r2;
                    if (i != 0) {
                        if (i != 1) {
                            return BiFunction$CC.$default$andThen(this, function2);
                        }
                        return BiFunction$CC.$default$andThen(this, function2);
                    }
                    return BiFunction$CC.$default$andThen(this, function2);
                }

                /* JADX WARN: Type inference failed for: r2v1, types: [java.util.function.BiFunction, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r2v6, types: [java.util.function.BiFunction, java.lang.Object, java.util.function.Function] */
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    int i = r2;
                    if (i != 0) {
                        ?? r2 = function;
                        if (i != 1) {
                            return luq.h((Stream) r2.apply(obj, obj2)).map(new luj(obj2, 1));
                        }
                        return (Stream) r2.apply(obj2);
                    }
                    return luq.h((Stream) function.apply(obj, obj2)).map(new luj(obj, 0));
                }
            };
            luq d = luq.f(luqVar2.g(new BiFunction() { // from class: luh
                public final /* synthetic */ BiFunction andThen(Function function2) {
                    int i = r2;
                    if (i != 0) {
                        if (i != 1) {
                            return BiFunction$CC.$default$andThen(this, function2);
                        }
                        return BiFunction$CC.$default$andThen(this, function2);
                    }
                    return BiFunction$CC.$default$andThen(this, function2);
                }

                /* JADX WARN: Type inference failed for: r2v1, types: [java.util.function.BiFunction, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r2v6, types: [java.util.function.BiFunction, java.lang.Object, java.util.function.Function] */
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    int i = r2;
                    if (i != 0) {
                        ?? r2 = biFunction;
                        if (i != 1) {
                            return luq.h((Stream) r2.apply(obj, obj2)).map(new luj(obj2, 1));
                        }
                        return (Stream) r2.apply(obj2);
                    }
                    return luq.h((Stream) biFunction.apply(obj, obj2)).map(new luj(obj, 0));
                }
            })).d(new Predicate() { // from class: gzq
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
                public final boolean test(Object obj) {
                    int C;
                    mfc mfcVar = (mfc) obj;
                    int i = gzt.a;
                    if ((mfcVar.b & 4) != 0 && (C = a.C(mfcVar.e)) != 0 && C == 3) {
                        return true;
                    }
                    return false;
                }
            });
            final BiFunction biFunction2 = new BiFunction() { // from class: gzr
                public final /* synthetic */ BiFunction andThen(Function function2) {
                    return BiFunction$CC.$default$andThen(this, function2);
                }

                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    final String str = (String) obj;
                    int i = gzt.a;
                    return Collection.EL.stream(((mfc) obj2).c).map(new Function() { // from class: gzs
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo39andThen(Function function2) {
                            return Function$CC.$default$andThen(this, function2);
                        }

                        @Override // java.util.function.Function
                        public final Object apply(Object obj3) {
                            int i2 = gzt.a;
                            return new ComponentName(str, (String) obj3);
                        }

                        public final /* synthetic */ Function compose(Function function2) {
                            return Function$CC.$default$compose(this, function2);
                        }
                    });
                }
            };
            luq f = luq.f(d.g(new BiFunction() { // from class: luh
                public final /* synthetic */ BiFunction andThen(Function function2) {
                    int i = r2;
                    if (i != 0) {
                        if (i != 1) {
                            return BiFunction$CC.$default$andThen(this, function2);
                        }
                        return BiFunction$CC.$default$andThen(this, function2);
                    }
                    return BiFunction$CC.$default$andThen(this, function2);
                }

                /* JADX WARN: Type inference failed for: r2v1, types: [java.util.function.BiFunction, java.lang.Object] */
                /* JADX WARN: Type inference failed for: r2v6, types: [java.util.function.BiFunction, java.lang.Object, java.util.function.Function] */
                @Override // java.util.function.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    int i = r2;
                    if (i != 0) {
                        ?? r2 = biFunction2;
                        if (i != 1) {
                            return luq.h((Stream) r2.apply(obj, obj2)).map(new luj(obj2, 1));
                        }
                        return (Stream) r2.apply(obj2);
                    }
                    return luq.h((Stream) biFunction2.apply(obj, obj2)).map(new luj(obj, 0));
                }
            }));
            this.f = new gzt((lgy) new luq(f.b, f.c, f.d.mo39andThen(new Function() { // from class: gzp
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function2) {
                    int i = r1;
                    if (i != 0) {
                        if (i != 1) {
                            return Function$CC.$default$andThen(this, function2);
                        }
                        return Function$CC.$default$andThen(this, function2);
                    }
                    return Function$CC.$default$andThen(this, function2);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    int i = r1;
                    if (i != 0) {
                        if (i != 1) {
                            mfk mfkVar = ((mfc) obj).g;
                            if (mfkVar == null) {
                                return mfk.a;
                            }
                            return mfkVar;
                        }
                        return ((mfp) obj).d;
                    }
                    int i2 = gzt.a;
                    return Collection.EL.stream(((mfp) obj).c);
                }

                public final /* synthetic */ Function compose(Function function2) {
                    int i = r1;
                    if (i != 0) {
                        if (i != 1) {
                            return Function$CC.$default$compose(this, function2);
                        }
                        return Function$CC.$default$compose(this, function2);
                    }
                    return Function$CC.$default$compose(this, function2);
                }
            })).j(new lue() { // from class: luf
                @Override // defpackage.lue
                public final Collector a(Function function2, Function function3) {
                    return led.a(function2, function3);
                }
            }));
        }
        return this.f;
    }

    private final synchronized lgy d() {
        if (this.e == null) {
            this.e = (lgy) Collection.EL.stream(this.c.d()).map(new Function() { // from class: gzw
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    if (r1 != 0) {
                        return Function$CC.$default$andThen(this, function);
                    }
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    if (r1 != 0) {
                        return hac.a((mfp) obj);
                    }
                    return ((hac) obj).b;
                }

                public final /* synthetic */ Function compose(Function function) {
                    if (r1 != 0) {
                        return Function$CC.$default$compose(this, function);
                    }
                    return Function$CC.$default$compose(this, function);
                }
            }).collect(lre.h(new Function() { // from class: gzw
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    if (r1 != 0) {
                        return Function$CC.$default$andThen(this, function);
                    }
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    if (r1 != 0) {
                        return hac.a((mfp) obj);
                    }
                    return ((hac) obj).b;
                }

                public final /* synthetic */ Function compose(Function function) {
                    if (r1 != 0) {
                        return Function$CC.$default$compose(this, function);
                    }
                    return Function$CC.$default$compose(this, function);
                }
            }));
        }
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v55, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v43, types: [llh] */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.Object, java.lang.String] */
    @Override // defpackage.bre
    public final /* synthetic */ void a(bqq bqqVar, bqj bqjVar, dyt dytVar) {
        String str;
        String str2;
        boolean z;
        boolean z2;
        mfe mfeVar;
        hac hacVar;
        Iterator it;
        String str3;
        boolean z3;
        hdg hdgVar;
        String str4;
        mfp mfpVar;
        String str5;
        Object obj;
        String str6;
        hdg g;
        Bundle s;
        boolean z4;
        boolean z5;
        String B;
        String str7;
        String str8;
        int i;
        final hal halVar;
        final hal halVar2;
        final lgy lgyVar;
        int i2;
        lgq lgqVar;
        hak hakVar;
        String str9;
        ComponentName componentName = bqqVar.a().d().b;
        String packageName = componentName.getPackageName();
        String className = componentName.getClassName();
        boolean z6 = false;
        mfp mfpVar2 = (mfp) this.c.c(packageName, className).orElse(null);
        String str10 = "com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/MessageViewSupervisor";
        String str11 = "MessageViewSupervisor.java";
        if (mfpVar2 == null) {
            ((lpe) ((lpe) b.g()).j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/MessageViewSupervisor", "annotate", 78, "MessageViewSupervisor.java")).G("[MessageViewSupervisor] No rules match for package %s, activity %s.", packageName, className);
            return;
        }
        mfk a2 = c().a(componentName);
        if (!this.d || a2 == null) {
            String str12 = "MessageViewSupervisor.java";
            String str13 = "com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/MessageViewSupervisor";
            boolean z7 = true;
            Trace.beginSection("MVS.processViewRules");
            if (!d().containsKey(packageName)) {
                str = str12;
                str2 = str13;
                z = false;
            } else {
                hac hacVar2 = (hac) d().get(packageName);
                bra e = bqqVar.a().e();
                final icq icqVar = new icq(e);
                final Rect t = grx.t(this.g);
                Iterator it2 = e.a().iterator();
                boolean z8 = false;
                while (it2.hasNext()) {
                    final hdg hdgVar2 = (hdg) it2.next();
                    gzk gzkVar = (gzk) bqqVar.f(hdgVar2, gzk.a);
                    if (gzkVar == null || !gzkVar.b.equals(mft.EXITED_VIEW)) {
                        if (gzkVar != null && gzkVar.b.equals(mft.DELETION_REQUESTED)) {
                            bqqVar.g(hdgVar2, gzk.a, new gzk(mft.EXITED_VIEW, false));
                        } else if (gzkVar != null && !gzkVar.b.equals(mft.UNKNOWN_VIEW)) {
                            bqqVar.g(hdgVar2, gzk.a, new gzk(gzkVar.b, false));
                            hacVar = hacVar2;
                            it = it2;
                            str3 = className;
                            z4 = z7;
                            z5 = z4;
                            str4 = str12;
                            String str14 = str13;
                            mfpVar = mfpVar2;
                            str5 = str14;
                            z8 |= z5;
                            it2 = it;
                            className = str3;
                            str12 = str4;
                            z7 = z4;
                            hacVar2 = hacVar;
                            mfp mfpVar3 = mfpVar;
                            str13 = str5;
                            mfpVar2 = mfpVar3;
                        } else {
                            brb brbVar = hdgVar2.b;
                            if (brbVar.B() != null && (B = brbVar.B()) != null && B.endsWith("ImageView")) {
                                z2 = z7;
                            } else {
                                z2 = false;
                            }
                            mft mftVar = mft.UNKNOWN_VIEW;
                            if (((String) grx.g(hdgVar2).orElse("")).isEmpty() && !z2) {
                                hacVar = hacVar2;
                                it = it2;
                                str3 = className;
                                z3 = false;
                                hdgVar = hdgVar2;
                                str4 = str12;
                                String str15 = str13;
                                mfpVar = mfpVar2;
                                str5 = str15;
                            } else {
                                ?? r9 = hacVar2.b;
                                if (!r9.equals(r9)) {
                                    mfeVar = mfe.UNKNOWN_ACTIVITY;
                                } else {
                                    mfeVar = (mfe) hacVar2.c.getOrDefault(className, mfe.UNKNOWN_ACTIVITY);
                                }
                                if (mfeVar != mfe.UNKNOWN_ACTIVITY && hacVar2.d.containsKey(mfeVar)) {
                                    final String str16 = (String) grx.f(hdgVar2).orElse(null);
                                    if (hgz.ay(str16) && (mfpVar2.b & 2048) != 0 && mfpVar2.n && hdgVar2.b.s() != null && !mfpVar2.o.isEmpty() && (s = hdgVar2.b.s()) != null) {
                                        str16 = s.getString(mfpVar2.o);
                                        it = it2;
                                        ((lpe) hac.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/MessagingAppLabeler", "getResourceId", 131, "MessagingAppLabeler.java")).v("[MessagingAppLabeler] Get resourceId %s from Extras.", str16);
                                    } else {
                                        it = it2;
                                    }
                                    String c = hdgVar2.c();
                                    if (!hgz.ay(c) && (g = icqVar.g(c)) != null) {
                                        obj = null;
                                        str6 = (String) grx.f(g).orElse(null);
                                    } else {
                                        obj = null;
                                        str6 = null;
                                    }
                                    if (hgz.ay(str16) && !hgz.ay(str6)) {
                                        str16 = str6;
                                    }
                                    z3 = false;
                                    hacVar = hacVar2;
                                    str4 = str12;
                                    final mfp mfpVar4 = mfpVar2;
                                    str3 = className;
                                    hdgVar = hdgVar2;
                                    String str17 = str13;
                                    mfpVar = mfpVar2;
                                    str5 = str17;
                                    mftVar = (mft) Collection.EL.stream((lhz) hacVar2.d.get(mfeVar)).filter(new Predicate() { // from class: gzz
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
                                            final mfs mfsVar = (mfs) obj2;
                                            lph lphVar = hac.a;
                                            Stream stream = Collection.EL.stream(mfsVar.c);
                                            final String str18 = str16;
                                            final hdg hdgVar3 = hdgVar2;
                                            final mfp mfpVar5 = mfpVar4;
                                            final icq icqVar2 = icqVar;
                                            final Rect rect = t;
                                            return stream.anyMatch(new Predicate() { // from class: gzy
                                                public final /* synthetic */ Predicate and(Predicate predicate) {
                                                    return Predicate$CC.$default$and(this, predicate);
                                                }

                                                public final /* synthetic */ Predicate negate() {
                                                    return Predicate$CC.$default$negate(this);
                                                }

                                                public final /* synthetic */ Predicate or(Predicate predicate) {
                                                    return Predicate$CC.$default$or(this, predicate);
                                                }

                                                /* JADX WARN: Code restructure failed: missing block: B:36:0x0095, code lost:
                                                    if (r1 != false) goto L15;
                                                 */
                                                @Override // java.util.function.Predicate
                                                /*
                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                */
                                                public final boolean test(Object obj3) {
                                                    boolean isEmpty;
                                                    int i3;
                                                    int i4;
                                                    int i5;
                                                    int i6;
                                                    mfn mfnVar = (mfn) obj3;
                                                    lph lphVar2 = hac.a;
                                                    hdg hdgVar4 = hdgVar3;
                                                    final String d = hdgVar4.d();
                                                    moo mooVar = mfnVar.d;
                                                    int B2 = dor.B(mfnVar.e);
                                                    if (B2 == 0) {
                                                        B2 = 1;
                                                    }
                                                    final String str19 = str18;
                                                    int i7 = B2 - 1;
                                                    if (i7 != 0) {
                                                        if (i7 != 1) {
                                                            if (i7 != 2) {
                                                                if (!hgz.ay(str19)) {
                                                                    isEmpty = mooVar.contains(str19);
                                                                }
                                                                isEmpty = false;
                                                            }
                                                        }
                                                        if ((mfnVar.b & 1) != 0) {
                                                            mfl mflVar = mfsVar.d;
                                                            if (mflVar == null) {
                                                                mflVar = mfl.a;
                                                            }
                                                            icq icqVar3 = icqVar2;
                                                            Rect u = grx.u(icqVar3, hdgVar4);
                                                            if (mflVar != null && (mflVar.b & 1) != 0 && !mflVar.c.isEmpty() && (mflVar.e || mflVar.f)) {
                                                                int i8 = 0;
                                                                while (true) {
                                                                    if (i8 > mflVar.d || hdgVar4 == null) {
                                                                        break;
                                                                    }
                                                                    String str20 = (String) grx.f(hdgVar4).orElse(null);
                                                                    if (str20 != null && mflVar.c.contains(str20)) {
                                                                        Rect u2 = grx.u(icqVar3, hdgVar4);
                                                                        if (mflVar.e) {
                                                                            i3 = u2.top;
                                                                        } else {
                                                                            i3 = u.top;
                                                                        }
                                                                        if (mflVar.e) {
                                                                            i4 = u2.bottom;
                                                                        } else {
                                                                            i4 = u.bottom;
                                                                        }
                                                                        if (mflVar.f) {
                                                                            i5 = u2.left;
                                                                        } else {
                                                                            i5 = u.left;
                                                                        }
                                                                        if (mflVar.f) {
                                                                            i6 = u2.right;
                                                                        } else {
                                                                            i6 = u.right;
                                                                        }
                                                                        u = new Rect(i5, i3, i6, i4);
                                                                    } else {
                                                                        hdgVar4 = icqVar3.g(hdgVar4.c());
                                                                        i8++;
                                                                    }
                                                                }
                                                            }
                                                            Rect rect2 = rect;
                                                            float exactCenterX = u.exactCenterX();
                                                            float exactCenterY = u.exactCenterY();
                                                            if (TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 && mfpVar5.v) {
                                                                exactCenterX = rect2.width() - exactCenterX;
                                                            }
                                                            mfm mfmVar = mfnVar.c;
                                                            if (mfmVar == null) {
                                                                mfmVar = mfm.a;
                                                            }
                                                            int width = rect2.width();
                                                            int height = rect2.height();
                                                            mns createBuilder = mfm.a.createBuilder();
                                                            if ((mfmVar.b & 2) != 0) {
                                                                float f = width * mfmVar.d;
                                                                if (!createBuilder.b.isMutable()) {
                                                                    createBuilder.o();
                                                                }
                                                                mfm mfmVar2 = (mfm) createBuilder.b;
                                                                mfmVar2.b = 2 | mfmVar2.b;
                                                                mfmVar2.d = f;
                                                            }
                                                            if ((mfmVar.b & 1) != 0) {
                                                                float f2 = height * mfmVar.c;
                                                                if (!createBuilder.b.isMutable()) {
                                                                    createBuilder.o();
                                                                }
                                                                mfm mfmVar3 = (mfm) createBuilder.b;
                                                                mfmVar3.b |= 1;
                                                                mfmVar3.c = f2;
                                                            }
                                                            if ((mfmVar.b & 8) != 0) {
                                                                float f3 = width * mfmVar.f;
                                                                if (!createBuilder.b.isMutable()) {
                                                                    createBuilder.o();
                                                                }
                                                                mfm mfmVar4 = (mfm) createBuilder.b;
                                                                mfmVar4.b |= 8;
                                                                mfmVar4.f = f3;
                                                            }
                                                            if ((mfmVar.b & 4) != 0) {
                                                                float f4 = height * mfmVar.e;
                                                                if (!createBuilder.b.isMutable()) {
                                                                    createBuilder.o();
                                                                }
                                                                mfm mfmVar5 = (mfm) createBuilder.b;
                                                                mfmVar5.b |= 4;
                                                                mfmVar5.e = f4;
                                                            }
                                                            mfm mfmVar6 = (mfm) createBuilder.m();
                                                            int i9 = mfmVar6.b;
                                                            if (((i9 & 2) != 0 && mfmVar6.d > exactCenterX) || (((i9 & 1) != 0 && mfmVar6.c > exactCenterY) || (((i9 & 8) != 0 && mfmVar6.f < exactCenterX) || ((i9 & 4) != 0 && mfmVar6.e < exactCenterY)))) {
                                                                return false;
                                                            }
                                                        }
                                                        return true;
                                                    }
                                                    if (mooVar.isEmpty() && (mfnVar.b & 4) != 0) {
                                                        mfo mfoVar = mfnVar.f;
                                                        if (mfoVar == null) {
                                                            mfoVar = mfo.a;
                                                        }
                                                        moo mooVar2 = mfoVar.b;
                                                        mfo mfoVar2 = mfnVar.f;
                                                        if (mfoVar2 == null) {
                                                            mfoVar2 = mfo.a;
                                                        }
                                                        moo mooVar3 = mfoVar2.c;
                                                        if (!hgz.ay(str19) && !hgz.ay(d)) {
                                                            Stream stream2 = Collection.EL.stream(mooVar2);
                                                            Objects.requireNonNull(str19);
                                                            if (stream2.anyMatch(new Predicate() { // from class: gzh
                                                                public final /* synthetic */ Predicate and(Predicate predicate) {
                                                                    int i10 = r2;
                                                                    if (i10 != 0) {
                                                                        if (i10 != 1) {
                                                                            return Predicate$CC.$default$and(this, predicate);
                                                                        }
                                                                        return Predicate$CC.$default$and(this, predicate);
                                                                    }
                                                                    return Predicate$CC.$default$and(this, predicate);
                                                                }

                                                                public final /* synthetic */ Predicate negate() {
                                                                    int i10 = r2;
                                                                    if (i10 != 0) {
                                                                        if (i10 != 1) {
                                                                            return Predicate$CC.$default$negate(this);
                                                                        }
                                                                        return Predicate$CC.$default$negate(this);
                                                                    }
                                                                    return Predicate$CC.$default$negate(this);
                                                                }

                                                                public final /* synthetic */ Predicate or(Predicate predicate) {
                                                                    int i10 = r2;
                                                                    if (i10 != 0) {
                                                                        if (i10 != 1) {
                                                                            return Predicate$CC.$default$or(this, predicate);
                                                                        }
                                                                        return Predicate$CC.$default$or(this, predicate);
                                                                    }
                                                                    return Predicate$CC.$default$or(this, predicate);
                                                                }

                                                                @Override // java.util.function.Predicate
                                                                public final boolean test(Object obj4) {
                                                                    int i10 = r2;
                                                                    if (i10 != 0) {
                                                                        if (i10 != 1) {
                                                                            return str19.contains((String) obj4);
                                                                        }
                                                                        return str19.contains((String) obj4);
                                                                    }
                                                                    return str19.startsWith((String) obj4);
                                                                }
                                                            })) {
                                                                Stream stream3 = Collection.EL.stream(mooVar3);
                                                                Objects.requireNonNull(d);
                                                                if (stream3.noneMatch(new Predicate() { // from class: gzh
                                                                    public final /* synthetic */ Predicate and(Predicate predicate) {
                                                                        int i10 = r2;
                                                                        if (i10 != 0) {
                                                                            if (i10 != 1) {
                                                                                return Predicate$CC.$default$and(this, predicate);
                                                                            }
                                                                            return Predicate$CC.$default$and(this, predicate);
                                                                        }
                                                                        return Predicate$CC.$default$and(this, predicate);
                                                                    }

                                                                    public final /* synthetic */ Predicate negate() {
                                                                        int i10 = r2;
                                                                        if (i10 != 0) {
                                                                            if (i10 != 1) {
                                                                                return Predicate$CC.$default$negate(this);
                                                                            }
                                                                            return Predicate$CC.$default$negate(this);
                                                                        }
                                                                        return Predicate$CC.$default$negate(this);
                                                                    }

                                                                    public final /* synthetic */ Predicate or(Predicate predicate) {
                                                                        int i10 = r2;
                                                                        if (i10 != 0) {
                                                                            if (i10 != 1) {
                                                                                return Predicate$CC.$default$or(this, predicate);
                                                                            }
                                                                            return Predicate$CC.$default$or(this, predicate);
                                                                        }
                                                                        return Predicate$CC.$default$or(this, predicate);
                                                                    }

                                                                    @Override // java.util.function.Predicate
                                                                    public final boolean test(Object obj4) {
                                                                        int i10 = r2;
                                                                        if (i10 != 0) {
                                                                            if (i10 != 1) {
                                                                                return d.contains((String) obj4);
                                                                            }
                                                                            return d.contains((String) obj4);
                                                                        }
                                                                        return d.startsWith((String) obj4);
                                                                    }
                                                                })) {
                                                                    isEmpty = true;
                                                                }
                                                            }
                                                        }
                                                        isEmpty = false;
                                                    } else if (!hgz.ay(str19)) {
                                                        isEmpty = Collection.EL.stream(mooVar).anyMatch(new Predicate() { // from class: gzh
                                                            public final /* synthetic */ Predicate and(Predicate predicate) {
                                                                int i10 = r2;
                                                                if (i10 != 0) {
                                                                    if (i10 != 1) {
                                                                        return Predicate$CC.$default$and(this, predicate);
                                                                    }
                                                                    return Predicate$CC.$default$and(this, predicate);
                                                                }
                                                                return Predicate$CC.$default$and(this, predicate);
                                                            }

                                                            public final /* synthetic */ Predicate negate() {
                                                                int i10 = r2;
                                                                if (i10 != 0) {
                                                                    if (i10 != 1) {
                                                                        return Predicate$CC.$default$negate(this);
                                                                    }
                                                                    return Predicate$CC.$default$negate(this);
                                                                }
                                                                return Predicate$CC.$default$negate(this);
                                                            }

                                                            public final /* synthetic */ Predicate or(Predicate predicate) {
                                                                int i10 = r2;
                                                                if (i10 != 0) {
                                                                    if (i10 != 1) {
                                                                        return Predicate$CC.$default$or(this, predicate);
                                                                    }
                                                                    return Predicate$CC.$default$or(this, predicate);
                                                                }
                                                                return Predicate$CC.$default$or(this, predicate);
                                                            }

                                                            @Override // java.util.function.Predicate
                                                            public final boolean test(Object obj4) {
                                                                int i10 = r2;
                                                                if (i10 != 0) {
                                                                    if (i10 != 1) {
                                                                        return str19.contains((String) obj4);
                                                                    }
                                                                    return str19.contains((String) obj4);
                                                                }
                                                                return str19.startsWith((String) obj4);
                                                            }
                                                        });
                                                    } else {
                                                        isEmpty = mooVar.isEmpty();
                                                    }
                                                }
                                            });
                                        }
                                    }).findFirst().map(new Function() { // from class: haa
                                        @Override // java.util.function.Function
                                        /* renamed from: andThen */
                                        public final /* synthetic */ Function mo39andThen(Function function) {
                                            return Function$CC.$default$andThen(this, function);
                                        }

                                        @Override // java.util.function.Function
                                        public final Object apply(Object obj2) {
                                            mft b2 = mft.b(((mfs) obj2).b);
                                            if (b2 == null) {
                                                return mft.UNKNOWN_VIEW;
                                            }
                                            return b2;
                                        }

                                        public final /* synthetic */ Function compose(Function function) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                    }).orElse(mft.UNKNOWN_VIEW);
                                } else {
                                    hacVar = hacVar2;
                                    it = it2;
                                    str3 = className;
                                    z3 = false;
                                    hdgVar = hdgVar2;
                                    str4 = str12;
                                    String str18 = str13;
                                    mfpVar = mfpVar2;
                                    str5 = str18;
                                    mftVar = mft.UNKNOWN_VIEW;
                                }
                            }
                            z4 = true;
                            bqqVar.g(hdgVar, gzk.a, new gzk(mftVar, true));
                            if (!mftVar.equals(mft.UNKNOWN_VIEW)) {
                                bqqVar.g(hdgVar, gzb.a, new gzb(grx.b(grx.u(icqVar, hdgVar), t)));
                                z5 = true;
                            } else {
                                z5 = z3;
                            }
                            z8 |= z5;
                            it2 = it;
                            className = str3;
                            str12 = str4;
                            z7 = z4;
                            hacVar2 = hacVar;
                            mfp mfpVar32 = mfpVar;
                            str13 = str5;
                            mfpVar2 = mfpVar32;
                        }
                    }
                    hacVar = hacVar2;
                    it = it2;
                    str3 = className;
                    z4 = z7;
                    str4 = str12;
                    z5 = false;
                    String str142 = str13;
                    mfpVar = mfpVar2;
                    str5 = str142;
                    z8 |= z5;
                    it2 = it;
                    className = str3;
                    str12 = str4;
                    z7 = z4;
                    hacVar2 = hacVar;
                    mfp mfpVar322 = mfpVar;
                    str13 = str5;
                    mfpVar2 = mfpVar322;
                }
                str = str12;
                str2 = str13;
                z = z8;
            }
            Trace.endSection();
        } else {
            Trace.beginSection("MVS.processViewRulesWithHeuristic");
            Rect t2 = grx.t(this.g);
            ((lpe) b.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/MessageViewSupervisor", "processViewRulesWithHeuristic", 107, "MessageViewSupervisor.java")).s("[MessageViewSupervisor] Label view type using heuristic rules.");
            mfk a3 = c().a(componentName);
            if (a3 == null) {
                str7 = "MessageViewSupervisor.java";
                str8 = "com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/MessageViewSupervisor";
                z = false;
            } else {
                bra e2 = bqqVar.a().e();
                final hao haoVar = new hao(e2, new icq(e2), bqqVar, t2, mfpVar2, a3);
                ((lpe) hao.a.m().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "analyze", 84, "ViewTypeAnalyzer.java")).s("[ViewTypeAnalyzer] start analyze.");
                ArrayList arrayList = new ArrayList();
                final HashSet<hdg> hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = haoVar.b.a().iterator();
                hdg hdgVar3 = null;
                hdg hdgVar4 = null;
                boolean z9 = false;
                while (it3.hasNext()) {
                    Iterator it4 = it3;
                    hdg hdgVar5 = (hdg) it3.next();
                    String str19 = str11;
                    String B2 = hdgVar5.b.B();
                    if (!hgz.ay((String) grx.g(hdgVar5).orElse(z6))) {
                        arrayList.add(hdgVar5);
                        str9 = str10;
                        gzk gzkVar2 = (gzk) haoVar.c.f(hdgVar5, gzk.a);
                        if (gzkVar2 == null) {
                            if (B2 != null && !B2.equals("android.widget.Button")) {
                                hashSet.add(hdgVar5);
                            }
                        } else {
                            mft mftVar2 = gzkVar2.b;
                            if (mftVar2 != mft.UNKNOWN_VIEW) {
                                if (hdgVar4 == null && mftVar2 == mft.TITLE) {
                                    hdgVar4 = hdgVar5;
                                }
                                if (mftVar2 == mft.SENT_MESSAGE_TEXT || mftVar2 == mft.RECEIVED_MESSAGE_TEXT) {
                                    arrayList2.add(hdgVar5);
                                }
                                z9 = true;
                            }
                        }
                    } else {
                        str9 = str10;
                    }
                    if (hdgVar3 == null && B2 != null && B2.equals("android.widget.EditText")) {
                        hdgVar3 = hdgVar5;
                        str11 = str19;
                        str10 = str9;
                        z6 = false;
                        it3 = it4;
                    } else {
                        it3 = it4;
                        str11 = str19;
                        str10 = str9;
                        z6 = false;
                    }
                }
                str7 = str11;
                str8 = str10;
                if (hashSet.isEmpty()) {
                    ((lpe) hao.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "analyze", 125, "ViewTypeAnalyzer.java")).s("[ViewTypeAnalyzer] No new text nodes to label.");
                    hakVar = new hak(z9, lmh.a);
                } else if (hdgVar4 != null && arrayList2.size() > 1) {
                    ((lpe) hao.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "analyze", 131, "ViewTypeAnalyzer.java")).s("[ViewTypeAnalyzer] Recognize messages using detected pattern.");
                    ham a4 = haoVar.c((hdg) arrayList2.get(0)).a();
                    lgu lguVar = new lgu();
                    for (hdg hdgVar6 : hashSet) {
                        hal c2 = haoVar.c(hdgVar6);
                        if (c2.a().equals(a4)) {
                            ((lpe) hao.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "extractNewMessages", 229, "ViewTypeAnalyzer.java")).v("[ViewTypeAnalyzer] Detected messages from pattern: %s", hdgVar6.d());
                            lguVar.h(hdgVar6, new han(haoVar.b(c2), c2.e));
                        } else {
                            lguVar.h(hdgVar6, new han(mft.UNKNOWN_VIEW, c2.e));
                        }
                    }
                    hakVar = new hak(true, lguVar.b());
                } else {
                    ((lpe) hao.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "analyze", 135, "ViewTypeAnalyzer.java")).s("[ViewTypeAnalyzer] Recognize messages using heuristic rules.");
                    Stream map = Collection.EL.stream(arrayList).map(new hai(haoVar, 1));
                    int i3 = lgq.d;
                    lgq lgqVar2 = (lgq) map.collect(led.a);
                    haoVar.f = 0;
                    int i4 = -1;
                    if (haoVar.e == mfj.SINGLE_VIEW) {
                        i = 0;
                    } else {
                        int size = lgqVar2.size();
                        int i5 = 0;
                        while (i5 < size) {
                            hal halVar3 = (hal) lgqVar2.get(i5);
                            int i6 = halVar3.a;
                            if (i6 == i4) {
                                ((lpe) hao.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "getLeftBoundary", 146, "ViewTypeAnalyzer.java")).s("[ViewTypeAnalyzer] viewSplitLine is -1");
                            } else {
                                int i7 = haoVar.f;
                                if (i7 == 0) {
                                    haoVar.f = i6;
                                    ((lpe) hao.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "getLeftBoundary", 151, "ViewTypeAnalyzer.java")).t("[ViewTypeAnalyzer] set leftBoundary: %d", haoVar.f);
                                } else if (i6 != i7) {
                                    ((lpe) hao.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "getLeftBoundary", 153, "ViewTypeAnalyzer.java")).x("[ViewTypeAnalyzer] different leftBoundary: %d, features.viewSplitLine: %d", haoVar.f, halVar3.a);
                                }
                            }
                            i5++;
                            i4 = -1;
                        }
                        i = haoVar.f;
                    }
                    haoVar.f = i;
                    lgq lgqVar3 = (lgq) Collection.EL.stream(lgqVar2).filter(new Predicate() { // from class: hae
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
                            lph lphVar = hao.a;
                            return hashSet.contains(((hal) obj2).f);
                        }
                    }).collect(led.a);
                    ((lpe) hao.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "analyze", 173, "ViewTypeAnalyzer.java")).v("[ViewTypeAnalyzer] all unLabeledNodeFeatures: %s", lgqVar3);
                    int height = haoVar.d.height() / 4;
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it5 = lgqVar2.iterator();
                    int i8 = 0;
                    while (it5.hasNext()) {
                        hal halVar4 = (hal) it5.next();
                        Iterator it6 = it5;
                        if (halVar4.c != -1 && halVar4.e.bottom < height && halVar4.e.left >= haoVar.f) {
                            int i9 = halVar4.d;
                            if (i9 > i8) {
                                arrayList3.clear();
                                arrayList3.add(halVar4);
                                i8 = i9;
                            } else if (i9 == i8) {
                                arrayList3.add(halVar4);
                            }
                        }
                        it5 = it6;
                    }
                    ((lpe) hao.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "selectTitle", 309, "ViewTypeAnalyzer.java")).v("[ViewTypeAnalyzer] title candidates: %s", arrayList3);
                    if (arrayList3.size() == 1) {
                        halVar = (hal) arrayList3.get(0);
                    } else {
                        halVar = null;
                    }
                    if (halVar == null) {
                        ((lpe) hao.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "analyze", 177, "ViewTypeAnalyzer.java")).s("[ViewTypeAnalyzer] Failed to select conversation title.");
                        hakVar = hao.d(lgqVar3);
                    } else {
                        Iterator it7 = haoVar.g.h(halVar.f).iterator();
                        while (true) {
                            if (it7.hasNext()) {
                                String str20 = (String) grx.f((hdg) it7.next()).orElse(null);
                                if (str20 != null && str20.contains("conversation_list_root_container")) {
                                    ((lpe) hao.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "analyze", 187, "ViewTypeAnalyzer.java")).s("[ViewTypeAnalyzer] Still in conversation list view.");
                                    hakVar = hao.d(lgqVar3);
                                    break;
                                }
                            } else {
                                if (hdgVar3 != null) {
                                    halVar2 = haoVar.c(hdgVar3);
                                } else {
                                    halVar2 = null;
                                }
                                lgq lgqVar4 = (lgq) Collection.EL.stream(lgqVar2).filter(new Predicate() { // from class: haj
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
                                        hal halVar5 = (hal) obj2;
                                        if (halVar5.e.top <= halVar.e.bottom) {
                                            ((lpe) hao.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "selectMessages", 331, "ViewTypeAnalyzer.java")).G("[ViewTypeAnalyzer] Messages must below title: %s, %s", halVar5.f.b(), halVar5.f.d());
                                            return false;
                                        }
                                        hao haoVar2 = hao.this;
                                        if (Math.abs((halVar5.e.left + halVar5.e.right) - haoVar2.d.width()) <= 1) {
                                            ((lpe) hao.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "selectMessages", 344, "ViewTypeAnalyzer.java")).G("[ViewTypeAnalyzer] Messages are not middle aligned: %s, %s", halVar5.f.b(), halVar5.f.d());
                                            return false;
                                        } else if (haoVar2.e == mfj.SPLIT_VIEW && halVar5.e.left < haoVar2.f) {
                                            ((lpe) hao.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "selectMessages", 353, "ViewTypeAnalyzer.java")).G("[ViewTypeAnalyzer] Messages should be in the conversation view: %s, %s", halVar5.f.b(), halVar5.f.d());
                                            return false;
                                        } else if (haoVar2.e == mfj.SINGLE_VIEW && halVar5.c == -1 && halVar5.b != -1) {
                                            ((lpe) hao.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "selectMessages", 363, "ViewTypeAnalyzer.java")).G("[ViewTypeAnalyzer] If in single view, the depth to full width must exist and lower than the depth to root: %s, %s", halVar5.f.b(), halVar5.f.d());
                                            return false;
                                        } else {
                                            hal halVar6 = halVar2;
                                            if (halVar6 == null || halVar5.e.bottom < halVar6.e.top) {
                                                return true;
                                            }
                                            ((lpe) hao.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "selectMessages", 373, "ViewTypeAnalyzer.java")).G("[ViewTypeAnalyzer] Messages must above the message edit box: %s, %s", halVar5.f.b(), halVar5.f.d());
                                            return false;
                                        }
                                    }
                                }).collect(led.a);
                                if (lgqVar4.isEmpty()) {
                                    lgyVar = lmh.a;
                                } else {
                                    lic licVar = (lic) Collection.EL.stream(lgqVar4).collect(led.c(new hah(4), Function$CC.identity()));
                                    ldv ldvVar = new ldv();
                                    lnq it8 = licVar.v().iterator();
                                    while (it8.hasNext()) {
                                        ham hamVar = (ham) it8.next();
                                        if (licVar.b(hamVar).size() > 1) {
                                            ldvVar.z(hamVar, licVar.b(hamVar));
                                        }
                                    }
                                    if (((ldj) ldvVar).b == 0) {
                                        if (lgqVar4.size() == 1) {
                                            lgyVar = haoVar.a(lgqVar4);
                                        } else {
                                            final int orElse = Collection.EL.stream(lgqVar4).mapToInt(new ToIntFunction() { // from class: had
                                                @Override // java.util.function.ToIntFunction
                                                public final int applyAsInt(Object obj2) {
                                                    int i10 = r1;
                                                    if (i10 != 0) {
                                                        if (i10 != 1) {
                                                            lph lphVar = hao.a;
                                                            return ((hal) obj2).d;
                                                        }
                                                        lph lphVar2 = hao.a;
                                                        return ((ham) obj2).a;
                                                    }
                                                    lph lphVar3 = hao.a;
                                                    return ((hal) obj2).e.top;
                                                }
                                            }).max().orElse(0);
                                            if (orElse != 0) {
                                                i2 = 1;
                                                lgqVar = (List) Collection.EL.stream(lgqVar4).filter(new Predicate() { // from class: hag
                                                    public final /* synthetic */ Predicate and(Predicate predicate) {
                                                        if (r2 != 0) {
                                                            return Predicate$CC.$default$and(this, predicate);
                                                        }
                                                        return Predicate$CC.$default$and(this, predicate);
                                                    }

                                                    public final /* synthetic */ Predicate negate() {
                                                        if (r2 != 0) {
                                                            return Predicate$CC.$default$negate(this);
                                                        }
                                                        return Predicate$CC.$default$negate(this);
                                                    }

                                                    public final /* synthetic */ Predicate or(Predicate predicate) {
                                                        if (r2 != 0) {
                                                            return Predicate$CC.$default$or(this, predicate);
                                                        }
                                                        return Predicate$CC.$default$or(this, predicate);
                                                    }

                                                    @Override // java.util.function.Predicate
                                                    public final boolean test(Object obj2) {
                                                        if (r2 != 0) {
                                                            lph lphVar = hao.a;
                                                            if (((hal) obj2).d == orElse) {
                                                                return true;
                                                            }
                                                            return false;
                                                        }
                                                        lph lphVar2 = hao.a;
                                                        if (((ham) ((Map.Entry) obj2).getKey()).a == orElse) {
                                                            return true;
                                                        }
                                                        return false;
                                                    }
                                                }).collect(led.a);
                                            } else {
                                                i2 = 1;
                                                lgqVar = lgqVar4;
                                            }
                                            if (lgqVar.size() == i2) {
                                                lgyVar = haoVar.a(lgqVar);
                                            } else {
                                                lgyVar = haoVar.a((java.util.Collection) Collection.EL.stream(lgqVar).min(Comparator.CC.comparingInt(new ToIntFunction() { // from class: had
                                                    @Override // java.util.function.ToIntFunction
                                                    public final int applyAsInt(Object obj2) {
                                                        int i10 = r1;
                                                        if (i10 != 0) {
                                                            if (i10 != 1) {
                                                                lph lphVar = hao.a;
                                                                return ((hal) obj2).d;
                                                            }
                                                            lph lphVar2 = hao.a;
                                                            return ((ham) obj2).a;
                                                        }
                                                        lph lphVar3 = hao.a;
                                                        return ((hal) obj2).e.top;
                                                    }
                                                })).stream().collect(led.a));
                                            }
                                        }
                                    } else if (ldvVar.v().size() == 1) {
                                        lgyVar = haoVar.a(ldvVar.t());
                                    } else {
                                        final int orElse2 = Collection.EL.stream(ldvVar.v()).mapToInt(new ToIntFunction() { // from class: had
                                            @Override // java.util.function.ToIntFunction
                                            public final int applyAsInt(Object obj2) {
                                                int i10 = r1;
                                                if (i10 != 0) {
                                                    if (i10 != 1) {
                                                        lph lphVar = hao.a;
                                                        return ((hal) obj2).d;
                                                    }
                                                    lph lphVar2 = hao.a;
                                                    return ((ham) obj2).a;
                                                }
                                                lph lphVar3 = hao.a;
                                                return ((hal) obj2).e.top;
                                            }
                                        }).max().orElse(0);
                                        ldv ldvVar2 = ldvVar;
                                        if (orElse2 != 0) {
                                            ldvVar2 = (llh) Collection.EL.stream(ldvVar.s()).filter(new Predicate() { // from class: hag
                                                public final /* synthetic */ Predicate and(Predicate predicate) {
                                                    if (r2 != 0) {
                                                        return Predicate$CC.$default$and(this, predicate);
                                                    }
                                                    return Predicate$CC.$default$and(this, predicate);
                                                }

                                                public final /* synthetic */ Predicate negate() {
                                                    if (r2 != 0) {
                                                        return Predicate$CC.$default$negate(this);
                                                    }
                                                    return Predicate$CC.$default$negate(this);
                                                }

                                                public final /* synthetic */ Predicate or(Predicate predicate) {
                                                    if (r2 != 0) {
                                                        return Predicate$CC.$default$or(this, predicate);
                                                    }
                                                    return Predicate$CC.$default$or(this, predicate);
                                                }

                                                @Override // java.util.function.Predicate
                                                public final boolean test(Object obj2) {
                                                    if (r2 != 0) {
                                                        lph lphVar = hao.a;
                                                        if (((hal) obj2).d == orElse2) {
                                                            return true;
                                                        }
                                                        return false;
                                                    }
                                                    lph lphVar2 = hao.a;
                                                    if (((ham) ((Map.Entry) obj2).getKey()).a == orElse2) {
                                                        return true;
                                                    }
                                                    return false;
                                                }
                                            }).collect(led.c(new hah(1), new hah(0)));
                                        }
                                        if (ldvVar2.v().size() == 1) {
                                            lgyVar = haoVar.a(ldvVar2.t());
                                        } else {
                                            ((lpe) hao.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "selectMultipleMessages", 446, "ViewTypeAnalyzer.java")).s("[ViewTypeAnalyzer] Failed to detect multiple messages");
                                            lgyVar = lmh.a;
                                        }
                                    }
                                }
                                ((lpe) hao.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "analyze", 194, "ViewTypeAnalyzer.java")).v("[ViewTypeAnalyzer] all messages: %s", lgyVar);
                                lgy lgyVar2 = (lgy) Collection.EL.stream(lgqVar3).collect(led.a(new hah(2), new Function() { // from class: haf
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo39andThen(Function function) {
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj2) {
                                        hal halVar5 = (hal) obj2;
                                        hdg hdgVar7 = halVar5.f;
                                        lph lphVar = hao.a;
                                        if (hal.this.f == hdgVar7) {
                                            return new han(mft.TITLE, halVar5.e);
                                        }
                                        return new han((mft) lgyVar.getOrDefault(halVar5.f, mft.UNKNOWN_VIEW), halVar5.e);
                                    }

                                    public final /* synthetic */ Function compose(Function function) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }));
                                ((lpe) hao.a.l().j("com/google/android/apps/miphone/aiai/viewsemantics/conversation/annotators/recognition/ViewTypeAnalyzer", "analyze", 211, "ViewTypeAnalyzer.java")).v("[ViewTypeAnalyzer] all newLabels: %s", lgyVar2);
                                hakVar = new hak(true, lgyVar2);
                            }
                        }
                    }
                }
                lnq it9 = hakVar.b.entrySet().iterator();
                while (it9.hasNext()) {
                    Map.Entry entry = (Map.Entry) it9.next();
                    hdg hdgVar7 = (hdg) entry.getKey();
                    bqqVar.g(hdgVar7, gzk.a, new gzk(((han) entry.getValue()).a, true));
                    bqqVar.g(hdgVar7, gzb.a, new gzb(grx.b(((han) entry.getValue()).b, t2)));
                }
                z = hakVar.a;
            }
            Trace.endSection();
            str = str7;
            str2 = str8;
        }
        if (z) {
            ((lpe) b.m().j(str2, "annotate", 98, str)).s("[MessageViewSupervisor] Successfully Labeled.");
            bqqVar.d(a, dyv.a);
        }
    }

    @Override // defpackage.bre
    public final /* synthetic */ void b() {
        wr.u(this);
    }
}
