package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.android.apps.miphone.aiai.translate.settings.settingsui.captions.LiveCaptionLanguagePortalActivity;
import com.google.android.as.R;
import j$.util.Optional;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: guo  reason: default package */
/* loaded from: classes.dex */
public final class guo extends lk {
    public static final /* synthetic */ int z = 0;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public final ImageView v;
    public final ProgressBar w;
    public gsf x;
    final /* synthetic */ gup y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public guo(gup gupVar, View view) {
        super(view);
        this.y = gupVar;
        this.s = (TextView) view.requireViewById(R.id.language_display_name);
        this.v = (ImageView) view.requireViewById(R.id.language_item_delete);
        this.t = (TextView) view.requireViewById(R.id.language_translation_preference);
        this.w = (ProgressBar) view.requireViewById(R.id.language_item_spinner);
        this.u = (TextView) view.requireViewById(R.id.beta_chip);
        view.setOnClickListener(new View.OnClickListener() { // from class: gun
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                boolean z2;
                guo guoVar = guo.this;
                gsf gsfVar = guoVar.x;
                if (gsfVar != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                hgz.T(z2);
                boolean d = gvo.d(gsfVar.b);
                gtt gttVar = guoVar.y.d;
                if (d) {
                    gsn aw = gsn.aw(gsfVar, ((LiveCaptionLanguagePortalActivity) gttVar).h());
                    aw.az(R.string.label_cancel, new gug(1));
                    aw.aA(R.string.label_cancel_download, new guh(gttVar, 2));
                    aw.aB((ah) gttVar);
                    return;
                }
                LiveCaptionLanguagePortalActivity liveCaptionLanguagePortalActivity = (LiveCaptionLanguagePortalActivity) gttVar;
                if (liveCaptionLanguagePortalActivity.h()) {
                    gsn aw2 = gsn.aw(gsfVar, liveCaptionLanguagePortalActivity.h());
                    aw2.aA(R.string.label_okay, new gug(3));
                    if (gvo.g(gsfVar)) {
                        aw2.az(R.string.label_remove_language, new guh(gttVar, 1));
                    }
                    aw2.aB((ah) gttVar);
                    return;
                }
                Optional ofNullable = Optional.ofNullable(liveCaptionLanguagePortalActivity.u);
                gsn gsnVar = new gsn();
                gsnVar.ae = ofNullable;
                gsnVar.aa(gsn.aD(R.layout.language_property_dialog, gsfVar, true, true, false));
                gsnVar.aA(R.string.label_okay, new gug(0));
                if (gvo.g(gsfVar)) {
                    gsnVar.az(R.string.label_remove_language, new guh(gttVar, 1));
                }
                gsnVar.aB((ah) gttVar);
            }
        });
    }
}
