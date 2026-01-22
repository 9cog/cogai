package defpackage;

import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: dif  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dif implements Runnable {
    public final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public /* synthetic */ dif(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    Object obj = this.a;
                    final dis disVar = (dis) obj;
                    ((lpe) ((lpe) dit.a.c()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner$TooltipControl", "showTooltip", 1349, "AbstractCaptionOverlayLifecycleOwner.java")).v("showTooltip(), %s", disVar.d);
                    ((lpe) ((lpe) dit.a.c()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner$TooltipControl", "initializeTooltip", 1359, "AbstractCaptionOverlayLifecycleOwner.java")).v("initializeTooltip(), %s", disVar.d);
                    View inflate = LayoutInflater.from(disVar.b).inflate(R.layout.tooltip_layout, (ViewGroup) null);
                    disVar.g = (TextView) inflate.findViewById(R.id.tooltip_message);
                    disVar.g.setText(disVar.e);
                    int color = disVar.b.getColor(R.color.tooltip_bg_color);
                    disVar.j = new ftc(inflate, disVar.f, (View) disVar.h.get(), color);
                    ftc ftcVar = disVar.j;
                    ((eqi) ftcVar.a).setOnClickListener(new dip(obj, 0));
                    ftc ftcVar2 = disVar.j;
                    PopupWindow.OnDismissListener onDismissListener = new PopupWindow.OnDismissListener() { // from class: diq
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            dis.this.d(true);
                        }
                    };
                    PopupWindow popupWindow = ((eqi) ftcVar2.a).d;
                    if (popupWindow != null) {
                        popupWindow.setOnDismissListener(onDismissListener);
                    }
                    ((eqi) disVar.j.a).e = true;
                    if (disVar.f() && !disVar.e()) {
                        ((lpe) ((lpe) dit.a.c()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/AbstractCaptionOverlayLifecycleOwner$TooltipControl", "showTooltipInternal", 1377, "AbstractCaptionOverlayLifecycleOwner.java")).v("showTooltipInternal(), %s", disVar.d);
                        ftc ftcVar3 = disVar.j;
                        if (ftcVar3 != null) {
                            try {
                                Object obj2 = ftcVar3.a;
                                ((eqi) obj2).d.setClippingEnabled(false);
                                ((eqi) obj2).d.setAnimationStyle(16973824);
                                ((eqi) obj2).d.setBackgroundDrawable(new BitmapDrawable(((eqi) obj2).h.getResources(), ""));
                                ((eqi) obj2).d.setOutsideTouchable(((eqi) obj2).e);
                                ((eqi) obj2).d.showAtLocation(((eqi) obj2).h, 0, ((eqi) obj2).i.left, ((eqi) obj2).i.top);
                            } catch (Throwable unused) {
                            }
                            ((eqi) disVar.j.a).h.postDelayed(new dif(obj, 2), dit.b.toMillis());
                        }
                        disVar.c.g(dit.b.toMillis());
                        return;
                    }
                    return;
                }
                ((dis) this.a).d(false);
                return;
            }
            dit ditVar = (dit) this.a;
            ditVar.n.setVisibility(4);
            ditVar.m.a(ditVar.n);
            ditVar.u = 0;
            return;
        }
        lph lphVar = dit.a;
        ((ImageButton) this.a).setVisibility(8);
    }
}
