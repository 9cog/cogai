package defpackage;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: dju  reason: default package */
/* loaded from: classes.dex */
public final class dju extends dmc {
    private static final lph c = flc.a;
    public final CheckBox a;
    final FrameLayout b;
    private final WindowManager d;
    private final dlp e;
    private final jzm f;

    public dju(Context context, ftc ftcVar, nzn nznVar, dlp dlpVar, WindowManager windowManager, cji cjiVar) {
        super(context);
        this.d = windowManager;
        this.e = dlpVar;
        FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.confirmation_dialog, (ViewGroup) null);
        this.b = frameLayout;
        this.f = new jzm(windowManager, context.getResources().getDisplayMetrics(), ftcVar, nznVar, (TextView) frameLayout.findViewById(R.id.confirmation_text_view), cjiVar);
        c(R.id.text_view_caption_call, R.string.caption_calls, true);
        c(R.id.text_view_dont_caption_call, R.string.dont_caption_calls, false);
        CheckBox checkBox = (CheckBox) frameLayout.findViewById(R.id.dont_ask_again);
        this.a = checkBox;
        checkBox.setOnClickListener(new djs(this));
        wt.a(frameLayout, this.H.getString(R.string.captions_a11y_switch_access_enable), new yb(this) { // from class: djr
            public final /* synthetic */ dju a;

            {
                this.a = this;
            }

            @Override // defpackage.yb
            public final boolean a(View view) {
                int i = r2;
                if (i != 0) {
                    if (i != 1) {
                        dju djuVar = this.a;
                        CheckBox checkBox2 = djuVar.a;
                        checkBox2.setChecked(!checkBox2.isChecked());
                        djuVar.b();
                        return true;
                    }
                    this.a.a(true);
                    return true;
                }
                this.a.a(false);
                return true;
            }
        });
        wt.a(frameLayout, this.H.getString(R.string.captions_a11y_switch_access_cancel), new yb(this) { // from class: djr
            public final /* synthetic */ dju a;

            {
                this.a = this;
            }

            @Override // defpackage.yb
            public final boolean a(View view) {
                int i = r2;
                if (i != 0) {
                    if (i != 1) {
                        dju djuVar = this.a;
                        CheckBox checkBox2 = djuVar.a;
                        checkBox2.setChecked(!checkBox2.isChecked());
                        djuVar.b();
                        return true;
                    }
                    this.a.a(true);
                    return true;
                }
                this.a.a(false);
                return true;
            }
        });
        wt.a(frameLayout, this.H.getString(R.string.captions_a11y_switch_access_dont_ask_again), new yb(this) { // from class: djr
            public final /* synthetic */ dju a;

            {
                this.a = this;
            }

            @Override // defpackage.yb
            public final boolean a(View view) {
                int i = r2;
                if (i != 0) {
                    if (i != 1) {
                        dju djuVar = this.a;
                        CheckBox checkBox2 = djuVar.a;
                        checkBox2.setChecked(!checkBox2.isChecked());
                        djuVar.b();
                        return true;
                    }
                    this.a.a(true);
                    return true;
                }
                this.a.a(false);
                return true;
            }
        });
    }

    private final void c(int i, int i2, boolean z) {
        Button button = (Button) ((LinearLayout) this.b.findViewById(i)).getChildAt(0);
        button.setText(this.H.getString(i2));
        button.setOnClickListener(new djt(this, z));
    }

    @Override // defpackage.dmc
    public final void L() {
        Context context = this.H;
        jzm jzmVar = this.f;
        this.d.addView(this.b, dmg.b(context, jzmVar.f(), jzmVar.g(), jzmVar.h(), 524296));
        this.e.g();
    }

    @Override // defpackage.dmc
    public final void W(int i) {
        lph lphVar = c;
        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallConfirmationDialog", "onDestroy", 165, "CallConfirmationDialog.java")).s("CallConfirmationDialog::onDestroy(): Destroying...");
        FrameLayout frameLayout = this.b;
        if (frameLayout != null && frameLayout.getParent() != null) {
            this.d.removeView(this.b);
            this.e.b();
            return;
        }
        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/ui/impl/CallConfirmationDialog", "onDestroy", 167, "CallConfirmationDialog.java")).s("removeView(): View was not in WindowManager");
    }

    public final void a(boolean z) {
        CheckBox checkBox = this.a;
        adg a = adg.a(this.H);
        boolean isChecked = checkBox.isChecked();
        Intent intent = new Intent("com.google.android.apps.miphone.aiai.captions.DISMISS_CALL_CONFIRMATION");
        intent.putExtra("extra_call_confirmation_action_enable", z);
        intent.putExtra("extra_call_confirmation_action_dont_ask_again", isChecked);
        a.d(intent);
    }

    public final void b() {
        if (this.a.isChecked()) {
            this.a.setAlpha(ws.l(this.H, R.dimen.checkbox_dont_ask_again_checked_alpha));
        } else {
            this.a.setAlpha(ws.l(this.H, R.dimen.checkbox_dont_ask_again_unchecked_alpha));
        }
    }
}
