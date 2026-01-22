package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.v7.app.AlertController$RecycleListView;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: cu  reason: default package */
/* loaded from: classes.dex */
public final class cu extends du implements DialogInterface {
    public final cs a;

    /* JADX INFO: Access modifiers changed from: protected */
    public cu(Context context, int i) {
        super(context, a(context, i));
        this.a = new cs(getContext(), this, getWindow());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(Context context, int i) {
        if ((i >>> 24) > 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x026c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x027c  */
    @Override // defpackage.du, defpackage.nk, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onCreate(Bundle bundle) {
        boolean z;
        ViewGroup d;
        ViewGroup d2;
        TextView textView;
        boolean z2;
        TypedValue typedValue;
        boolean z3;
        int i;
        boolean z4;
        View findViewById;
        ListView listView;
        ListView listView2;
        ListAdapter listAdapter;
        int i2;
        int i3;
        int i4;
        View findViewById2;
        View findViewById3;
        super.onCreate(bundle);
        cs csVar = this.a;
        int i5 = csVar.C;
        csVar.b.setContentView(csVar.B);
        View findViewById4 = csVar.c.findViewById(R.id.parentPanel);
        View findViewById5 = findViewById4.findViewById(R.id.topPanel);
        View findViewById6 = findViewById4.findViewById(R.id.contentPanel);
        View findViewById7 = findViewById4.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) findViewById4.findViewById(R.id.customPanel);
        View view = csVar.g;
        int i6 = 0;
        if (view == null) {
            if (csVar.h != 0) {
                view = LayoutInflater.from(csVar.a).inflate(csVar.h, viewGroup, false);
            } else {
                view = null;
            }
        }
        if (view != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z || !cs.b(view)) {
            csVar.c.setFlags(131072, 131072);
            if (!z) {
                viewGroup.setVisibility(8);
                View findViewById8 = viewGroup.findViewById(R.id.topPanel);
                View findViewById9 = viewGroup.findViewById(R.id.contentPanel);
                View findViewById10 = viewGroup.findViewById(R.id.buttonPanel);
                d = cs.d(findViewById8, findViewById5);
                ViewGroup d3 = cs.d(findViewById9, findViewById6);
                d2 = cs.d(findViewById10, findViewById7);
                csVar.s = (NestedScrollView) csVar.c.findViewById(R.id.scrollView);
                csVar.s.setFocusable(false);
                csVar.s.setNestedScrollingEnabled(false);
                csVar.x = (TextView) d3.findViewById(16908299);
                textView = csVar.x;
                if (textView != null) {
                    CharSequence charSequence = csVar.e;
                    if (charSequence != null) {
                        textView.setText(charSequence);
                    } else {
                        textView.setVisibility(8);
                        csVar.s.removeView(csVar.x);
                        if (csVar.f != null) {
                            ViewGroup viewGroup2 = (ViewGroup) csVar.s.getParent();
                            int indexOfChild = viewGroup2.indexOfChild(csVar.s);
                            viewGroup2.removeViewAt(indexOfChild);
                            viewGroup2.addView(csVar.f, indexOfChild, new ViewGroup.LayoutParams(-1, -1));
                        } else {
                            d3.setVisibility(8);
                        }
                    }
                }
                csVar.j = (Button) d2.findViewById(16908313);
                csVar.j.setOnClickListener(csVar.J);
                if (!TextUtils.isEmpty(csVar.k)) {
                    csVar.j.setVisibility(8);
                    z2 = false;
                } else {
                    csVar.j.setText(csVar.k);
                    csVar.j.setVisibility(0);
                    z2 = true;
                }
                csVar.m = (Button) d2.findViewById(16908314);
                csVar.m.setOnClickListener(csVar.J);
                if (!TextUtils.isEmpty(csVar.n)) {
                    csVar.m.setVisibility(8);
                } else {
                    csVar.m.setText(csVar.n);
                    csVar.m.setVisibility(0);
                    z2 |= true;
                }
                csVar.p = (Button) d2.findViewById(16908315);
                csVar.p.setOnClickListener(csVar.J);
                if (!TextUtils.isEmpty(csVar.q)) {
                    csVar.p.setVisibility(8);
                } else {
                    csVar.p.setText(csVar.q);
                    csVar.p.setVisibility(0);
                    z2 |= true;
                }
                Context context = csVar.a;
                typedValue = new TypedValue();
                context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
                if (typedValue.data != 0) {
                    if (z2) {
                        cs.c(csVar.j);
                    } else if (z2) {
                        cs.c(csVar.m);
                    } else if (z2) {
                        cs.c(csVar.p);
                    }
                    if (csVar.y != null) {
                        d.addView(csVar.y, 0, new ViewGroup.LayoutParams(-1, -2));
                        csVar.c.findViewById(R.id.title_template).setVisibility(8);
                    } else {
                        csVar.v = (ImageView) csVar.c.findViewById(16908294);
                        if (!TextUtils.isEmpty(csVar.d) && csVar.H) {
                            csVar.w = (TextView) csVar.c.findViewById(R.id.alertTitle);
                            csVar.w.setText(csVar.d);
                            int i7 = csVar.t;
                            Drawable drawable = csVar.u;
                            if (drawable != null) {
                                csVar.v.setImageDrawable(drawable);
                            } else {
                                csVar.w.setPadding(csVar.v.getPaddingLeft(), csVar.v.getPaddingTop(), csVar.v.getPaddingRight(), csVar.v.getPaddingBottom());
                                csVar.v.setVisibility(8);
                            }
                        } else {
                            csVar.c.findViewById(R.id.title_template).setVisibility(8);
                            csVar.v.setVisibility(8);
                            d.setVisibility(8);
                        }
                    }
                    if (viewGroup == null && viewGroup.getVisibility() != 8) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (d == null && d.getVisibility() != 8) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if (d2 == null && d2.getVisibility() != 8) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (!z4 && d3 != null && (findViewById3 = d3.findViewById(R.id.textSpacerNoButtons)) != null) {
                        findViewById3.setVisibility(0);
                    }
                    if (i != 0) {
                        NestedScrollView nestedScrollView = csVar.s;
                        if (nestedScrollView != null) {
                            nestedScrollView.setClipToPadding(true);
                        }
                        if (csVar.e == null && csVar.f == null) {
                            findViewById2 = null;
                        } else {
                            findViewById2 = d.findViewById(R.id.titleDividerNoCustom);
                        }
                        if (findViewById2 != null) {
                            findViewById2.setVisibility(0);
                        }
                    } else if (d3 != null && (findViewById = d3.findViewById(R.id.textSpacerNoTitle)) != null) {
                        findViewById.setVisibility(0);
                    }
                    listView = csVar.f;
                    if (listView instanceof AlertController$RecycleListView) {
                        if (z4) {
                            if (i == 0) {
                                i2 = 0;
                            }
                        } else {
                            i2 = i;
                        }
                        AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) listView;
                        int paddingLeft = alertController$RecycleListView.getPaddingLeft();
                        if (i2 != 0) {
                            i3 = alertController$RecycleListView.getPaddingTop();
                        } else {
                            i3 = alertController$RecycleListView.a;
                        }
                        int paddingRight = alertController$RecycleListView.getPaddingRight();
                        if (z4) {
                            i4 = alertController$RecycleListView.getPaddingBottom();
                        } else {
                            i4 = alertController$RecycleListView.b;
                        }
                        alertController$RecycleListView.setPadding(paddingLeft, i3, paddingRight, i4);
                    }
                    if (!z3) {
                        View view2 = csVar.f;
                        if (view2 == null) {
                            view2 = csVar.s;
                        }
                        if (view2 != null) {
                            if (true == z4) {
                                i6 = 2;
                            }
                            int i8 = i | i6;
                            View findViewById11 = csVar.c.findViewById(R.id.scrollIndicatorUp);
                            View findViewById12 = csVar.c.findViewById(R.id.scrollIndicatorDown);
                            int i9 = wt.a;
                            wo.b(view2, i8, 3);
                            if (findViewById11 != null) {
                                d3.removeView(findViewById11);
                            }
                            if (findViewById12 != null) {
                                d3.removeView(findViewById12);
                            }
                        }
                    }
                    listView2 = csVar.f;
                    if (listView2 != null && (listAdapter = csVar.z) != null) {
                        listView2.setAdapter(listAdapter);
                        int i10 = csVar.A;
                        if (i10 >= 0) {
                            listView2.setItemChecked(i10, true);
                            listView2.setSelection(i10);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!z2) {
                    d2.setVisibility(8);
                }
                if (csVar.y != null) {
                }
                if (viewGroup == null) {
                }
                z3 = false;
                if (d == null) {
                }
                i = 0;
                if (d2 == null) {
                }
                z4 = false;
                if (!z4) {
                    findViewById3.setVisibility(0);
                }
                if (i != 0) {
                }
                listView = csVar.f;
                if (listView instanceof AlertController$RecycleListView) {
                }
                if (!z3) {
                }
                listView2 = csVar.f;
                if (listView2 != null) {
                    return;
                }
                return;
            }
        }
        ((FrameLayout) csVar.c.findViewById(R.id.custom)).addView(view, new ViewGroup.LayoutParams(-1, -1));
        boolean z5 = csVar.i;
        if (csVar.f != null) {
            ((js) viewGroup.getLayoutParams()).weight = 0.0f;
        }
        View findViewById82 = viewGroup.findViewById(R.id.topPanel);
        View findViewById92 = viewGroup.findViewById(R.id.contentPanel);
        View findViewById102 = viewGroup.findViewById(R.id.buttonPanel);
        d = cs.d(findViewById82, findViewById5);
        ViewGroup d32 = cs.d(findViewById92, findViewById6);
        d2 = cs.d(findViewById102, findViewById7);
        csVar.s = (NestedScrollView) csVar.c.findViewById(R.id.scrollView);
        csVar.s.setFocusable(false);
        csVar.s.setNestedScrollingEnabled(false);
        csVar.x = (TextView) d32.findViewById(16908299);
        textView = csVar.x;
        if (textView != null) {
        }
        csVar.j = (Button) d2.findViewById(16908313);
        csVar.j.setOnClickListener(csVar.J);
        if (!TextUtils.isEmpty(csVar.k)) {
        }
        csVar.m = (Button) d2.findViewById(16908314);
        csVar.m.setOnClickListener(csVar.J);
        if (!TextUtils.isEmpty(csVar.n)) {
        }
        csVar.p = (Button) d2.findViewById(16908315);
        csVar.p.setOnClickListener(csVar.J);
        if (!TextUtils.isEmpty(csVar.q)) {
        }
        Context context2 = csVar.a;
        typedValue = new TypedValue();
        context2.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
        }
        if (!z2) {
        }
        if (csVar.y != null) {
        }
        if (viewGroup == null) {
        }
        z3 = false;
        if (d == null) {
        }
        i = 0;
        if (d2 == null) {
        }
        z4 = false;
        if (!z4) {
        }
        if (i != 0) {
        }
        listView = csVar.f;
        if (listView instanceof AlertController$RecycleListView) {
        }
        if (!z3) {
        }
        listView2 = csVar.f;
        if (listView2 != null) {
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.a.s;
        if (nestedScrollView != null && nestedScrollView.m(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.a.s;
        if (nestedScrollView != null && nestedScrollView.m(keyEvent)) {
            return true;
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // defpackage.du, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.a.a(charSequence);
    }
}
