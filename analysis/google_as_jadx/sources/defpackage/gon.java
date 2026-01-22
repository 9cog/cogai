package defpackage;

import android.app.RemoteAction;
import android.icu.util.ULocale;
import android.os.Bundle;
import android.os.Process;
import android.view.textclassifier.ConversationAction;
import android.view.textclassifier.ConversationActions;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextLanguage;
import android.view.textclassifier.TextLinks;
import android.view.textclassifier.TextSelection;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Comparator;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
/* compiled from: PG */
/* renamed from: gon  reason: default package */
/* loaded from: classes.dex */
public final class gon implements bpq {
    private static final lph d = fmf.a;
    public final gnk a;
    public final gps b;
    public boolean c;
    private final gor e;
    private final egr f;
    private final egq g;
    private final hdy h;
    private final ggp i;

    public gon(gor gorVar, ggp ggpVar, gnk gnkVar, gps gpsVar, egr egrVar, egq egqVar, hdy hdyVar) {
        this.c = false;
        this.e = gorVar;
        this.i = ggpVar;
        this.a = gnkVar;
        this.b = gpsVar;
        this.f = egrVar;
        this.g = egqVar;
        this.h = hdyVar;
        this.c = ((gnm) hdyVar.f()).F;
    }

    private final void g(msg msgVar, int i, long j) {
        h(msgVar, i, j, "");
    }

    private final void h(msg msgVar, int i, long j, String str) {
        mns createBuilder = bgv.a.createBuilder();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar = createBuilder.b;
        bgv bgvVar = (bgv) mnzVar;
        bgvVar.c = msgVar.X;
        bgvVar.b |= 1;
        if (!mnzVar.isMutable()) {
            createBuilder.o();
        }
        mnz mnzVar2 = createBuilder.b;
        bgv bgvVar2 = (bgv) mnzVar2;
        bgvVar2.d = i - 1;
        bgvVar2.b |= 2;
        if (!mnzVar2.isMutable()) {
            createBuilder.o();
        }
        bgv bgvVar3 = (bgv) createBuilder.b;
        str.getClass();
        bgvVar3.b |= 4;
        bgvVar3.e = str;
        int b = this.g.b(Instant.now().minusMillis(j).toEpochMilli());
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bgv bgvVar4 = (bgv) createBuilder.b;
        int i2 = b - 1;
        if (b != 0) {
            bgvVar4.f = i2;
            bgvVar4.b |= 8;
            this.f.y((bgv) createBuilder.m());
            return;
        }
        throw null;
    }

    @Override // defpackage.bpq
    public final bpe a(bpc bpcVar, boolean z) {
        String str;
        Bundle bundle;
        long epochMilli = Instant.now().toEpochMilli();
        lph lphVar = d;
        ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/textclassifier/impl/AiaiTextClassifierLibWrapper", "suggestConversationActionsInternal", 171, "AiaiTextClassifierLibWrapper.java")).G("AiaiTextClassifierLibWrapper.suggestConversationActions for request [%s] on thread %s", bpcVar, Thread.currentThread());
        if (this.c && !Process.is64Bit()) {
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/textclassifier/impl/AiaiTextClassifierLibWrapper", "suggestConversationActionsInternal", 176, "AiaiTextClassifierLibWrapper.java")).s("Only supports 64bit devices, returning empty.");
            return bpe.a();
        }
        ConversationActions a = this.e.a(bpcVar, z);
        if (a == null) {
            g(msg.TEXT_CLASSIFIER_SUGGEST_CONVERSATION_ACTIONS, 5, epochMilli);
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/textclassifier/impl/AiaiTextClassifierLibWrapper", "suggestConversationActionsInternal", 187, "AiaiTextClassifierLibWrapper.java")).s("ConversationActions is null, returning other");
            return bpe.a();
        }
        bpd bpdVar = new bpd();
        lgl lglVar = new lgl();
        for (ConversationAction conversationAction : a.getConversationActions()) {
            String type = conversationAction.getType();
            CharSequence textReply = conversationAction.getTextReply();
            RemoteAction action = conversationAction.getAction();
            float confidenceScore = conversationAction.getConfidenceScore();
            Bundle extras = conversationAction.getExtras();
            bpa bpaVar = new bpa();
            bpaVar.a(Bundle.EMPTY);
            bpaVar.f = conversationAction;
            if (type != null) {
                bpaVar.a = type;
                bpaVar.b = textReply;
                bpaVar.c = action;
                bpaVar.d = confidenceScore;
                bpaVar.g = (byte) 1;
                bpaVar.a(extras);
                if (bpaVar.g == 1 && (str = bpaVar.a) != null && (bundle = bpaVar.e) != null) {
                    lglVar.h(new bpb(str, bpaVar.b, bpaVar.c, bpaVar.d, bundle, bpaVar.f));
                } else {
                    StringBuilder sb = new StringBuilder();
                    if (bpaVar.a == null) {
                        sb.append(" type");
                    }
                    if (bpaVar.g == 0) {
                        sb.append(" score");
                    }
                    if (bpaVar.e == null) {
                        sb.append(" extras");
                    }
                    throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
                }
            } else {
                throw new NullPointerException("Null type");
            }
        }
        bpdVar.b(lglVar.f());
        bpdVar.c((String) Optional.ofNullable(a.getId()).orElse(""));
        bpe a2 = bpdVar.a();
        g(msg.TEXT_CLASSIFIER_SUGGEST_CONVERSATION_ACTIONS, 2, epochMilli);
        return a2;
    }

    @Override // defpackage.bpq
    public final bpp b(bpn bpnVar, boolean z) {
        bpg b;
        long epochMilli = Instant.now().toEpochMilli();
        lph lphVar = d;
        ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/textclassifier/impl/AiaiTextClassifierLibWrapper", "classifyTextInternal", 109, "AiaiTextClassifierLibWrapper.java")).G("[AiaiTextClassifierLibWrapper]: classifyTextInternal: for request [%s] on thread %s", bpnVar, Thread.currentThread());
        TextClassification b2 = this.e.b(bpnVar, z);
        if (b2 == null) {
            g(msg.TEXT_CLASSIFIER_CLASSIFY_TEXT, 5, epochMilli);
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/textclassifier/impl/AiaiTextClassifierLibWrapper", "classifyTextInternal", 118, "AiaiTextClassifierLibWrapper.java")).s("[AiaiTextClassifierLibWrapper]: classifyTextInternal: TextClassification is null, returning other");
            CharSequence charSequence = bpnVar.a;
            String b3 = gng.b();
            String charSequence2 = charSequence.toString();
            bpo a = bpp.a();
            a.e(b3);
            a.b = charSequence2;
            int i = lgq.d;
            a.b(lmc.a);
            a.c(lgq.m(bpg.b("other", 1.0f)));
            return a.a();
        }
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/textclassifier/impl/AiaiTextClassifierLibWrapper", "classifyTextInternal", 124, "AiaiTextClassifierLibWrapper.java")).s("[AiaiTextClassifierLibWrapper]: classifyTextInternal: return system response");
        ggp ggpVar = this.i;
        TextClassification textClassification = (TextClassification) Objects.requireNonNull(b2);
        bpo a2 = bpp.a();
        Optional empty = Optional.empty();
        Optional empty2 = Optional.empty();
        lgl lglVar = new lgl();
        lgq d2 = ggp.d(textClassification.getExtras());
        int size = d2.size();
        int entityCount = textClassification.getEntityCount();
        for (int i2 = 0; i2 < textClassification.getEntityCount(); i2++) {
            String entity = textClassification.getEntity(i2);
            float confidenceScore = textClassification.getConfidenceScore(entity);
            if (size == entityCount) {
                b = ggpVar.c(entity, confidenceScore, (mix) d2.get(i2));
            } else {
                b = bpg.b(entity, confidenceScore);
            }
            lglVar.h(b);
        }
        a2.b = textClassification.getText();
        a2.c(lglVar.f());
        a2.b((lgq) empty.orElse(lgq.j(textClassification.getActions())));
        a2.e((String) empty2.orElse((String) Optional.ofNullable(textClassification.getId()).orElse("")));
        a2.a = textClassification;
        a2.d(textClassification.getExtras());
        return a2.a();
    }

    @Override // defpackage.bpq
    public final bpt c(bpr bprVar, boolean z) {
        long epochMilli = Instant.now().toEpochMilli();
        lph lphVar = d;
        ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/textclassifier/impl/AiaiTextClassifierLibWrapper", "detectLanguageInternal", 227, "AiaiTextClassifierLibWrapper.java")).G("AiaiTextClassifierLibWrapper.detectLanguageInternal for request [%s] on thread %s", bprVar, Thread.currentThread());
        TextLanguage c = this.e.c(bprVar, z);
        if (c == null) {
            g(msg.TEXT_CLASSIFIER_DETECT_LANGUAGE, 5, epochMilli);
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/textclassifier/impl/AiaiTextClassifierLibWrapper", "detectLanguageInternal", 233, "AiaiTextClassifierLibWrapper.java")).s("TextLanguage is null, returning an empty result");
            lgq m = lgq.m(bpg.b("", 1.0f));
            bps a = bpt.a();
            a.d("");
            a.b(m);
            return a.a();
        }
        bps a2 = bpt.a();
        Optional empty = Optional.empty();
        lgl lglVar = new lgl();
        for (int i = 0; i < c.getLocaleHypothesisCount(); i++) {
            ULocale locale = c.getLocale(i);
            lglVar.h(bpg.b(locale.toLanguageTag(), c.getConfidenceScore(locale)));
        }
        a2.a = c;
        a2.c(c.getExtras());
        a2.b(lglVar.f());
        a2.d((String) empty.orElse((String) Optional.ofNullable(c.getId()).orElse("")));
        bpt a3 = a2.a();
        g(msg.TEXT_CLASSIFIER_DETECT_LANGUAGE, 2, epochMilli);
        return a3;
    }

    @Override // defpackage.bpq
    public final bpy d(final bpx bpxVar, boolean z) {
        boolean z2;
        Bundle bundle;
        bpg b;
        long epochMilli = Instant.now().toEpochMilli();
        lph lphVar = d;
        String str = "com/google/android/apps/miphone/aiai/textclassifier/impl/AiaiTextClassifierLibWrapper";
        String str2 = "generateLinksInternal";
        String str3 = "AiaiTextClassifierLibWrapper.java";
        ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/textclassifier/impl/AiaiTextClassifierLibWrapper", "generateLinksInternal", 134, "AiaiTextClassifierLibWrapper.java")).G("AiaiTextClassifierLibWrapper.generateLinks for request [%s] on thread %s", bpxVar, Thread.currentThread());
        TextLinks d2 = this.e.d(bpxVar, z);
        if (d2 == null) {
            g(msg.TEXT_CLASSIFIER_GENERATE_LINKS, 5, epochMilli);
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/textclassifier/impl/AiaiTextClassifierLibWrapper", "generateLinksInternal", 141, "AiaiTextClassifierLibWrapper.java")).s("TextLinks is null, returning other");
            return bpy.b(bpxVar.a.toString());
        }
        ggp ggpVar = this.i;
        CharSequence charSequence = bpxVar.a;
        oto c = bpy.c();
        ArrayList parcelableArrayList = d2.getExtras().getParcelableArrayList("gms.textclassifier.text_link_extras");
        if (parcelableArrayList != null && parcelableArrayList.size() == d2.getLinks().size()) {
            z2 = true;
        } else {
            z2 = false;
        }
        lgl lglVar = new lgl();
        Iterator<TextLinks.TextLink> it = d2.getLinks().iterator();
        int i = 0;
        while (it.hasNext()) {
            Iterator<TextLinks.TextLink> it2 = it;
            TextLinks.TextLink next = it.next();
            if (z2 && parcelableArrayList.get(i) != null) {
                bundle = (Bundle) parcelableArrayList.get(i);
            } else {
                bundle = Bundle.EMPTY;
            }
            Bundle bundle2 = bundle;
            int i2 = i + 1;
            ArrayList arrayList = parcelableArrayList;
            lgl lglVar2 = new lgl();
            lgq d3 = ggp.d(bundle2);
            boolean z3 = z2;
            int size = d3.size();
            String str4 = str;
            int entityCount = next.getEntityCount();
            String str5 = str2;
            String str6 = str3;
            int i3 = 0;
            while (i3 < next.getEntityCount()) {
                String entity = next.getEntity(i3);
                long j = epochMilli;
                float confidenceScore = next.getConfidenceScore(entity);
                if (size == entityCount) {
                    b = ggpVar.c(entity, confidenceScore, (mix) d3.get(i3));
                } else {
                    b = bpg.b(entity, confidenceScore);
                }
                lglVar2.h(b);
                i3++;
                epochMilli = j;
            }
            lglVar.h(bpv.a(next.getStart(), next.getEnd(), lglVar2.f(), next, bundle2));
            parcelableArrayList = arrayList;
            it = it2;
            i = i2;
            z2 = z3;
            str = str4;
            str2 = str5;
            str3 = str6;
            epochMilli = epochMilli;
        }
        long j2 = epochMilli;
        String str7 = str;
        String str8 = str2;
        String str9 = str3;
        c.c = charSequence;
        c.e = d2;
        c.u(d2.getExtras());
        c.v(lglVar.f());
        bpy t = c.t();
        Stream filter = Collection.EL.stream(t.b).filter(new Predicate() { // from class: gom
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                return Predicate$CC.$default$negate(this);
            }

            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v20, types: [lgh] */
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                String str10;
                ?? r1;
                bpv bpvVar = (bpv) obj;
                int i4 = lgq.d;
                final lgq lgqVar = lmc.a;
                bpj bpjVar = bpxVar.b;
                if (bpjVar != null && (r1 = bpjVar.c) != 0) {
                    lgqVar = r1;
                }
                boolean z4 = false;
                if (Collection.EL.stream(bpvVar.c).max(Comparator.CC.comparingDouble(new ToDoubleFunction() { // from class: gok
                    @Override // java.util.function.ToDoubleFunction
                    public final double applyAsDouble(Object obj2) {
                        return ((bpg) obj2).b;
                    }
                })).isEmpty() || lgqVar == null) {
                    return false;
                }
                gon gonVar = gon.this;
                lgq lgqVar2 = bpvVar.c;
                lgy a = gonVar.a.a();
                gpr gprVar = gpr.GENERATE_LINKS;
                lph lphVar2 = gnd.a;
                if (lgqVar2.isEmpty()) {
                    ((lpe) ((lpe) gnd.a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/common/EntityUtil", "isValidByCollectionCutoff", 52, "EntityUtil.java")).s("isValidByCollectionCutoff scoreProvider#entityConfidence is empty");
                    return false;
                }
                bpg bpgVar = (bpg) Collection.EL.stream(bpvVar.c).max(new java.util.Comparator() { // from class: gnc
                    @Override // java.util.Comparator
                    public final int compare(Object obj2, Object obj3) {
                        float f = ((bpg) obj2).b;
                        float f2 = ((bpg) obj3).b;
                        lph lphVar3 = gnd.a;
                        return Float.compare(f, f2);
                    }
                }).orElse(bpg.b("", 0.0f));
                if (bpgVar.c.isEmpty() && !"entity".equals(bpgVar.a)) {
                    if ("".equals(bpgVar.a)) {
                        ((lpe) ((lpe) gnd.a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/common/EntityUtil", "isValidByCollectionCutoff", 80, "EntityUtil.java")).s("isValidByCollectionCutoff entity unknown");
                        return false;
                    } else if (a.containsKey(bpgVar.a)) {
                        Double d4 = (Double) a.get(bpgVar.a);
                        if (d4 != null && bpgVar.b >= d4.floatValue()) {
                            z4 = true;
                        }
                        if (!z4) {
                            lpe lpeVar = (lpe) ((lpe) gnd.a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/common/EntityUtil", "isValidByCollectionCutoff", 86, "EntityUtil.java");
                            String str11 = bpgVar.a;
                            Float valueOf = Float.valueOf(bpgVar.b);
                            Float valueOf2 = Float.valueOf(d4.floatValue());
                            if (d4 == null) {
                                str10 = "null";
                            } else {
                                str10 = "not null";
                            }
                            lpeVar.L("isValidByCollectionCutoff for [%s] did not pass cutoff. Cutoff is [%s], entityConfidence.score is [%f], cutoff.floatValue is [%s]", str11, str10, valueOf, valueOf2);
                            return z4;
                        }
                        return z4;
                    } else {
                        ((lpe) gnd.a.l().j("com/google/android/apps/miphone/aiai/textclassifier/common/EntityUtil", "isValidByCollectionCutoff", 97, "EntityUtil.java")).s("isValidByCollectionCutoff fail lenient and pass through the data");
                        return true;
                    }
                }
                Stream stream = Collection.EL.stream(bpgVar.d);
                Objects.requireNonNull(lgqVar);
                if (stream.anyMatch(new Predicate() { // from class: gnb
                    public final /* synthetic */ Predicate and(Predicate predicate) {
                        return Predicate$CC.$default$and(this, predicate);
                    }

                    public final /* synthetic */ Predicate negate() {
                        return Predicate$CC.$default$negate(this);
                    }

                    public final /* synthetic */ Predicate or(Predicate predicate) {
                        return Predicate$CC.$default$or(this, predicate);
                    }

                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        return lgh.this.contains((String) obj2);
                    }
                })) {
                    boolean c2 = gonVar.b.c(bpgVar.c, gprVar, bpgVar.b);
                    if (!c2) {
                        ((lpe) ((lpe) gnd.a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/common/EntityUtil", "isValidByCollectionCutoff", 71, "EntityUtil.java")).s("isValidByCollectionCutoff below threshold");
                        return c2;
                    }
                    return c2;
                }
                ((lpe) ((lpe) gnd.a.f()).j("com/google/android/apps/miphone/aiai/textclassifier/common/EntityUtil", "isValidByCollectionCutoff", 75, "EntityUtil.java")).v("isValidByCollectionCutoff vertical not supported %s", bpgVar.d);
                return false;
            }
        });
        int i4 = lgq.d;
        lgq lgqVar = (lgq) filter.collect(led.a);
        if (lgqVar.isEmpty()) {
            g(msg.TEXT_CLASSIFIER_GENERATE_LINKS, 4, j2);
            ((lpe) ((lpe) d.f()).j(str7, str8, 155, str9)).s("GenerateLinks did not find valid links, returning empty result");
            return bpy.b(bpxVar.a.toString());
        }
        h(msg.TEXT_CLASSIFIER_GENERATE_LINKS, 2, j2, String.valueOf(t.b.size()));
        oto otoVar = new oto(t);
        otoVar.v(lgqVar);
        return otoVar.t();
    }

    @Override // defpackage.bpq
    public final bqc e(bqa bqaVar, boolean z) {
        bpg b;
        long epochMilli = Instant.now().toEpochMilli();
        lph lphVar = d;
        ((lpe) lphVar.l().j("com/google/android/apps/miphone/aiai/textclassifier/impl/AiaiTextClassifierLibWrapper", "suggestSelectionInternal", 82, "AiaiTextClassifierLibWrapper.java")).G("[AiaiTextClassifierLibWrapper]: suggestSelectionInternal: for request [%s] on thread %s", bqaVar, Thread.currentThread());
        TextSelection e = this.e.e(bqaVar, z);
        if (e == null) {
            g(msg.TEXT_CLASSIFIER_SUGGEST_SELECTION, 5, epochMilli);
            ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/textclassifier/impl/AiaiTextClassifierLibWrapper", "suggestSelectionInternal", 91, "AiaiTextClassifierLibWrapper.java")).s("[AiaiTextClassifierLibWrapper]: suggestSelectionInternal: TextSelection is null, returning other");
            int i = bqaVar.b;
            int i2 = bqaVar.c;
            String b2 = gng.b();
            lgq m = lgq.m(bpg.b("other", 1.0f));
            bqb a = bqc.a();
            a.e(b2);
            a.f(i);
            a.b(i2);
            a.c(m);
            return a.a();
        }
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/textclassifier/impl/AiaiTextClassifierLibWrapper", "suggestSelectionInternal", 99, "AiaiTextClassifierLibWrapper.java")).s("[AiaiTextClassifierLibWrapper]: suggestSelectionInternal: return system response");
        ggp ggpVar = this.i;
        TextSelection textSelection = (TextSelection) Objects.requireNonNull(e);
        bqb a2 = bqc.a();
        Optional empty = Optional.empty();
        Optional empty2 = Optional.empty();
        lgl lglVar = new lgl();
        lgq d2 = ggp.d(textSelection.getExtras());
        int size = d2.size();
        int entityCount = textSelection.getEntityCount();
        for (int i3 = 0; i3 < textSelection.getEntityCount(); i3++) {
            String entity = textSelection.getEntity(i3);
            float confidenceScore = textSelection.getConfidenceScore(entity);
            if (size == entityCount) {
                b = ggpVar.c(entity, confidenceScore, (mix) d2.get(i3));
            } else {
                b = bpg.b(entity, confidenceScore);
            }
            lglVar.h(b);
        }
        empty.isPresent();
        a2.b = textSelection;
        a2.f(textSelection.getSelectionStartIndex());
        a2.b(textSelection.getSelectionEndIndex());
        a2.d(textSelection.getExtras());
        a2.c(lglVar.f());
        a2.e((String) empty2.orElse((String) Optional.ofNullable(textSelection.getId()).orElse("")));
        return a2.a();
    }

    public final void f() {
        this.h.g(new hel() { // from class: gol
            @Override // defpackage.hel
            public final void m(Object obj, Object obj2) {
                boolean z = ((gnm) obj2).F;
                boolean z2 = ((gnm) obj).F;
                if (z == z2) {
                    return;
                }
                gon.this.c = z2;
            }
        });
    }

    public final String toString() {
        return "AiaiTextClassifierLibWrapper";
    }
}
