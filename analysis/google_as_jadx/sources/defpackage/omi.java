package defpackage;

import java.util.concurrent.CancellationException;
/* compiled from: PG */
/* renamed from: omi  reason: default package */
/* loaded from: classes.dex */
public final class omi extends CancellationException implements ojy {
    public final transient olm a;

    public omi(String str, olm olmVar) {
        super(str);
        this.a = olmVar;
    }

    @Override // defpackage.ojy
    public final /* bridge */ /* synthetic */ Throwable a() {
        String message = getMessage();
        if (message == null) {
            message = "";
        }
        omi omiVar = new omi(message, this.a);
        omiVar.initCause(this);
        return omiVar;
    }
}
