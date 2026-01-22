package defpackage;

import android.os.Bundle;
/* compiled from: PG */
/* renamed from: mik  reason: default package */
/* loaded from: classes.dex */
public final class mik {
    public static final tv a;
    public static final tv b;
    public final tv c;
    public final Long d;
    public final CharSequence e;
    public final Bundle f;

    static {
        tu tuVar = new tu();
        tuVar.d = "text-classifier-conversation-actions-user-self";
        a = new tv(tuVar);
        tu tuVar2 = new tu();
        tuVar2.d = "text-classifier-conversation-actions-user-others";
        b = new tv(tuVar2);
    }

    public mik(tv tvVar, Long l, CharSequence charSequence, Bundle bundle) {
        this.c = tvVar;
        this.d = l;
        this.e = charSequence;
        hgz.at(bundle);
        this.f = bundle;
    }
}
