package defpackage;

import j$.time.Duration;
import j$.time.Instant;
/* compiled from: PG */
/* renamed from: fer  reason: default package */
/* loaded from: classes.dex */
final class fer extends ogp implements oft {
    public fer() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* synthetic */ Object a(Object obj) {
        boolean z;
        feo feoVar = (feo) obj;
        ogo.e(feoVar, "it");
        if (Duration.between(feoVar.b, Instant.now()).compareTo(fen.d.a()) > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
