package com.google.android.apps.miphone.aiai.settings.ui.user;

import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.apps.miphone.aiai.settings.ui.user.ClearDataActivity;
import com.google.android.as.R;
import j$.util.Collection;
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
/* loaded from: classes.dex */
public class ClearDataActivity extends gga {
    public Set p;
    public hnd q;

    @Override // defpackage.gga, defpackage.ah, defpackage.ni, defpackage.ch, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        setContentView(frameLayout);
        hnd hndVar = this.q;
        ArrayList arrayList = new ArrayList();
        String string = getString(R.string.clear_data_ui_default_title);
        doz.m((List) Collection.EL.stream(this.p).map(new Function() { // from class: gfn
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
        }).filter(new Predicate() { // from class: gfm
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
        }).map(new Function() { // from class: gfn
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
        }).collect(Collectors.toCollection(new Supplier() { // from class: gfo
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ArrayList();
            }
        })), arrayList);
        CharSequence a = gfq.a(this);
        doz.w(this, this.f, new Runnable() { // from class: gfp
            @Override // java.lang.Runnable
            public final void run() {
                ClearDataActivity.this.finish();
            }
        }, a, string, arrayList, hndVar).c(this);
    }
}
