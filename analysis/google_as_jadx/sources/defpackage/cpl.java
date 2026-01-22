package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: cpl  reason: default package */
/* loaded from: classes.dex */
public final class cpl {
    public cpo a;
    private boolean b;
    private boolean c;
    private boolean d;
    private boolean e;
    private boolean f;
    private cps g;
    private boolean h;
    private Optional i;
    private boolean j;
    private byte k;

    public cpl() {
        throw null;
    }

    public final cpp a() {
        cps cpsVar;
        cpo cpoVar;
        if (this.k == Byte.MAX_VALUE && (cpsVar = this.g) != null && (cpoVar = this.a) != null) {
            return new cpp(this.b, this.c, this.d, this.e, this.f, cpsVar, this.h, this.i, this.j, cpoVar);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.k & 1) == 0) {
            sb.append(" hideProfanity");
        }
        if ((this.k & 2) == 0) {
            sb.append(" showSoundLabels");
        }
        if ((this.k & 4) == 0) {
            sb.append(" isLangIdEnabled");
        }
        if ((this.k & 8) == 0) {
            sb.append(" showEcEffects");
        }
        if ((this.k & 16) == 0) {
            sb.append(" showEmotionalIntensity");
        }
        if (this.g == null) {
            sb.append(" enableCallCaptionsState");
        }
        if ((this.k & 32) == 0) {
            sb.append(" enableTypedInputForCalls");
        }
        if ((this.k & 64) == 0) {
            sb.append(" didUseCallCaptionsBefore");
        }
        if (this.a == null) {
            sb.append(" lastConfirmationDialogChoice");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(boolean z) {
        this.j = z;
        this.k = (byte) (this.k | 64);
    }

    public final void c(cps cpsVar) {
        if (cpsVar != null) {
            this.g = cpsVar;
            return;
        }
        throw new NullPointerException("Null enableCallCaptionsState");
    }

    public final void d(boolean z) {
        this.h = z;
        this.k = (byte) (this.k | 32);
    }

    public final void e(boolean z) {
        this.b = z;
        this.k = (byte) (this.k | 1);
    }

    public final void f(boolean z) {
        this.d = z;
        this.k = (byte) (this.k | 4);
    }

    public final void g(Optional optional) {
        if (optional != null) {
            this.i = optional;
            return;
        }
        throw new NullPointerException("Null preferredTtsVoice");
    }

    public final void h(boolean z) {
        this.e = z;
        this.k = (byte) (this.k | 8);
    }

    public final void i(boolean z) {
        this.f = z;
        this.k = (byte) (this.k | 16);
    }

    public final void j(boolean z) {
        this.c = z;
        this.k = (byte) (this.k | 2);
    }

    public cpl(byte[] bArr) {
        this.i = Optional.empty();
    }
}
