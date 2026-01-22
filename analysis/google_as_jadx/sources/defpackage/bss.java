package defpackage;

import android.service.contentsuggestions.ContentSuggestionsService;
import com.google.android.apps.miphone.aiai.app.AiAiContentSuggestionsService;
/* compiled from: PG */
/* renamed from: bss  reason: default package */
/* loaded from: classes.dex */
public abstract class bss extends ContentSuggestionsService implements ndy {
    private volatile ndr a;
    private final Object b = new Object();
    private boolean c = false;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ndy
    /* renamed from: a */
    public final ndr aV() {
        if (this.a == null) {
            synchronized (this.b) {
                if (this.a == null) {
                    this.a = new ndr(this);
                }
            }
        }
        return this.a;
    }

    @Override // defpackage.ndx
    public final Object bh() {
        return aV().bh();
    }

    public void onCreate() {
        if (!this.c) {
            this.c = true;
            AiAiContentSuggestionsService aiAiContentSuggestionsService = (AiAiContentSuggestionsService) this;
            bkb bkbVar = (bkb) bh();
            aiAiContentSuggestionsService.b = nec.b(bkbVar.e.fy);
            aiAiContentSuggestionsService.c = nec.b(bkbVar.b);
            aiAiContentSuggestionsService.d = nec.b(bkbVar.e.cc);
            aiAiContentSuggestionsService.e = (eqg) bkbVar.e.cb.a();
        }
        super.onCreate();
    }
}
