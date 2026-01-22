package defpackage;

import java.io.IOException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: oyb  reason: default package */
/* loaded from: classes.dex */
public final class oyb extends IOException {
    static final otk a = new otk() { // from class: oya
        @Override // defpackage.otk
        public final ots a(ovb ovbVar) {
            return oyb.a(ovbVar);
        }
    };

    public oyb(Throwable th) {
        super(th);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ ots a(ovb ovbVar) {
        try {
            return ovbVar.a(ovbVar.b);
        } catch (Error | RuntimeException e) {
            throw new oyb(e);
        }
    }
}
