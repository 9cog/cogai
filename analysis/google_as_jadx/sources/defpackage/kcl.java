package defpackage;

import android.app.UiModeManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: kcl  reason: default package */
/* loaded from: classes.dex */
public final class kcl {
    public static final /* synthetic */ int a = 0;
    private static final Rect b = new Rect();

    public static int a(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        if (configuration.smallestScreenWidthDp >= 411) {
            return f(context, R.dimen.survey_prompt_max_width_sw_411);
        }
        if (configuration.smallestScreenWidthDp >= 380) {
            return f(context, R.dimen.survey_prompt_max_width_sw_380);
        }
        if (configuration.smallestScreenWidthDp >= 320) {
            return f(context, R.dimen.survey_prompt_max_width_sw_320);
        }
        if (configuration.smallestScreenWidthDp >= 240) {
            return f(context, R.dimen.survey_prompt_max_width_sw_240);
        }
        return f(context, R.dimen.survey_prompt_max_width);
    }

    public static int b(ViewGroup viewGroup, View view, int i, int i2, View view2, View view3, boolean z) {
        if (viewGroup != view) {
            if (viewGroup.getChildCount() == 0) {
                return i2;
            }
            int i3 = 0;
            view.measure(i, View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredHeight = view.getMeasuredHeight();
            if (z) {
                return View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            }
            Resources resources = view.getContext().getResources();
            Rect rect = b;
            view.getWindowVisibleDisplayFrame(rect);
            int height = rect.height();
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.survey_answer_min_height_for_scrolling);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.survey_card_vertical_margin);
            if (view3 != null) {
                kgj kgjVar = kcr.c;
                Context context = kcr.b;
                kcr.b();
                i3 = view3.getMeasuredHeight();
            }
            int height2 = height - view2.getHeight();
            int i4 = dimensionPixelSize2 + dimensionPixelSize2 + i3;
            if (measuredHeight + i4 > height && height2 - i4 > dimensionPixelSize) {
                measuredHeight = height - i4;
            }
            return View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        }
        throw new IllegalStateException("contentView should be the single child of containerViewGroup");
    }

    public static void c(ImageView imageView, Integer num) {
        if (num != null && num.intValue() != 0) {
            imageView.setImageResource(num.intValue());
            imageView.setVisibility(0);
            return;
        }
        imageView.setVisibility(8);
    }

    public static boolean d(Context context) {
        if (((UiModeManager) context.getSystemService("uimode")).getCurrentModeType() == 3) {
            return true;
        }
        return false;
    }

    public static void e(final View view, final View view2, final int i, final int i2) {
        view.post(new Runnable() { // from class: kck
            @Override // java.lang.Runnable
            public final void run() {
                int i3 = kcl.a;
                Rect rect = new Rect();
                View view3 = view2;
                view3.getHitRect(rect);
                rect.top -= 2131167019;
                rect.left = rect.left;
                rect.right += i;
                rect.bottom += i2;
                view.setTouchDelegate(new TouchDelegate(rect, view3));
            }
        });
    }

    private static int f(Context context, int i) {
        return context.getResources().getDimensionPixelOffset(i);
    }
}
