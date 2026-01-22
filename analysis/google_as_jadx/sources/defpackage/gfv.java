package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.as.R;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: gfv  reason: default package */
/* loaded from: classes.dex */
public abstract class gfv extends ggb {
    public Set ae;
    boolean af = false;
    emp ag;
    public hnd ah;
    public ebm d;

    @Override // defpackage.aen, defpackage.ac
    public final View H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View H = super.H(layoutInflater, viewGroup, bundle);
        Context context = ((View) Objects.requireNonNull(H)).getContext();
        aaz aazVar = this.ac;
        hnd hndVar = this.ah;
        ArrayList arrayList = new ArrayList();
        String string = context.getString(R.string.clear_data_ui_default_title);
        doz.m((List) Collection.EL.stream(this.ae).map(new Function() { // from class: gfs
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
                    return ((ekd) obj).f();
                }
                return (ekc) ((Optional) obj).get();
            }

            public final /* synthetic */ Function compose(Function function) {
                if (r1 != 0) {
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
        }).filter(new Predicate() { // from class: gfr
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
                return ((Optional) obj).isPresent();
            }
        }).map(new Function() { // from class: gfs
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
                    return ((ekd) obj).f();
                }
                return (ekc) ((Optional) obj).get();
            }

            public final /* synthetic */ Function compose(Function function) {
                if (r1 != 0) {
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
        }).collect(Collectors.toCollection(new Supplier() { // from class: gft
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ArrayList();
            }
        })), arrayList);
        this.ag = doz.w(context, aazVar, new Runnable() { // from class: gfu
            @Override // java.lang.Runnable
            public final void run() {
                gfv.this.af = false;
            }
        }, gfq.a(context), string, arrayList, hndVar);
        return H;
    }

    @Override // defpackage.aen, defpackage.ac
    public final void W(View view, Bundle bundle) {
        super.W(view, bundle);
        if (bundle != null) {
            boolean z = bundle.getBoolean("AsiSettingsFragment.SHOWING_CLEAR_DATA_DIALOG");
            this.af = z;
            emp empVar = this.ag;
            if (z && empVar != null) {
                empVar.c(view.getContext());
            }
        }
    }

    @Override // defpackage.aen, defpackage.ac
    public final void h() {
        super.h();
        this.ag = null;
    }

    @Override // defpackage.aen, defpackage.ac
    public final void j(Bundle bundle) {
        super.j(bundle);
        bundle.putBoolean("AsiSettingsFragment.SHOWING_CLEAR_DATA_DIALOG", this.af);
    }
}
