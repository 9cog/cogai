package defpackage;

import android.content.ComponentName;
import j$.time.Instant;
import j$.util.Optional;
import java.util.Locale;
/* compiled from: PG */
/* renamed from: dgg  reason: default package */
/* loaded from: classes.dex */
public final class dgg {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    private Object f;

    public dgg() {
        throw null;
    }

    public final dgh a() {
        if (this.a != null && this.b != null && this.c != null && this.f != null) {
            Object obj = this.a;
            Object obj2 = this.b;
            Object obj3 = this.c;
            Object obj4 = this.d;
            Optional optional = (Optional) obj4;
            dgm dgmVar = (dgm) obj3;
            Locale locale = (Locale) obj2;
            return new dgh((String) obj, locale, dgmVar, optional, (Optional) this.e, (String) this.f);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" text");
        }
        if (this.b == null) {
            sb.append(" locale");
        }
        if (this.c == null) {
            sb.append(" ttsVoice");
        }
        if (this.f == null) {
            sb.append(" synthesizedAudioPath");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void b(String str) {
        this.d = Optional.ofNullable(str);
    }

    public final void c(Locale locale) {
        if (locale != null) {
            this.b = locale;
            return;
        }
        throw new NullPointerException("Null locale");
    }

    public final void d(String str) {
        if (str != null) {
            this.f = str;
            return;
        }
        throw new NullPointerException("Null synthesizedAudioPath");
    }

    public final void e(String str) {
        if (str != null) {
            this.a = str;
            return;
        }
        throw new NullPointerException("Null text");
    }

    public final void f(dgm dgmVar) {
        if (dgmVar != null) {
            this.c = dgmVar;
            return;
        }
        throw new NullPointerException("Null ttsVoice");
    }

    public final cax g() {
        Object obj;
        Object obj2 = this.a;
        if (obj2 != null) {
            this.f = ((lhx) obj2).f();
        } else if (this.f == null) {
            this.f = lmi.a;
        }
        Object obj3 = this.d;
        if (obj3 != null) {
            this.c = ((lgu) obj3).b();
        } else if (this.c == null) {
            this.c = lmh.a;
        }
        Object obj4 = this.e;
        if (obj4 != null && (obj = this.b) != null) {
            return new cax((cav) obj4, (lhz) this.f, (String) obj, (lgy) this.c);
        }
        StringBuilder sb = new StringBuilder();
        if (this.e == null) {
            sb.append(" request");
        }
        if (this.b == null) {
            sb.append(" label");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.lang.Iterable] */
    public final lhx h() {
        if (this.a == null) {
            if (this.f == null) {
                this.a = new lhx();
            } else {
                lhx lhxVar = new lhx();
                this.a = lhxVar;
                lhxVar.i(this.f);
                this.f = null;
            }
        }
        return (lhx) this.a;
    }

    public final bxu i() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5 = this.c;
        if (obj5 != null && (obj = this.e) != null && (obj2 = this.d) != null && (obj3 = this.f) != null && (obj4 = this.b) != null) {
            return new bxu((Instant) obj5, (ComponentName) obj, (Optional) this.a, (lgq) obj2, (String) obj3, (String) obj4);
        }
        StringBuilder sb = new StringBuilder();
        if (this.c == null) {
            sb.append(" captureTime");
        }
        if (this.e == null) {
            sb.append(" componentName");
        }
        if (this.d == null) {
            sb.append(" messages");
        }
        if (this.f == null) {
            sb.append(" conversationTitle");
        }
        if (this.b == null) {
            sb.append(" messagesString");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void j(Instant instant) {
        if (instant != null) {
            this.c = instant;
            return;
        }
        throw new NullPointerException("Null captureTime");
    }

    public final void k(ComponentName componentName) {
        if (componentName != null) {
            this.e = componentName;
            return;
        }
        throw new NullPointerException("Null componentName");
    }

    public final void l(String str) {
        if (str != null) {
            this.f = str;
            return;
        }
        throw new NullPointerException("Null conversationTitle");
    }

    public final void m(lgq lgqVar) {
        if (lgqVar != null) {
            this.d = lgqVar;
            return;
        }
        throw new NullPointerException("Null messages");
    }

    public final void n(String str) {
        if (str != null) {
            this.b = str;
            return;
        }
        throw new NullPointerException("Null messagesString");
    }

    public dgg(char[] cArr) {
    }

    public dgg(byte[] bArr) {
        this.d = Optional.empty();
        this.e = Optional.empty();
    }

    public dgg(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        this.a = Optional.empty();
    }
}
