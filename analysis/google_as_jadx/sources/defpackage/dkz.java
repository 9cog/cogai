package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: dkz  reason: default package */
/* loaded from: classes.dex */
public final class dkz extends dmc implements DialogInterface.OnDismissListener {
    BroadcastReceiver a;
    public cu b;
    private final cji c;

    public dkz(Context context, cji cjiVar) {
        super(context);
        context.setTheme(2132018510);
        this.c = cjiVar;
    }

    private static CharSequence b(Context context, cji cjiVar) {
        CharSequence text;
        if (cjiVar.T()) {
            text = "";
        } else {
            text = context.getText(R.string.captions_onboarding_description_english_only);
        }
        return TextUtils.concat(context.getText(R.string.captions_onboarding_description), text);
    }

    @Override // defpackage.dmc
    public final void L() {
        a();
        dky dkyVar = new dky(this);
        this.a = dkyVar;
        tx.d(this.H, dkyVar, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"), 2);
    }

    @Override // defpackage.dmc
    public final void W(int i) {
        super.W(i);
        this.H.unregisterReceiver(this.a);
    }

    public final void a() {
        kjr kjrVar = new kjr(this.H);
        cp cpVar = kjrVar.a;
        cpVar.d = cpVar.a.getText(R.string.captions_live_caption_name);
        kjrVar.o(R.string.captions_onboarding_ok_btn, null);
        kjrVar.n(R.string.captions_learn_more_button, new DialogInterface.OnClickListener() { // from class: dkx
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                Intent intent = new Intent("com.android.settings.action.live_caption");
                intent.addFlags(805306368);
                dkz.this.H.startActivity(intent);
            }
        });
        if (am() && (this.H.getResources().getConfiguration().screenLayout & 15) < 3) {
            kjrVar.m(b(this.H, this.c));
        } else {
            View inflate = LayoutInflater.from(this.H).inflate(R.layout.captions_onboarding_content, (ViewGroup) null);
            ((TextView) inflate.findViewById(R.id.captions_onboarding_description_text)).setText(b(this.H, this.c));
            bix.a(this.H, (LottieAnimationView) inflate.findViewById(R.id.captions_onboarding_texture_view));
            kjrVar.l(inflate);
        }
        cu b = kjrVar.b();
        this.b = b;
        b.setOnDismissListener(this);
        Window window = this.b.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(attributes);
            layoutParams.width = -2;
            layoutParams.height = -2;
            window.setAttributes(layoutParams);
            window.setType(2038);
        }
        this.b.show();
    }

    @Override // defpackage.dmc
    public final void ai() {
        super.ai();
        if (this.b.isShowing()) {
            this.b.dismiss();
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        adg.a(this.H).d(new Intent("com.google.android.apps.miphone.aiai.captions.DISMISS_ONBOARDING"));
    }
}
