package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.b3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.h3;
/* loaded from: classes.dex */
public class b3<MessageType extends h3<MessageType, BuilderType>, BuilderType extends b3<MessageType, BuilderType>> extends m1<MessageType, BuilderType> {

    /* renamed from: e  reason: collision with root package name */
    private final h3 f6500e;

    /* renamed from: f  reason: collision with root package name */
    protected h3 f6501f;

    /* JADX INFO: Access modifiers changed from: protected */
    public b3(MessageType messagetype) {
        this.f6500e = messagetype;
        if (messagetype.E()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f6501f = messagetype.p();
    }

    private static void k(Object obj, Object obj2) {
        c5.a().b(obj.getClass()).f(obj, obj2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.u4
    public final boolean d() {
        return h3.D(this.f6501f, false);
    }

    /* renamed from: l */
    public final b3 clone() {
        b3 b3Var = (b3) this.f6500e.H(5, null, null);
        b3Var.f6501f = s();
        return b3Var;
    }

    public final b3 n(h3 h3Var) {
        if (!this.f6500e.equals(h3Var)) {
            if (!this.f6501f.E()) {
                t();
            }
            k(this.f6501f, h3Var);
        }
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.s4
    /* renamed from: p */
    public final MessageType o() {
        MessageType s9 = s();
        if (s9.d()) {
            return s9;
        }
        throw new d6(s9);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.s4
    /* renamed from: q */
    public MessageType s() {
        if (this.f6501f.E()) {
            this.f6501f.z();
            return (MessageType) this.f6501f;
        }
        return (MessageType) this.f6501f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void r() {
        if (this.f6501f.E()) {
            return;
        }
        t();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void t() {
        h3 p10 = this.f6500e.p();
        k(p10, this.f6501f);
        this.f6501f = p10;
    }
}
