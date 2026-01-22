package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: cd  reason: default package */
/* loaded from: classes.dex */
public enum cd {
    REMOVED,
    VISIBLE,
    GONE,
    INVISIBLE;

    public final void a(View view, ViewGroup viewGroup) {
        ogo.e(view, "view");
        ogo.e(viewGroup, "container");
        int ordinal = ordinal();
        ViewGroup viewGroup2 = null;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        if (bd.V(2)) {
                            Objects.toString(view);
                        }
                        view.setVisibility(4);
                        return;
                    }
                    return;
                }
                if (bd.V(2)) {
                    Objects.toString(view);
                }
                view.setVisibility(8);
                return;
            }
            if (bd.V(2)) {
                Objects.toString(view);
            }
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) parent;
            }
            if (viewGroup2 == null) {
                if (bd.V(2)) {
                    Objects.toString(view);
                    Objects.toString(viewGroup);
                }
                viewGroup.addView(view);
            }
            view.setVisibility(0);
            return;
        }
        ViewParent parent2 = view.getParent();
        if (parent2 instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) parent2;
        }
        if (viewGroup2 != null) {
            if (bd.V(2)) {
                Objects.toString(view);
                Objects.toString(viewGroup2);
            }
            viewGroup2.removeView(view);
        }
    }
}
