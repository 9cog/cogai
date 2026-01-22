package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
/* loaded from: classes.dex */
class v2 {

    /* renamed from: a  reason: collision with root package name */
    private final Context f1396a;

    /* renamed from: b  reason: collision with root package name */
    private final View f1397b;

    /* renamed from: c  reason: collision with root package name */
    private final TextView f1398c;

    /* renamed from: d  reason: collision with root package name */
    private final WindowManager.LayoutParams f1399d;

    /* renamed from: e  reason: collision with root package name */
    private final Rect f1400e;

    /* renamed from: f  reason: collision with root package name */
    private final int[] f1401f;

    /* renamed from: g  reason: collision with root package name */
    private final int[] f1402g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v2(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f1399d = layoutParams;
        this.f1400e = new Rect();
        this.f1401f = new int[2];
        this.f1402g = new int[2];
        this.f1396a = context;
        View inflate = LayoutInflater.from(context).inflate(h.g.f9235s, (ViewGroup) null);
        this.f1397b = inflate;
        this.f1398c = (TextView) inflate.findViewById(h.f.f9209s);
        layoutParams.setTitle(getClass().getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = h.i.f9249a;
        layoutParams.flags = 24;
    }

    private void a(View view, int i10, int i11, boolean z9, WindowManager.LayoutParams layoutParams) {
        int height;
        int i12;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.f1396a.getResources().getDimensionPixelOffset(h.d.f9162m);
        if (view.getWidth() < dimensionPixelOffset) {
            i10 = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.f1396a.getResources().getDimensionPixelOffset(h.d.f9161l);
            height = i11 + dimensionPixelOffset2;
            i12 = i11 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i12 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.f1396a.getResources().getDimensionPixelOffset(z9 ? h.d.f9164o : h.d.f9163n);
        View b10 = b(view);
        if (b10 == null) {
            Log.e("TooltipPopup", "Cannot find app view");
            return;
        }
        b10.getWindowVisibleDisplayFrame(this.f1400e);
        Rect rect = this.f1400e;
        if (rect.left < 0 && rect.top < 0) {
            Resources resources = this.f1396a.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.f1400e.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        b10.getLocationOnScreen(this.f1402g);
        view.getLocationOnScreen(this.f1401f);
        int[] iArr = this.f1401f;
        int i13 = iArr[0];
        int[] iArr2 = this.f1402g;
        int i14 = i13 - iArr2[0];
        iArr[0] = i14;
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (i14 + i10) - (b10.getWidth() / 2);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f1397b.measure(makeMeasureSpec, makeMeasureSpec);
        int measuredHeight = this.f1397b.getMeasuredHeight();
        int i15 = this.f1401f[1];
        int i16 = ((i12 + i15) - dimensionPixelOffset3) - measuredHeight;
        int i17 = i15 + height + dimensionPixelOffset3;
        if (!z9 ? measuredHeight + i17 <= this.f1400e.height() : i16 < 0) {
            layoutParams.y = i16;
        } else {
            layoutParams.y = i17;
        }
    }

    private static View b(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if ((layoutParams instanceof WindowManager.LayoutParams) && ((WindowManager.LayoutParams) layoutParams).type == 2) {
            return rootView;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return ((Activity) context).getWindow().getDecorView();
            }
        }
        return rootView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        if (d()) {
            ((WindowManager) this.f1396a.getSystemService("window")).removeView(this.f1397b);
        }
    }

    boolean d() {
        return this.f1397b.getParent() != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(View view, int i10, int i11, boolean z9, CharSequence charSequence) {
        if (d()) {
            c();
        }
        this.f1398c.setText(charSequence);
        a(view, i10, i11, z9, this.f1399d);
        ((WindowManager) this.f1396a.getSystemService("window")).addView(this.f1397b, this.f1399d);
    }
}
