package defpackage;

import android.service.attention.AttentionService;
import com.google.android.apps.miphone.aiai.attention.service.AiAiAttentionService;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: bts  reason: default package */
/* loaded from: classes.dex */
public abstract class bts extends AttentionService implements ndy {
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
            AiAiAttentionService aiAiAttentionService = (AiAiAttentionService) this;
            aiAiAttentionService.b = (Executor) ((bkb) bh()).e.cA.a();
            aiAiAttentionService.c = dxc.b();
            lph lphVar = dwy.a;
            mar marVar = dwp.a;
            ogl.V(marVar);
            aiAiAttentionService.e = marVar;
        }
        super.onCreate();
    }
}
