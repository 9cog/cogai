package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.c2;
import com.google.android.gms.internal.play_billing.g2;
/* loaded from: classes.dex */
public class c2<MessageType extends g2<MessageType, BuilderType>, BuilderType extends c2<MessageType, BuilderType>> extends n0<MessageType, BuilderType> {

    /* renamed from: e  reason: collision with root package name */
    private final g2 f6779e;

    /* renamed from: f  reason: collision with root package name */
    protected g2 f6780f;

    /* JADX INFO: Access modifiers changed from: protected */
    public c2(MessageType messagetype) {
        this.f6779e = messagetype;
        if (messagetype.y()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f6780f = messagetype.m();
    }

    /* renamed from: h */
    public final c2 clone() {
        c2 c2Var = (c2) this.f6779e.z(5, null, null);
        c2Var.f6780f = b();
        return c2Var;
    }

    public final MessageType i() {
        MessageType b10 = b();
        if (b10.x()) {
            return b10;
        }
        throw new n4(b10);
    }

    @Override // com.google.android.gms.internal.play_billing.l3
    /* renamed from: j */
    public MessageType b() {
        if (this.f6780f.y()) {
            this.f6780f.t();
            return (MessageType) this.f6780f;
        }
        return (MessageType) this.f6780f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void k() {
        if (this.f6780f.y()) {
            return;
        }
        l();
    }

    protected void l() {
        g2 m10 = this.f6779e.m();
        u3.a().b(m10.getClass()).f(m10, this.f6780f);
        this.f6780f = m10;
    }
}
