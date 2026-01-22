package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.support.v7.app.AlertController$RecycleListView;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
/* compiled from: PG */
/* renamed from: ct  reason: default package */
/* loaded from: classes.dex */
public class ct {
    public final cp a;
    private final int b;

    public ct(Context context) {
        this(context, cu.a(context, 0));
    }

    public final Context a() {
        return this.a.a;
    }

    public cu b() {
        int i;
        ListAdapter listAdapter;
        cu cuVar = new cu(this.a.a, this.b);
        cs csVar = cuVar.a;
        cp cpVar = this.a;
        View view = cpVar.e;
        if (view != null) {
            csVar.y = view;
        } else {
            CharSequence charSequence = cpVar.d;
            if (charSequence != null) {
                csVar.a(charSequence);
            }
            Drawable drawable = cpVar.c;
            if (drawable != null) {
                csVar.u = drawable;
                csVar.t = 0;
                ImageView imageView = csVar.v;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    csVar.v.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = cpVar.f;
        if (charSequence2 != null) {
            csVar.e = charSequence2;
            TextView textView = csVar.x;
            if (textView != null) {
                textView.setText(charSequence2);
            }
        }
        CharSequence charSequence3 = cpVar.g;
        if (charSequence3 != null) {
            csVar.e(-1, charSequence3, cpVar.h);
        }
        CharSequence charSequence4 = cpVar.i;
        if (charSequence4 != null) {
            csVar.e(-2, charSequence4, cpVar.j);
        }
        CharSequence charSequence5 = cpVar.k;
        if (charSequence5 != null) {
            csVar.e(-3, charSequence5, cpVar.l);
        }
        if (cpVar.n != null || cpVar.o != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) cpVar.b.inflate(csVar.D, (ViewGroup) null);
            if (cpVar.t) {
                listAdapter = new cm(cpVar, cpVar.a, csVar.E, cpVar.n, alertController$RecycleListView);
            } else {
                if (cpVar.u) {
                    i = csVar.F;
                } else {
                    i = csVar.G;
                }
                listAdapter = cpVar.o;
                if (listAdapter == null) {
                    listAdapter = new cr(cpVar.a, i, cpVar.n);
                }
            }
            csVar.z = listAdapter;
            csVar.A = cpVar.v;
            if (cpVar.p != null) {
                alertController$RecycleListView.setOnItemClickListener(new cn(cpVar, csVar));
            } else if (cpVar.w != null) {
                alertController$RecycleListView.setOnItemClickListener(new co(cpVar, alertController$RecycleListView, csVar));
            }
            if (cpVar.u) {
                alertController$RecycleListView.setChoiceMode(1);
            } else if (cpVar.t) {
                alertController$RecycleListView.setChoiceMode(2);
            }
            csVar.f = alertController$RecycleListView;
        }
        View view2 = cpVar.r;
        if (view2 != null) {
            csVar.g = view2;
            csVar.h = 0;
            csVar.i = false;
        } else {
            int i2 = cpVar.q;
            if (i2 != 0) {
                csVar.g = null;
                csVar.h = i2;
                csVar.i = false;
            }
        }
        cuVar.setCancelable(true);
        cuVar.setCanceledOnTouchOutside(true);
        cuVar.setOnCancelListener(null);
        cuVar.setOnDismissListener(null);
        DialogInterface.OnKeyListener onKeyListener = this.a.m;
        if (onKeyListener != null) {
            cuVar.setOnKeyListener(onKeyListener);
        }
        return cuVar;
    }

    public final void c(Drawable drawable) {
        this.a.c = drawable;
    }

    public final void d(CharSequence charSequence) {
        this.a.f = charSequence;
    }

    public final void e(int i, DialogInterface.OnClickListener onClickListener) {
        cp cpVar = this.a;
        cpVar.i = cpVar.a.getText(i);
        cpVar.j = onClickListener;
    }

    public final void f(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        cp cpVar = this.a;
        cpVar.i = charSequence;
        cpVar.j = onClickListener;
    }

    public final void g(int i, DialogInterface.OnClickListener onClickListener) {
        cp cpVar = this.a;
        cpVar.g = cpVar.a.getText(i);
        cpVar.h = onClickListener;
    }

    public final void h(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        cp cpVar = this.a;
        cpVar.g = charSequence;
        cpVar.h = onClickListener;
    }

    public final void i(CharSequence charSequence) {
        this.a.d = charSequence;
    }

    public final void j(int i) {
        cp cpVar = this.a;
        cpVar.r = null;
        cpVar.q = i;
    }

    public final void k(View view) {
        cp cpVar = this.a;
        cpVar.r = view;
        cpVar.q = 0;
    }

    public ct(Context context, int i) {
        this.a = new cp(new ContextThemeWrapper(context, cu.a(context, i)));
        this.b = i;
    }
}
