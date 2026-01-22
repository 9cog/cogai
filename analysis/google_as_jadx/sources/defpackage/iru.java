package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: iru  reason: default package */
/* loaded from: classes.dex */
public final class iru {
    public final Object a;
    public Object b;
    public final Object c;

    private iru(Context context, TypedArray typedArray) {
        this.c = context;
        this.a = typedArray;
    }

    public static iru r(Context context, int i, int[] iArr) {
        return new iru(context, context.obtainStyledAttributes(i, iArr));
    }

    public static iru s(Context context, AttributeSet attributeSet, int[] iArr) {
        return new iru(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static iru t(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new iru(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [bqq, java.lang.Object] */
    public final synchronized List a(mft mftVar) {
        if (this.b == null) {
            this.b = (Map) Collection.EL.stream(this.c.a().e().a()).filter(new Predicate() { // from class: gzd
                public final /* synthetic */ Predicate and(Predicate predicate) {
                    return Predicate$CC.$default$and(this, predicate);
                }

                public final /* synthetic */ Predicate negate() {
                    return Predicate$CC.$default$negate(this);
                }

                public final /* synthetic */ Predicate or(Predicate predicate) {
                    return Predicate$CC.$default$or(this, predicate);
                }

                /* JADX WARN: Type inference failed for: r1v3, types: [bqq, java.lang.Object] */
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    gzk gzkVar;
                    hdg hdgVar = (hdg) obj;
                    if (hdgVar.b() != null && (gzkVar = (gzk) iru.this.c.f(hdgVar, gzk.a)) != null && !gzkVar.b.equals(mft.EXITED_VIEW)) {
                        return true;
                    }
                    return false;
                }
            }).collect(Collectors.groupingBy(new Function() { // from class: gze
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX WARN: Type inference failed for: r1v2, types: [bqq, java.lang.Object] */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((gzk) iru.this.c.f((hdg) obj, gzk.a)).b;
                }

                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }, new Supplier() { // from class: gzf
                @Override // java.util.function.Supplier
                public final Object get() {
                    if (r1 != 0) {
                        return new HashMap();
                    }
                    return new ArrayList();
                }
            }, Collectors.toCollection(new Supplier() { // from class: gzf
                @Override // java.util.function.Supplier
                public final Object get() {
                    if (r1 != 0) {
                        return new HashMap();
                    }
                    return new ArrayList();
                }
            })));
        }
        if (this.b.containsKey(mftVar)) {
            return (List) this.b.get(mftVar);
        }
        int i = lgq.d;
        return lmc.a;
    }

    public final void b(aax aaxVar) {
        Object obj = this.b;
        if (obj != null) {
            ((acc) obj).run();
        }
        acc accVar = new acc((aaz) this.a, aaxVar);
        this.b = accVar;
        Object obj2 = this.c;
        ogo.b(accVar);
        ((Handler) obj2).postAtFrontOfQueue(accVar);
    }

    public final int c(chu chuVar) {
        chq j = chuVar.j();
        chq chqVar = chq.TRANSCRIPTION;
        if (j == chqVar) {
            this.b = chqVar;
            return 2;
        }
        chq j2 = chuVar.j();
        chq chqVar2 = chq.SONG_EVENT;
        if (j2 == chqVar2) {
            ((chx) this.a).d();
            this.b = chq.SONG_EVENT;
            return 2;
        } else if (chuVar.j() == chq.SOUND_EVENT) {
            Object obj = this.b;
            if (obj != null && obj == chqVar2 && ((chj) chuVar).a.equals(chz.MUSIC)) {
                chx chxVar = (chx) this.a;
                if (!chxVar.e()) {
                    chxVar.b();
                    ((chx) this.c).b();
                    return 3;
                }
            }
            Object obj2 = this.b;
            if (obj2 != null && obj2 == chq.SONG_EVENT) {
                chx chxVar2 = (chx) this.c;
                if (!chxVar2.e()) {
                    chxVar2.b();
                    return 3;
                }
            }
            this.b = chq.SOUND_EVENT;
            return 2;
        } else {
            this.b = chuVar.j();
            return 2;
        }
    }

    public final int d(int i, int i2) {
        return ((TypedArray) this.a).getDimensionPixelOffset(i, i2);
    }

    public final int e(int i, int i2) {
        return ((TypedArray) this.a).getDimensionPixelSize(i, i2);
    }

    public final int f(int i, int i2) {
        return ((TypedArray) this.a).getInt(i, i2);
    }

    public final int g(int i, int i2) {
        return ((TypedArray) this.a).getInteger(i, i2);
    }

    public final int h(int i, int i2) {
        return ((TypedArray) this.a).getLayoutDimension(i, i2);
    }

    public final int i(int i, int i2) {
        return ((TypedArray) this.a).getResourceId(i, i2);
    }

    public final ColorStateList j(int i) {
        int resourceId;
        ColorStateList c;
        if (((TypedArray) this.a).hasValue(i) && (resourceId = ((TypedArray) this.a).getResourceId(i, 0)) != 0 && (c = tx.c((Context) this.c, resourceId)) != null) {
            return c;
        }
        return ((TypedArray) this.a).getColorStateList(i);
    }

    public final Drawable k(int i) {
        int resourceId;
        if (((TypedArray) this.a).hasValue(i) && (resourceId = ((TypedArray) this.a).getResourceId(i, 0)) != 0) {
            return a.T((Context) this.c, resourceId);
        }
        return ((TypedArray) this.a).getDrawable(i);
    }

    public final Drawable l(int i) {
        int resourceId;
        if (((TypedArray) this.a).hasValue(i) && (resourceId = ((TypedArray) this.a).getResourceId(i, 0)) != 0) {
            return hd.d().g((Context) this.c, resourceId);
        }
        return null;
    }

    public final CharSequence m(int i) {
        return ((TypedArray) this.a).getText(i);
    }

    public final String n(int i) {
        return ((TypedArray) this.a).getString(i);
    }

    public final void o() {
        ((TypedArray) this.a).recycle();
    }

    public final boolean p(int i, boolean z) {
        return ((TypedArray) this.a).getBoolean(i, z);
    }

    public final boolean q(int i) {
        return ((TypedArray) this.a).hasValue(i);
    }

    public iru(bkc bkcVar, bjy bjyVar) {
        this.a = bkcVar;
        this.c = bjyVar;
    }

    public iru(irl irlVar) {
        this.c = new ilb();
        this.a = irlVar;
    }

    public iru(byte[] bArr) {
        this.c = new out(null, null);
        this.a = new out(null, null);
        this.b = new rd[32];
    }

    public iru() {
        this.a = new chx(15);
        this.c = new chx(2);
    }

    public iru(abc abcVar) {
        this.a = new aaz(abcVar);
        this.c = new Handler();
    }

    public iru(bqq bqqVar) {
        this.c = bqqVar;
        this.a = new icq(bqqVar.a().e());
    }
}
