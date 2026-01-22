package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.icu.util.ULocale;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.as.R;
import j$.util.Comparator;
import j$.util.List;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: gts  reason: default package */
/* loaded from: classes.dex */
public final class gts extends kp {
    public final Context d;
    public final gtt e;
    public final int f;
    public final String g;
    private final List i = new ArrayList();
    private String j = "";
    public boolean h = false;

    public gts(Context context, gtt gttVar, int i, String str) {
        this.d = context;
        this.e = gttVar;
        this.f = i;
        this.g = str;
    }

    private final gsf w(int i) {
        boolean z = false;
        if (i >= 0 && i < this.i.size()) {
            z = true;
        }
        hgz.T(z);
        return (gsf) this.i.get(i);
    }

    @Override // defpackage.kp
    public final int b() {
        return this.i.size();
    }

    @Override // defpackage.kp
    public final int ba(int i) {
        return 0;
    }

    @Override // defpackage.kp
    public final lk e(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new gtr(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.auto_translate_activity_adapter_item, viewGroup, false));
        }
        throw new IllegalArgumentException(a.ar(i, "there is no type that matches the type ", " + make sure your using types correctly"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void f(List list, int i) {
        this.i.clear();
        this.i.addAll(list);
        if (i == 1) {
            List.EL.sort(this.i, new Comparator() { // from class: gto
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    gsf gsfVar = (gsf) obj;
                    boolean z = gsfVar.e;
                    gsf gsfVar2 = (gsf) obj2;
                    boolean z2 = gsfVar2.e;
                    if (z) {
                        return -1;
                    }
                    if (z2) {
                        return 1;
                    }
                    return gvo.c(gsfVar.a).compareTo(gvo.c(gsfVar2.a));
                }
            });
        } else {
            List.EL.sort(this.i, Comparator.CC.comparing(new Function() { // from class: gtp
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return gvo.c(((gsf) obj).a);
                }

                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }));
        }
        o();
    }

    @Override // defpackage.kp
    public final void h(lk lkVar, int i) {
        boolean z;
        int i2;
        Drawable c;
        int i3;
        float f;
        int i4;
        if (w(i) != null) {
            z = true;
        } else {
            z = false;
        }
        hgz.T(z);
        gtr gtrVar = (gtr) lkVar;
        gsf w = w(i);
        int i5 = gtr.D;
        gtrVar.B = w;
        gtrVar.s.setText(gvo.c(w.a));
        TextView textView = gtrVar.s;
        gts gtsVar = gtrVar.C;
        textView.setEnabled(true);
        TextView textView2 = gtrVar.t;
        ULocale a = gvo.a(w.a);
        textView2.setText(gvo.b(a.getDisplayName(a)));
        TextView textView3 = gtrVar.t;
        gts gtsVar2 = gtrVar.C;
        textView3.setEnabled(true);
        TextView textView4 = gtrVar.t;
        if (true != gtrVar.C.h) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        textView4.setVisibility(i2);
        if (gtrVar.C.f == 5) {
            gtrVar.w.setVisibility(8);
            gtrVar.v.setVisibility(8);
            gtrVar.D();
        } else {
            gtrVar.w.setVisibility(8);
            if (gvo.d(w.b)) {
                gtrVar.v.setVisibility(8);
                gtrVar.z.setVisibility(0);
                gtrVar.y.setVisibility(8);
                gtrVar.C(gtrVar.A);
            } else {
                int i6 = gtrVar.B.b;
                gts gtsVar3 = gtrVar.C;
                if (gtsVar3.f == 1) {
                    c = gsc.c(gtsVar3.d, R.drawable.quantum_gm_ic_file_download_gm_grey_24, 16843829);
                } else if (i6 == 2) {
                    c = gsc.c(gtsVar3.d, R.drawable.quantum_gm_ic_check_circle_filled_gm_grey_24, 16843282);
                } else if (gvo.e(i6)) {
                    Context context = gtsVar3.d;
                    c = gsc.d(context, R.drawable.quantum_gm_ic_report_problem_vd_theme_24, context.getColor(R.color.error_icon_color));
                } else {
                    c = gsc.c(gtsVar3.d, R.drawable.quantum_gm_ic_file_download_gm_grey_24, 16843829);
                }
                gtrVar.y.setImageDrawable(c);
                gtrVar.v.setVisibility(8);
                gtrVar.z.setVisibility(8);
                gtrVar.y.setVisibility(0);
                gtrVar.C(gtrVar.A);
            }
        }
        gts gtsVar4 = gtrVar.C;
        int i7 = gtsVar4.f;
        if (i7 != 2 && i7 != 4 && i7 != 7 && i7 != 9) {
            if (i7 == 3 || i7 == 8) {
                View view = gtrVar.x;
                if (true != TextUtils.equals(gtsVar4.g, gtrVar.B.a)) {
                    i4 = 4;
                } else {
                    i4 = 0;
                }
                view.setVisibility(i4);
            }
        } else {
            View view2 = gtrVar.x;
            if (true != gtrVar.B.e) {
                i3 = 4;
            } else {
                i3 = 0;
            }
            view2.setVisibility(i3);
        }
        int i8 = gtrVar.C.f;
        if (i8 == 6 || i8 == 7 || i8 == 8 || i8 == 9) {
            int i9 = gtrVar.B.g;
            if ((i9 & 2) == 2 && (i9 & 16) == 16) {
                gtrVar.u.setVisibility(0);
            } else {
                gtrVar.u.setVisibility(8);
            }
        }
        int i10 = this.f;
        if (i10 != 3 && i10 != 4 && i10 != 8 && i10 != 9) {
            return;
        }
        boolean equals = TextUtils.equals(w(i).a, this.j);
        View view3 = lkVar.a;
        if (true != equals) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        view3.setAlpha(f);
        lkVar.a.setEnabled(!equals);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void v(String str) {
        this.j = str;
        for (int i = 0; i < this.i.size(); i++) {
            if (TextUtils.equals(((gsf) this.i.get(i)).a, str)) {
                p(i);
                return;
            }
        }
    }
}
