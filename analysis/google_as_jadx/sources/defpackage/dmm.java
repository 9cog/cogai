package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.as.R;
import j$.util.Collection;
import j$.util.Comparator;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;
/* compiled from: PG */
/* renamed from: dmm  reason: default package */
/* loaded from: classes.dex */
public final class dmm extends kp implements clw {
    public final LayoutInflater d;
    protected lgq e;
    protected dni f;
    private Locale g;
    private final cji h;

    public dmm(Context context, cji cjiVar) {
        this.d = LayoutInflater.from(context);
        int i = lgq.d;
        this.e = lmc.a;
        this.g = Locale.ROOT;
        this.f = null;
        this.h = cjiVar;
    }

    @Override // defpackage.clo
    public final void aY(lgy lgyVar) {
        Stream sorted = Collection.EL.stream(lgyVar.entrySet()).filter(new Predicate() { // from class: dmk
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
                if (((Map.Entry) obj).getValue() == cll.DOWNLOADED) {
                    return true;
                }
                return false;
            }
        }).map(new Function() { // from class: dml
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
                    return (Locale) ((Map.Entry) obj).getKey();
                }
                return ((Locale) obj).getDisplayLanguage();
            }

            public final /* synthetic */ Function compose(Function function) {
                if (r1 != 0) {
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
        }).sorted(Comparator.CC.comparing(new Function() { // from class: dml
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
                    return (Locale) ((Map.Entry) obj).getKey();
                }
                return ((Locale) obj).getDisplayLanguage();
            }

            public final /* synthetic */ Function compose(Function function) {
                if (r1 != 0) {
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
        }));
        int i = lgq.d;
        this.e = (lgq) sorted.collect(led.a);
        o();
        dni dniVar = this.f;
        if (dniVar != null) {
            dor.a(new dmz(dniVar, 3));
        }
    }

    @Override // defpackage.kp
    public final int b() {
        return this.e.size();
    }

    @Override // defpackage.kp
    public final /* bridge */ /* synthetic */ lk e(ViewGroup viewGroup, int i) {
        return new dmi(this.d.inflate(R.layout.language_picker_entry, viewGroup, false), this.h);
    }

    @Override // defpackage.kp
    public final /* bridge */ /* synthetic */ void h(lk lkVar, int i) {
        int i2;
        dmi dmiVar = (dmi) lkVar;
        final Locale locale = (Locale) this.e.get(i);
        boolean equals = locale.equals(this.g);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: dmj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dni dniVar = dmm.this.f;
                if (dniVar != null) {
                    dor.a(new dms(dniVar, locale, 9));
                }
            }
        };
        dmiVar.v.setText(clu.b(locale));
        View view = dmiVar.t;
        int i3 = 8;
        if (true != equals) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        view.setVisibility(i2);
        dmiVar.u.setVisibility(i2);
        dmiVar.a.setOnClickListener(onClickListener);
        TextView textView = dmiVar.w;
        if (true == dmiVar.s.t().contains(locale)) {
            i3 = 0;
        }
        textView.setVisibility(i3);
    }

    @Override // defpackage.clw
    public final void j(Locale locale) {
        int indexOf = this.e.indexOf(this.g);
        int indexOf2 = this.e.indexOf(locale);
        this.g = locale;
        if (indexOf >= 0) {
            p(indexOf);
        }
        if (indexOf2 >= 0) {
            p(indexOf2);
        }
    }

    @Override // defpackage.clw
    public final /* synthetic */ void a() {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void f() {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void g() {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void i() {
    }

    @Override // defpackage.clo
    public final /* synthetic */ void c(boolean z) {
    }

    @Override // defpackage.clw
    public final /* synthetic */ void d(Locale locale) {
    }

    @Override // defpackage.clw
    public final void k(Optional optional, dzi dziVar) {
    }
}
