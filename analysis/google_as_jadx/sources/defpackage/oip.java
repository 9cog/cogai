package defpackage;

import java.util.Iterator;
/* compiled from: PG */
/* renamed from: oip  reason: default package */
/* loaded from: classes.dex */
public final class oip implements oib {
    public final CharSequence a;
    public final ofx b;

    public oip(CharSequence charSequence, ofx ofxVar) {
        ogo.e(charSequence, "input");
        this.a = charSequence;
        this.b = ofxVar;
    }

    @Override // defpackage.oib
    public final Iterator a() {
        return new oio(this);
    }
}
