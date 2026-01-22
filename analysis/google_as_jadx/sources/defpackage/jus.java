package defpackage;

import j$.util.Optional;
/* compiled from: PG */
/* renamed from: jus  reason: default package */
/* loaded from: classes.dex */
public final class jus {
    private boolean A;
    private Optional B;
    private boolean C;
    private boolean D;
    private Optional E;
    private lgq F;
    private boolean G;
    private Optional H;
    private Optional I;
    private boolean J;
    private boolean K;
    private boolean L;
    public Optional a;
    public Optional b;
    public Optional c;
    public String d;
    public Optional e;
    public Optional f;
    public Optional g;
    public Optional h;
    public lgq i;
    public String j;
    public Optional k;
    public short l;
    public int m;
    public int n;
    private int o;
    private String p;
    private lgq q;
    private String r;
    private String s;
    private mxu t;
    private boolean u;
    private boolean v;
    private int w;
    private int x;
    private boolean y;
    private boolean z;

    public jus() {
        throw null;
    }

    public final jut a() {
        boolean z;
        String str;
        lgq lgqVar;
        String str2;
        String str3;
        int i;
        mxu mxuVar;
        int i2;
        String str4;
        lgq lgqVar2;
        lgq lgqVar3;
        String str5;
        if ((this.l & 1) != 0) {
            if (this.o > 0) {
                z = true;
            } else {
                z = false;
            }
            hgz.an(z, "Negative or zero maxResults");
            if (this.l == -1 && (str = this.p) != null && (lgqVar = this.q) != null && (str2 = this.r) != null && (str3 = this.s) != null && (i = this.m) != 0 && (mxuVar = this.t) != null && (i2 = this.n) != 0 && (str4 = this.d) != null && (lgqVar2 = this.F) != null && (lgqVar3 = this.i) != null && (str5 = this.j) != null) {
                return new jut(this.o, str, lgqVar, str2, str3, i, this.a, mxuVar, i2, this.u, this.v, this.w, this.x, this.b, this.y, this.z, this.A, this.B, this.C, this.D, this.c, this.E, str4, lgqVar2, this.G, this.H, this.I, this.e, this.J, this.K, this.f, this.g, this.h, lgqVar3, str5, this.k, this.L);
            }
            StringBuilder sb = new StringBuilder();
            if ((1 & this.l) == 0) {
                sb.append(" maxResults");
            }
            if (this.p == null) {
                sb.append(" language");
            }
            if (this.q == null) {
                sb.append(" additionalLanguages");
            }
            if (this.r == null) {
                sb.append(" triggerApplicationId");
            }
            if (this.s == null) {
                sb.append(" overrideTriggerApplicationId");
            }
            if (this.m == 0) {
                sb.append(" entrypoint");
            }
            if (this.t == null) {
                sb.append(" applicationDomain");
            }
            if (this.n == 0) {
                sb.append(" recognizerMode");
            }
            if ((this.l & 2) == 0) {
                sb.append(" preferOffline");
            }
            if ((this.l & 4) == 0) {
                sb.append(" enablePartialResults");
            }
            if ((this.l & 8) == 0) {
                sb.append(" minSpeechLengthMs");
            }
            if ((this.l & 16) == 0) {
                sb.append(" speechInputCompleteSilenceLengthMs");
            }
            if ((this.l & 32) == 0) {
                sb.append(" muteMicForTalkBack");
            }
            if ((this.l & 64) == 0) {
                sb.append(" multiSegment");
            }
            if ((this.l & 128) == 0) {
                sb.append(" requestSodaEvent");
            }
            if ((this.l & 256) == 0) {
                sb.append(" profanityFilter");
            }
            if ((this.l & 512) == 0) {
                sb.append(" hidePartialTrailingPunctuation");
            }
            if ((this.l & 1024) == 0) {
                sb.append(" muteAudioBeeps");
            }
            if (this.d == null) {
                sb.append(" languageModel");
            }
            if (this.F == null) {
                sb.append(" biasingStrings");
            }
            if ((this.l & 2048) == 0) {
                sb.append(" enableDeviceContextBiasing");
            }
            if ((this.l & 4096) == 0) {
                sb.append(" requestWordTiming");
            }
            if ((this.l & 8192) == 0) {
                sb.append(" requestWordConfidence");
            }
            if (this.i == null) {
                sb.append(" experimentIds");
            }
            if (this.j == null) {
                sb.append(" s3SecondaryRouting");
            }
            if ((this.l & 16384) == 0) {
                sb.append(" enableReuseSodaInstance");
            }
            if ((this.l & 32768) == 0) {
                sb.append(" enablePartialAlignments");
            }
            throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
        }
        throw new IllegalStateException("Property \"maxResults\" has not been set");
    }

    public final void b(lgq lgqVar) {
        if (lgqVar != null) {
            this.q = lgqVar;
            return;
        }
        throw new NullPointerException("Null additionalLanguages");
    }

    public final void c(mxu mxuVar) {
        if (mxuVar != null) {
            this.t = mxuVar;
            return;
        }
        throw new NullPointerException("Null applicationDomain");
    }

    public final void d(Optional optional) {
        if (optional != null) {
            this.b = optional;
            return;
        }
        throw new NullPointerException("Null audioSource");
    }

    public final void e(lgq lgqVar) {
        if (lgqVar != null) {
            this.F = lgqVar;
            return;
        }
        throw new NullPointerException("Null biasingStrings");
    }

    public final void f(Optional optional) {
        if (optional != null) {
            this.E = optional;
            return;
        }
        throw new NullPointerException("Null diarizationConfig");
    }

    public final void g(boolean z) {
        this.G = z;
        this.l = (short) (this.l | 2048);
    }

    public final void h(Optional optional) {
        if (optional != null) {
            this.B = optional;
            return;
        }
        throw new NullPointerException("Null enableFormatting");
    }

    public final void i(boolean z) {
        this.L = z;
        this.l = (short) (this.l | Short.MIN_VALUE);
    }

    public final void j(boolean z) {
        this.v = z;
        this.l = (short) (this.l | 4);
    }

    public final void k(boolean z) {
        this.C = z;
        this.l = (short) (this.l | 512);
    }

    public final void l(Optional optional) {
        if (optional != null) {
            this.H = optional;
            return;
        }
        throw new NullPointerException("Null langIdConfig");
    }

    public final void m(String str) {
        if (str != null) {
            this.p = str;
            return;
        }
        throw new NullPointerException("Null language");
    }

    public final void n(int i) {
        this.o = i;
        this.l = (short) (this.l | 1);
    }

    public final void o(int i) {
        this.w = i;
        this.l = (short) (this.l | 8);
    }

    public final void p(boolean z) {
        this.y = z;
        this.l = (short) (this.l | 64);
    }

    public final void q(Optional optional) {
        if (optional != null) {
            this.I = optional;
            return;
        }
        throw new NullPointerException("Null multilangConfig");
    }

    public final void r(boolean z) {
        this.D = z;
        this.l = (short) (this.l | 1024);
    }

    public final void s(String str) {
        if (str != null) {
            this.s = str;
            return;
        }
        throw new NullPointerException("Null overrideTriggerApplicationId");
    }

    public final void t(boolean z) {
        this.u = z;
        this.l = (short) (this.l | 2);
    }

    public final void u(boolean z) {
        this.A = z;
        this.l = (short) (this.l | 256);
    }

    public final void v(boolean z) {
        this.z = z;
        this.l = (short) (this.l | 128);
    }

    public final void w(boolean z) {
        this.K = z;
        this.l = (short) (this.l | 8192);
    }

    public final void x(boolean z) {
        this.J = z;
        this.l = (short) (this.l | 4096);
    }

    public final void y(int i) {
        this.x = i;
        this.l = (short) (this.l | 16);
    }

    public final void z(String str) {
        if (str != null) {
            this.r = str;
            return;
        }
        throw new NullPointerException("Null triggerApplicationId");
    }

    public jus(byte[] bArr) {
        this.a = Optional.empty();
        this.b = Optional.empty();
        this.B = Optional.empty();
        this.c = Optional.empty();
        this.E = Optional.empty();
        this.H = Optional.empty();
        this.I = Optional.empty();
        this.e = Optional.empty();
        this.f = Optional.empty();
        this.g = Optional.empty();
        this.h = Optional.empty();
        this.k = Optional.empty();
    }
}
