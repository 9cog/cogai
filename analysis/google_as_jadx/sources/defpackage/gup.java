package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.apps.miphone.aiai.translate.settings.settingsui.captions.LiveCaptionLanguagePortalActivity;
import com.google.android.as.R;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: gup  reason: default package */
/* loaded from: classes.dex */
public final class gup extends kp {
    public final gtt d;
    public final boolean e;
    public final List f = new ArrayList();

    public gup(gtt gttVar, boolean z) {
        this.d = gttVar;
        this.e = z;
    }

    private final gsf f(int i) {
        boolean z = false;
        if (i >= 0 && i < this.f.size()) {
            z = true;
        }
        hgz.T(z);
        return (gsf) this.f.get(i);
    }

    @Override // defpackage.kp
    public final int b() {
        return this.f.size();
    }

    @Override // defpackage.kp
    public final int ba(int i) {
        return 0;
    }

    @Override // defpackage.kp
    public final lk e(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new guo(this, LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.live_caption_setting_adapter_item, viewGroup, false));
        }
        throw new IllegalArgumentException(a.ar(i, "there is no type that matches the type ", " + make sure your using types correctly"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004a, code lost:
        if (r5 != 2) goto L30;
     */
    @Override // defpackage.kp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(lk lkVar, int i) {
        boolean z;
        if (f(i) != null) {
            z = true;
        } else {
            z = false;
        }
        hgz.T(z);
        final guo guoVar = (guo) lkVar;
        final gsf f = f(i);
        int i2 = guo.z;
        guoVar.x = f;
        String c = gvo.c(f.a);
        guoVar.s.setText(c);
        if (guoVar.y.e) {
            guoVar.t.setVisibility(8);
        } else {
            guoVar.t.setVisibility(0);
            TextView textView = guoVar.t;
            boolean z2 = f.e;
            int i3 = R.string.never_translate;
            if (!z2) {
                int i4 = f.d;
                if (i4 != 0) {
                    if (i4 == 1) {
                        i3 = R.string.auto_translate;
                    }
                }
                i3 = R.string.ask_to_translate;
            }
            textView.setText(i3);
        }
        if (gvo.d(f.b)) {
            guoVar.w.setVisibility(0);
            guoVar.v.setVisibility(8);
        } else if (gvo.g(guoVar.x)) {
            guoVar.w.setVisibility(8);
            guoVar.v.setVisibility(0);
        } else {
            guoVar.w.setVisibility(8);
            guoVar.v.setVisibility(8);
        }
        guoVar.v.setContentDescription(guoVar.v.getContext().getString(R.string.label_remove_selected_language, c));
        guoVar.v.setOnClickListener(new View.OnClickListener() { // from class: gum
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                gsf gsfVar = f;
                ((lpe) LiveCaptionLanguagePortalActivity.q.l().j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "onItemTrashCanClick", 359, "LiveCaptionLanguagePortalActivity.java")).v("onItemTrashCanClick %s", gsfVar.a);
                if (!gvo.g(gsfVar)) {
                    ((lpe) ((lpe) LiveCaptionLanguagePortalActivity.q.h()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity", "showRemoveLanguagePropertyDialog", 441, "LiveCaptionLanguagePortalActivity.java")).v("showRemoveLanguagePropertyDialog: %s shouldn't be removed", gsfVar.a);
                    return;
                }
                gtt gttVar = guo.this.y.d;
                gsn aw = gsn.aw(gsfVar, ((LiveCaptionLanguagePortalActivity) gttVar).h());
                aw.aA(R.string.label_remove_language, new guh(gttVar, 1));
                aw.az(R.string.label_cancel, new gug(2));
                aw.aB((ah) gttVar);
            }
        });
        int i5 = f.g;
        if ((i5 & 2) == 2 && (i5 & 16) == 16) {
            guoVar.u.setVisibility(0);
        } else {
            guoVar.u.setVisibility(8);
        }
    }
}
