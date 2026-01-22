package defpackage;

import android.content.Context;
import com.google.android.as.R;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: dbv  reason: default package */
/* loaded from: classes.dex */
public final class dbv extends ace {
    public static final lph a = flc.a;
    public final abl b = new abl();
    public final abl c = new abl();
    public final abl d = new abl();
    public final dgk e;
    public final dgn f;
    public final mar g;
    public final cha i;
    public final int j;
    final dbu k;
    public dbe l;
    public Locale m;
    public final nzn n;
    private final clx o;

    public dbv(Context context, mar marVar, clx clxVar, dgk dgkVar, dgn dgnVar, nzn nznVar) {
        this.o = clxVar;
        this.e = dgkVar;
        this.g = marVar;
        this.i = new cha(marVar);
        this.f = dgnVar;
        this.n = nznVar;
        this.j = context.getResources().getStringArray(R.array.captions_settings_typing_voice_names).length;
        dbu dbuVar = new dbu(this);
        this.k = dbuVar;
        ((lpe) ((lpe) a.e()).j("com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/typingimpl/TtsVoicesViewModel", "<init>", 77, "TtsVoicesViewModel.java")).s("TypingVoicesViewModel::TypingVoicesViewModel(): Initializing view model.");
        clxVar.t(dbuVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ace
    public final void c() {
        this.o.m(this.k);
        this.i.a(this.e.c(), "TypingVoicesViewModel::onCleared", null, new dbt(1));
    }
}
