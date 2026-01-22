package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.google.android.as.R;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: dax  reason: default package */
/* loaded from: classes.dex */
public final class dax extends kp implements dbn, dbo {
    public static final lph d = flc.a;
    public final Context e;
    public final cnt f;
    public final dbv g;
    public Locale h;
    public lgq i;
    public dbp j;
    private lgq k;

    public dax(Context context, dbv dbvVar, cnt cntVar) {
        this.e = context;
        this.f = cntVar;
        this.g = dbvVar;
        int i = lgq.d;
        this.k = lmc.a;
    }

    @Override // defpackage.kp
    public final int b() {
        return this.k.size();
    }

    @Override // defpackage.kp
    public final /* bridge */ /* synthetic */ lk e(ViewGroup viewGroup, int i) {
        return new dbp(LayoutInflater.from(this.e).inflate(R.layout.voices_list_item, viewGroup, false), this, this);
    }

    public final String f(dbp dbpVar) {
        int b = dbpVar.b();
        if (b == -1) {
            ((lpe) ((lpe) d.h()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesListAdapter", "holderVoice", 155, "TtsVoicesListAdapter.java")).s("TypingVoicesListAdapter::holderVoice(). Position is undefined - the adapter layout was not calculated yet");
            return null;
        }
        return (String) this.k.get(b);
    }

    @Override // defpackage.kp
    public final /* bridge */ /* synthetic */ void h(lk lkVar, int i) {
        dbp dbpVar = (dbp) lkVar;
        dbpVar.s.setText((String) this.i.get(i));
        dbpVar.u.setVisibility(4);
        dbpVar.v.setVisibility(8);
        dbpVar.C();
        if (((String) this.k.get(i)).equals(this.g.f.a(this.h))) {
            this.j = dbpVar;
            dbpVar.D(true);
        }
    }

    public final void v() {
        Locale locale = this.g.m;
        lph lphVar = d;
        ((lpe) ((lpe) lphVar.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesListAdapter", "update", 123, "TtsVoicesListAdapter.java")).v("TypingVoicesListAdapter::update(). Locale: %s", locale);
        if (locale == null) {
            ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesListAdapter", "update", 126, "TtsVoicesListAdapter.java")).s("TypingVoicesListAdapter::update(). User selected language is not available!");
            return;
        }
        lgy lgyVar = (lgy) this.g.d.a();
        if (lgyVar != null && lgyVar.containsKey(locale)) {
            this.k = (lgq) lgyVar.get(locale);
            this.h = locale;
            this.i = lgq.l(this.e.getResources().getStringArray(R.array.captions_settings_typing_voice_names));
            o();
            return;
        }
        ((lpe) ((lpe) lphVar.h()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesListAdapter", "update", 134, "TtsVoicesListAdapter.java")).s("TypingVoicesListAdapter::update(). Language voices map is not available!");
    }
}
