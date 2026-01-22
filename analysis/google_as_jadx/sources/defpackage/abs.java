package defpackage;

import android.content.ComponentName;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.os.Looper;
import android.service.autofill.augmented.FillRequest;
import android.service.autofill.augmented.PresentationParams;
import android.util.AttributeSet;
import android.view.Choreographer;
import android.view.View;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.InlineSuggestionsRequest;
import android.widget.EditText;
import android.widget.TextView;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: abs  reason: default package */
/* loaded from: classes.dex */
public final class abs {
    public final Object a;
    public final Object b;

    public abs(TextView textView) {
        this.b = textView;
        this.a = new bdx(textView);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003a A[Catch: IOException -> 0x006b, TryCatch #0 {IOException -> 0x006b, blocks: (B:2:0x0000, B:3:0x000a, B:5:0x000d, B:7:0x001e, B:9:0x0026, B:19:0x003a, B:20:0x003d, B:21:0x0042, B:23:0x0047, B:24:0x004a, B:25:0x0059), top: B:30:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static abs y(String... strArr) {
        String str;
        try {
            oym[] oymVarArr = new oym[strArr.length];
            oyj oyjVar = new oyj();
            for (int i = 0; i < strArr.length; i++) {
                String str2 = strArr[i];
                String[] strArr2 = bfl.a;
                oyjVar.I(34);
                int length = str2.length();
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    char charAt = str2.charAt(i3);
                    if (charAt < 128) {
                        str = strArr2[charAt];
                        if (str != null) {
                            if (i2 < i3) {
                                oyjVar.N(str2, i2, i3);
                            }
                            oyjVar.R(str);
                            i2 = i3 + 1;
                        }
                    } else {
                        if (charAt == 8232) {
                            str = "\\u2028";
                        } else if (charAt == 8233) {
                            str = "\\u2029";
                        }
                        if (i2 < i3) {
                        }
                        oyjVar.R(str);
                        i2 = i3 + 1;
                    }
                }
                if (i2 < length) {
                    oyjVar.N(str2, i2, length);
                }
                oyjVar.I(34);
                oyjVar.d();
                oymVarArr[i] = oyjVar.p();
            }
            return new abs((String[]) strArr.clone(), oyu.c.bq(oymVarArr));
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.Map, java.lang.Object] */
    public final abl a(String str) {
        if (!((osh) this.b).a.containsKey(str)) {
            ?? r0 = this.a;
            Object obj = r0.get(str);
            if (obj == null) {
                if (((osh) this.b).b.containsKey(str)) {
                    obj = new abr(this, str, ((osh) this.b).b.get(str));
                } else {
                    obj = new abr(this, str);
                }
                r0.put(str, obj);
            }
            return (abr) obj;
        }
        throw new IllegalArgumentException(a.am(str, "StateFlow and LiveData are mutually exclusive for the same key. Please use either 'getMutableStateFlow' or 'getLiveData' for key '", "', but not both."));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, aje] */
    public final aje b() {
        return ((osh) this.b).d;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.Map, java.lang.Object] */
    public final boolean c() {
        return ((osh) this.b).b.containsKey("FutureListenerState");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Map, java.lang.Object] */
    public final Object d() {
        Object c;
        Object obj = this.b;
        try {
            ope opeVar = (ope) ((osh) obj).a.get("FutureListenerState");
            if (opeVar == null || (c = opeVar.c()) == null) {
                return ((osh) obj).b.get("FutureListenerState");
            }
            return c;
        } catch (ClassCastException unused) {
            osh oshVar = (osh) obj;
            oshVar.b.remove("FutureListenerState");
            oshVar.e.remove("FutureListenerState");
            return null;
        }
    }

    public final void e(final Runnable runnable) {
        ((Choreographer) this.b).postFrameCallback(new Choreographer.FrameCallback() { // from class: yy
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                runnable.run();
            }
        });
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.concurrent.Executor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.concurrent.Executor, java.lang.Object] */
    public final void f(kpr kprVar) {
        if (kprVar.a == 0) {
            Object obj = kprVar.b;
            this.b.execute(new ux((bdx) this.a, (Typeface) obj));
            return;
        }
        this.b.execute(new uy((bdx) this.a));
    }

    public final void g(lk lkVar) {
        mp mpVar = (mp) ((qa) this.a).get(lkVar);
        if (mpVar == null) {
            Object obj = this.a;
            mpVar = mp.a();
            ((qa) obj).put(lkVar, mpVar);
        }
        mpVar.a |= 1;
    }

    public final void h(long j, lk lkVar) {
        ((px) this.b).f(j, lkVar);
    }

    public final void i() {
        ((qa) this.a).clear();
        ((px) this.b).e();
    }

    public final void j(lk lkVar) {
        mp mpVar = (mp) ((qa) this.a).get(lkVar);
        if (mpVar == null) {
            return;
        }
        mpVar.a &= -2;
    }

    public final void k(lk lkVar) {
        int a = ((px) this.b).a();
        while (true) {
            a--;
            if (a < 0) {
                break;
            } else if (lkVar == ((px) this.b).d(a)) {
                px pxVar = (px) this.b;
                Object[] objArr = pxVar.c;
                Object obj = objArr[a];
                Object obj2 = py.a;
                if (obj != obj2) {
                    objArr[a] = obj2;
                    pxVar.a = true;
                }
            }
        }
        mp mpVar = (mp) ((qa) this.a).remove(lkVar);
        if (mpVar != null) {
            mp.b(mpVar);
        }
    }

    public final boolean l(lk lkVar) {
        mp mpVar = (mp) ((qa) this.a).get(lkVar);
        if (mpVar != null && (mpVar.a & 1) != 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [mo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0, types: [mo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [mo, java.lang.Object] */
    public final View m(int i, int i2, int i3, int i4) {
        ?? r0 = this.a;
        int d = r0.d();
        int c = r0.c();
        View view = null;
        int i5 = i;
        while (i5 != i2) {
            ?? r4 = this.a;
            View e = r4.e(i5);
            ((mn) this.b).c(d, c, r4.b(e), this.a.a(e));
            ((mn) this.b).b();
            ((mn) this.b).a(i3);
            mn mnVar = (mn) this.b;
            if (!mnVar.d()) {
                mnVar.b();
                ((mn) this.b).a(i4);
                int i6 = 1;
                if (true == ((mn) this.b).d()) {
                    view = e;
                }
                if (i2 <= i) {
                    i6 = -1;
                }
                i5 += i6;
            } else {
                return e;
            }
        }
        return view;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [mo, java.lang.Object] */
    public final boolean n(View view) {
        Object obj = this.b;
        ?? r1 = this.a;
        ((mn) obj).c(r1.d(), r1.c(), r1.b(view), r1.a(view));
        ((mn) this.b).b();
        ((mn) this.b).a(24579);
        return ((mn) this.b).d();
    }

    public final void o(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = ((TextView) this.b).getContext().obtainStyledAttributes(attributeSet, ed.i, i, 0);
        try {
            boolean z = true;
            if (obtainStyledAttributes.hasValue(14)) {
                z = obtainStyledAttributes.getBoolean(14, true);
            }
            obtainStyledAttributes.recycle();
            Object obj = this.a;
            zt.i();
            ((zt) ((bdx) obj).a).a.a = z;
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final amq p(lk lkVar, int i) {
        mp mpVar;
        amq amqVar;
        int b = ((qa) this.a).b(lkVar);
        if (b >= 0 && (mpVar = (mp) ((qa) this.a).f(b)) != null) {
            int i2 = mpVar.a;
            if ((i2 & i) != 0) {
                int i3 = (~i) & i2;
                mpVar.a = i3;
                if (i == 4) {
                    amqVar = mpVar.c;
                } else if (i == 8) {
                    amqVar = mpVar.d;
                } else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    ((qa) this.a).d(b);
                    mp.b(mpVar);
                }
                return amqVar;
            }
        }
        return null;
    }

    public final void q(lk lkVar, amq amqVar) {
        mp mpVar = (mp) ((qa) this.a).get(lkVar);
        if (mpVar == null) {
            Object obj = this.a;
            mpVar = mp.a();
            ((qa) obj).put(lkVar, mpVar);
        }
        mpVar.d = amqVar;
        mpVar.a |= 8;
    }

    public final void r(lk lkVar, amq amqVar) {
        mp mpVar = (mp) ((qa) this.a).get(lkVar);
        if (mpVar == null) {
            Object obj = this.a;
            mpVar = mp.a();
            ((qa) obj).put(lkVar, mpVar);
        }
        mpVar.c = amqVar;
        mpVar.a |= 4;
    }

    public final ComponentName s() {
        return ((FillRequest) this.b).getActivityComponent();
    }

    public final PresentationParams t() {
        return ((FillRequest) this.b).getPresentationParams();
    }

    public final AutofillValue u() {
        return ((FillRequest) this.b).getFocusedValue();
    }

    public final InlineSuggestionsRequest v() {
        return ((FillRequest) this.b).getInlineSuggestionsRequest();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [edc, java.lang.Object] */
    public final int w() {
        return this.b.a();
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.Collection, java.lang.Object] */
    public final bvw x(gba gbaVar) {
        final moh mohVar = new moh(gbaVar.d, gba.a);
        final ArrayList arrayList = (ArrayList) Collection.EL.stream(this.a).filter(new Predicate() { // from class: bvr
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
                return mohVar.contains(((bon) obj).c());
            }
        }).sorted(new Comparator() { // from class: bvs
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                gax c = ((bon) obj).c();
                List list = mohVar;
                return Integer.compare(list.indexOf(c), list.indexOf(((bon) obj2).c()));
            }
        }).collect(Collectors.toCollection(new Supplier() { // from class: bvt
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ArrayList();
            }
        }));
        Objects.requireNonNull(arrayList);
        lgq i = lgq.i(new Iterable() { // from class: bvu
            @Override // java.lang.Iterable
            public final Iterator iterator() {
                return arrayList.iterator();
            }
        });
        lgq lgqVar = (lgq) Collection.EL.stream(i).map(new eax(1)).collect(led.a);
        ecm ecmVar = ecm.a;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        doz.h(dor.e(dor.q(lgqVar, new Function() { // from class: bvv
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((bom) obj).a;
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        })), arrayList2);
        ecm f = doz.f(arrayList2, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        doz.h(dor.e(dor.q(lgqVar, new Function() { // from class: bvv
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo39andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((bom) obj).a;
            }

            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        })), arrayList4);
        ecm f2 = doz.f(arrayList4, arrayList5);
        if (gbaVar != null) {
            gbj b = gbj.b(gbaVar.e);
            if (b == null) {
                b = gbj.SUPPORT_ALL;
            }
            gbj gbjVar = b;
            if (gbjVar != null) {
                if (i != null) {
                    if (f != null) {
                        if (f2 != null) {
                            return new bvw(gbaVar, gbjVar, i, f, f2);
                        }
                        throw new NullPointerException("Null screenContextAllowlist");
                    }
                    throw new NullPointerException("Null autofillAllowlist");
                }
                throw new NullPointerException("Null candidateProviders");
            }
            throw new NullPointerException("Null uiMode");
        }
        throw new NullPointerException("Null rankerModel");
    }

    public final abs z(float[] fArr) {
        int n;
        int[] iArr = new int[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            float f = fArr[i];
            int binarySearch = Arrays.binarySearch((float[]) this.b, f);
            if (binarySearch >= 0) {
                n = ((int[]) this.a)[binarySearch];
            } else {
                int i2 = -(binarySearch + 1);
                if (i2 == 0) {
                    n = ((int[]) this.a)[0];
                } else {
                    int[] iArr2 = (int[]) this.a;
                    int length = iArr2.length - 1;
                    if (i2 == length) {
                        n = iArr2[length];
                    } else {
                        int i3 = i2 - 1;
                        float[] fArr2 = (float[]) this.b;
                        float f2 = fArr2[i3];
                        n = wp.n((f - f2) / (fArr2[i2] - f2), iArr2[i3], iArr2[i2]);
                    }
                }
            }
            iArr[i] = n;
        }
        return new abs(fArr, iArr);
    }

    public abs(bdx bdxVar, Executor executor) {
        this.a = bdxVar;
        this.b = executor;
    }

    public abs(Object obj, Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public abs(mo moVar) {
        this.a = moVar;
        this.b = new mn();
    }

    public abs(of ofVar, op opVar) {
        this.b = ofVar;
        this.a = opVar;
    }

    public abs(float[] fArr, int[] iArr) {
        this.b = fArr;
        this.a = iArr;
    }

    public abs(FillRequest fillRequest) {
        this.b = fillRequest;
        this.a = new bqm(fillRequest.getFocusedId());
    }

    public abs(byte[] bArr) {
        this.b = Choreographer.getInstance();
        this.a = Looper.myLooper();
    }

    public abs(char[] cArr) {
        this.a = new qa();
        this.b = new px();
    }

    public abs(EditText editText) {
        this.b = editText;
        zu zuVar = new zu(editText);
        this.a = zuVar;
        editText.addTextChangedListener(zuVar);
        editText.setEditableFactory(zp.a());
    }

    public abs() {
        this.a = new LinkedHashMap();
        this.b = new osh(null, null);
    }

    public abs(Map map) {
        ogo.e(map, "initialState");
        this.a = new LinkedHashMap();
        this.b = new osh(map);
    }
}
