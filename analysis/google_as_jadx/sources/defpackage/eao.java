package defpackage;

import j$.util.Optional;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: eao  reason: default package */
/* loaded from: classes.dex */
public final class eao {
    public final man a;
    public final man b;
    public final mar c;
    public final String d;
    public final Function e;
    public final Function f;
    public final Optional g;

    public eao() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof eao) {
            eao eaoVar = (eao) obj;
            if (this.a.equals(eaoVar.a) && this.b.equals(eaoVar.b) && this.c.equals(eaoVar.c) && this.d.equals(eaoVar.d) && this.e.equals(eaoVar.e) && this.f.equals(eaoVar.f) && this.g.equals(eaoVar.g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode();
        return this.g.hashCode() ^ (((hashCode * 1000003) ^ this.f.hashCode()) * 1000003);
    }

    public final String toString() {
        Optional optional = this.g;
        Function function = this.f;
        Function function2 = this.e;
        mar marVar = this.c;
        man manVar = this.b;
        String valueOf = String.valueOf(this.a);
        String valueOf2 = String.valueOf(manVar);
        String valueOf3 = String.valueOf(marVar);
        String valueOf4 = String.valueOf(function2);
        String valueOf5 = String.valueOf(function);
        String valueOf6 = String.valueOf(optional);
        return "SpeechProcessingParams{modelInfo=" + valueOf + ", isRunningBuildInPunctuations=" + valueOf2 + ", executorService=" + valueOf3 + ", sessionName=" + this.d + ", sodaCoreConfigFactory=" + valueOf4 + ", additionalConfigParamsSetter=" + valueOf5 + ", recognitionContext=" + valueOf6 + "}";
    }

    public eao(man manVar, man manVar2, mar marVar, Function function, Function function2, Optional optional) {
        this.a = manVar;
        this.b = manVar2;
        this.c = marVar;
        this.d = "ASR";
        this.e = function;
        this.f = function2;
        this.g = optional;
    }
}
