package defpackage;

import android.app.PendingIntent;
import android.app.slice.Slice;
import android.app.slice.SliceItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Rect;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.os.LocaleList;
import android.service.autofill.Dataset;
import android.service.autofill.FillEventHistory;
import android.service.autofill.InlinePresentation;
import android.service.autofill.augmented.FillController;
import android.service.autofill.augmented.FillResponse;
import android.service.autofill.augmented.FillWindow;
import android.service.autofill.augmented.PresentationParams;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.InlineSuggestionsRequest;
import android.widget.inline.InlinePresentationSpec;
import com.google.android.apps.miphone.aiai.app.AiAiAugmentedAutofillService;
import com.google.android.apps.miphone.aiai.autofill.settings.keyboard.AttributionDialogActivity;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: bxk  reason: default package */
/* loaded from: classes.dex */
public final class bxk implements bxg {
    private final bxf a;
    private final bdy b;

    public bxk(bxf bxfVar, bdy bdyVar) {
        this.a = bxfVar;
        this.b = bdyVar;
    }

    @Override // defpackage.bxg
    public final int a(abs absVar) {
        InlineSuggestionsRequest v = absVar.v();
        if (v == null) {
            return 0;
        }
        return v.getMaxSuggestionCount();
    }

    @Override // defpackage.bxg
    public final LocaleList b(abs absVar) {
        InlineSuggestionsRequest v = absVar.v();
        if (v == null) {
            return LocaleList.getEmptyLocaleList();
        }
        return v.getSupportedLocales();
    }

    @Override // defpackage.bxg
    public final /* synthetic */ brb c(abs absVar, long j) {
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02c4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x024a A[SYNTHETIC] */
    @Override // defpackage.bxg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Optional d(final abs absVar, boc bocVar, final bdy bdyVar, final bdy bdyVar2, List list) {
        String str;
        lgq n;
        bdy bdyVar3;
        List<InlinePresentationSpec> list2;
        int i;
        int i2;
        char c;
        String str2;
        char c2;
        List list3 = list;
        if (a(absVar) > 0) {
            if (!list.isEmpty()) {
                bdy bdyVar4 = this.b;
                InlineSuggestionsRequest v = absVar.v();
                AutofillId autofillId = ((bqi) absVar.a).a;
                ArrayList arrayList = new ArrayList();
                if (v != null && !v.getInlinePresentationSpecs().isEmpty()) {
                    int min = Math.min(list.size(), v.getMaxSuggestionCount());
                    List<InlinePresentationSpec> inlinePresentationSpecs = v.getInlinePresentationSpecs();
                    int i3 = 0;
                    while (i3 < min) {
                        boa boaVar = (boa) list3.get(i3);
                        InlinePresentationSpec inlinePresentationSpec = inlinePresentationSpecs.get(Math.min(i3, inlinePresentationSpecs.size() - 1));
                        Bundle style = inlinePresentationSpec.getStyle();
                        Set set = pf.a;
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList<String> stringArrayList = style.getStringArrayList("androidx.autofill.inline.ui.version:key");
                        if (stringArrayList != null) {
                            int size = stringArrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                String str3 = stringArrayList.get(i4);
                                if (pf.a.contains(str3)) {
                                    arrayList2.add(str3);
                                }
                            }
                        }
                        if (arrayList2.contains("androidx.autofill.inline.ui.version:v1")) {
                            Context context = (Context) bdyVar4.a;
                            Intent intent = new Intent(context, AttributionDialogActivity.class);
                            intent.putExtra("providerType", boaVar.d.D);
                            intent.putExtra("candidate", boaVar.b.a);
                            intent.putExtra("contentSourcePackage", boaVar.c.a);
                            PendingIntent activity = PendingIntent.getActivity(context, i3, intent, 167772160);
                            Optional flatMap = boaVar.j.flatMap(new Function() { // from class: bxj
                                @Override // java.util.function.Function
                                /* renamed from: andThen */
                                public final /* synthetic */ Function mo39andThen(Function function) {
                                    return Function$CC.$default$andThen(this, function);
                                }

                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    return ((bob) obj).b();
                                }

                                public final /* synthetic */ Function compose(Function function) {
                                    return Function$CC.$default$compose(this, function);
                                }
                            });
                            final pg pgVar = new pg(activity);
                            pgVar.d = boaVar.b.a;
                            gax gaxVar = boaVar.d;
                            ogo.e(gaxVar, "candidateType");
                            int ordinal = gaxVar.ordinal();
                            if (ordinal == 4) {
                                str = "smartReply";
                            } else if (ordinal != 10) {
                                str = ordinal != 11 ? null : "screenshotMemory";
                            } else {
                                str = "smartReplyAICore";
                            }
                            if (str == null) {
                                n = lgq.m("aiai");
                            } else {
                                n = lgq.n("aiai", str);
                            }
                            pgVar.e = n;
                            Optional optional = boaVar.h;
                            Objects.requireNonNull(pgVar);
                            optional.ifPresent(new Consumer() { // from class: bxi
                                @Override // java.util.function.Consumer
                                public final void accept(Object obj) {
                                    pg.this.c = (Icon) obj;
                                }

                                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                    return Consumer$CC.$default$andThen(this, consumer);
                                }
                            });
                            if (pgVar.d == null && pgVar.c == null) {
                                throw new IllegalStateException("Title, subtitle, start icon, end icon are all null. Please set value for at least one of them");
                            }
                            if (pgVar.b != null) {
                                Icon icon = pgVar.c;
                                if (icon != null) {
                                    pgVar.a.addIcon(icon, null, Collections.singletonList("inline_start_icon"));
                                }
                                CharSequence charSequence = pgVar.d;
                                if (charSequence != null) {
                                    bdyVar3 = bdyVar4;
                                    pgVar.a.addText(charSequence, null, Collections.singletonList("inline_title"));
                                } else {
                                    bdyVar3 = bdyVar4;
                                }
                                PendingIntent pendingIntent = pgVar.b;
                                if (pendingIntent != null) {
                                    Slice.Builder builder = pgVar.a;
                                    list2 = inlinePresentationSpecs;
                                    builder.addAction(pendingIntent, new Slice.Builder(builder).addHints(Collections.singletonList("inline_attribution")).build(), null);
                                } else {
                                    list2 = inlinePresentationSpecs;
                                }
                                List<String> list4 = pgVar.e;
                                if (list4 != null) {
                                    pgVar.a.addHints(list4);
                                }
                                Slice.Builder builder2 = pgVar.a;
                                int i5 = ph.b;
                                Slice build = builder2.build();
                                Iterator<SliceItem> it = build.getItems().iterator();
                                while (it.hasNext()) {
                                    SliceItem next = it.next();
                                    String format = next.getFormat();
                                    int hashCode = format.hashCode();
                                    Iterator<SliceItem> it2 = it;
                                    int i6 = min;
                                    if (hashCode == -1422950858) {
                                        if (format.equals("action")) {
                                            c = 2;
                                        }
                                        c = 65535;
                                    } else if (hashCode != 3556653) {
                                        if (hashCode == 100313435 && format.equals("image")) {
                                            c = 0;
                                        }
                                        c = 65535;
                                    } else {
                                        if (format.equals("text")) {
                                            c = 1;
                                        }
                                        c = 65535;
                                    }
                                    if (c == 0) {
                                        if (next.getIcon() != null) {
                                            if (next.getHints().contains("inline_start_icon")) {
                                                str2 = "inline_start_icon";
                                            } else if (next.getHints().contains("inline_end_icon")) {
                                                str2 = "inline_end_icon";
                                            }
                                            if (str2 == null) {
                                            }
                                        }
                                        str2 = null;
                                        if (str2 == null) {
                                        }
                                    } else if (c != 1) {
                                        if (c == 2 && next.getAction() != null && next.getHints().contains("inline_attribution")) {
                                            str2 = "inline_attribution";
                                            if (str2 == null) {
                                                int i7 = i3;
                                                switch (str2.hashCode()) {
                                                    case -1790855426:
                                                        if (str2.equals("inline_subtitle")) {
                                                            c2 = 1;
                                                            break;
                                                        }
                                                        c2 = 65535;
                                                        break;
                                                    case -1269099888:
                                                        if (str2.equals("inline_content_description")) {
                                                            c2 = 5;
                                                            break;
                                                        }
                                                        c2 = 65535;
                                                        break;
                                                    case -145102948:
                                                        if (str2.equals("inline_start_icon")) {
                                                            c2 = 2;
                                                            break;
                                                        }
                                                        c2 = 65535;
                                                        break;
                                                    case 729157938:
                                                        if (str2.equals("inline_title")) {
                                                            c2 = 0;
                                                            break;
                                                        }
                                                        c2 = 65535;
                                                        break;
                                                    case 1020097497:
                                                        if (str2.equals("inline_attribution")) {
                                                            c2 = 4;
                                                            break;
                                                        }
                                                        c2 = 65535;
                                                        break;
                                                    case 1994860611:
                                                        if (str2.equals("inline_end_icon")) {
                                                            c2 = 3;
                                                            break;
                                                        }
                                                        c2 = 65535;
                                                        break;
                                                    default:
                                                        c2 = 65535;
                                                        break;
                                                }
                                                if (c2 == 0) {
                                                    next.getText().toString();
                                                } else if (c2 == 1) {
                                                    next.getText().toString();
                                                } else if (c2 == 2) {
                                                    next.getIcon();
                                                } else if (c2 == 3) {
                                                    next.getIcon();
                                                } else if (c2 == 4) {
                                                    next.getAction();
                                                } else if (c2 == 5) {
                                                    next.getText();
                                                }
                                                it = it2;
                                                min = i6;
                                                i3 = i7;
                                            } else {
                                                it = it2;
                                                min = i6;
                                            }
                                        }
                                        str2 = null;
                                        if (str2 == null) {
                                        }
                                    } else {
                                        if (!TextUtils.isEmpty(next.getText())) {
                                            if (next.getHints().contains("inline_title")) {
                                                str2 = "inline_title";
                                            } else if (next.getHints().contains("inline_subtitle")) {
                                                str2 = "inline_subtitle";
                                            } else if (next.getHints().contains("inline_content_description")) {
                                                str2 = "inline_content_description";
                                            }
                                            if (str2 == null) {
                                            }
                                        }
                                        str2 = null;
                                        if (str2 == null) {
                                        }
                                    }
                                }
                                i = min;
                                i2 = i3;
                                InlinePresentation inlinePresentation = new InlinePresentation((Slice) flatMap.orElse(build), inlinePresentationSpec, false);
                                IntentSender intentSender = (IntentSender) boaVar.i.map(new Function() { // from class: bxl
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo39andThen(Function function) {
                                        if (r1 != 0) {
                                            return Function$CC.$default$andThen(this, function);
                                        }
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        if (r1 != 0) {
                                            return ((PendingIntent) obj).getIntentSender();
                                        }
                                        return ((bob) obj).c();
                                    }

                                    public final /* synthetic */ Function compose(Function function) {
                                        if (r1 != 0) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }).orElse(null);
                                Dataset.Builder authentication = new Dataset.Builder(inlinePresentation).setId(boaVar.a).setAuthentication(intentSender);
                                boaVar.b.c.isPresent();
                                authentication.setValue(autofillId, intentSender == null ? (AutofillValue) boaVar.j.flatMap(new Function() { // from class: bxl
                                    @Override // java.util.function.Function
                                    /* renamed from: andThen */
                                    public final /* synthetic */ Function mo39andThen(Function function) {
                                        if (r1 != 0) {
                                            return Function$CC.$default$andThen(this, function);
                                        }
                                        return Function$CC.$default$andThen(this, function);
                                    }

                                    @Override // java.util.function.Function
                                    public final Object apply(Object obj) {
                                        if (r1 != 0) {
                                            return ((PendingIntent) obj).getIntentSender();
                                        }
                                        return ((bob) obj).c();
                                    }

                                    public final /* synthetic */ Function compose(Function function) {
                                        if (r1 != 0) {
                                            return Function$CC.$default$compose(this, function);
                                        }
                                        return Function$CC.$default$compose(this, function);
                                    }
                                }).orElse(AutofillValue.forText(boaVar.b.a)) : null);
                                arrayList.add(authentication.build());
                            } else {
                                throw new IllegalStateException("Attribution intent cannot be null.");
                            }
                        } else {
                            bdyVar3 = bdyVar4;
                            list2 = inlinePresentationSpecs;
                            i = min;
                            i2 = i3;
                        }
                        i3 = i2 + 1;
                        bdyVar4 = bdyVar3;
                        list3 = list;
                        inlinePresentationSpecs = list2;
                        min = i;
                    }
                }
                if (!arrayList.isEmpty()) {
                    FillResponse.Builder builder3 = new FillResponse.Builder();
                    String str4 = bocVar.a;
                    Bundle bundle = new Bundle();
                    bundle.putString("requestId", str4);
                    return Optional.of(builder3.setClientState(bundle).setInlineSuggestions(arrayList).build());
                }
            }
            return Optional.empty();
        }
        if (list.size() == 1) {
            final bxf bxfVar = this.a;
            final boa boaVar2 = (boa) list.get(0);
            final Runnable runnable = new Runnable() { // from class: bxc
                @Override // java.lang.Runnable
                public final void run() {
                    abs absVar2 = absVar;
                    Object obj = absVar2.a;
                    bdyVar2.c();
                    bxe bxeVar = new bxe(0);
                    boa boaVar3 = boaVar2;
                    AutofillId autofillId2 = ((bqi) obj).a;
                    ((FillController) bdyVar.a).autofill(Arrays.asList(new Pair(autofillId2, (AutofillValue) boaVar3.j.flatMap(bxeVar).orElse(AutofillValue.forText(boaVar3.b.a)))));
                    boq c3 = boq.c(absVar2.s());
                    bxf bxfVar2 = bxf.this;
                    bxfVar2.d.execute(new bxd(bxfVar2, c3, obj, boaVar3, 1));
                }
            };
            final bxd bxdVar = new bxd(bxfVar, bdyVar2, absVar, boaVar2, 0);
            View view = (View) boaVar2.j.flatMap(new bxe(1)).orElseGet(new Supplier() { // from class: bxb
                @Override // java.util.function.Supplier
                public final Object get() {
                    return bxf.this.b.a(boaVar2, runnable, bxdVar);
                }
            });
            bdy bdyVar5 = bxfVar.e;
            view.measure(View.MeasureSpec.makeMeasureSpec((int) (((bdy) bdyVar5.a).f() * 0.8999999761581421d), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (((bdy) bdyVar5.a).e() * 0.8999999761581421d), Integer.MIN_VALUE));
            Rect rect = new Rect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            PresentationParams t = absVar.t();
            hgz.at(t);
            PresentationParams.Area suggestionArea = t.getSuggestionArea();
            hgz.at(suggestionArea);
            suggestionArea.getBounds().set(rect);
            if (!((FillWindow) bdyVar2.a).update(suggestionArea, view, 0L)) {
                ((lpe) bxf.a.m().j("com/google/android/apps/miphone/aiai/autofill/connector/FillWindowUi", "addSuggestionViewToFillWindow", 56, "FillWindowUi.java")).s("Encountered issue updating augmented autofill window view.");
            } else {
                ((lpe) bxf.a.m().j("com/google/android/apps/miphone/aiai/autofill/connector/FillWindowUi", "addSuggestionViewToFillWindow", 60, "FillWindowUi.java")).s("Showing augmented autofill suggestion.");
                return Optional.of(new FillResponse.Builder().setFillWindow((FillWindow) bdyVar2.a).build());
            }
        }
        return Optional.empty();
    }

    @Override // defpackage.bxg
    public final lgq e(pac pacVar) {
        String str;
        boolean z;
        FillEventHistory fillEventHistory = ((AiAiAugmentedAutofillService) pacVar.a).getFillEventHistory();
        if (fillEventHistory == null) {
            int i = lgq.d;
            return lmc.a;
        }
        List<FillEventHistory.Event> events = fillEventHistory.getEvents();
        if (events == null) {
            int i2 = lgq.d;
            return lmc.a;
        }
        int i3 = lgq.d;
        lgl lglVar = new lgl();
        for (FillEventHistory.Event event : events) {
            Bundle clientState = event.getClientState();
            if (clientState != null) {
                str = clientState.getString("requestId");
            } else {
                str = null;
            }
            if (str != null) {
                Optional ofNullable = Optional.ofNullable(event.getDatasetId());
                if (event.getType() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                lglVar.h(new bnx(str, ofNullable, z));
            }
        }
        return lglVar.f();
    }

    @Override // defpackage.bxg
    public final boolean f(pac pacVar, ComponentName componentName, bqi bqiVar) {
        try {
            return ((AiAiAugmentedAutofillService) pacVar.a).requestAutofill(componentName, bqiVar.a);
        } catch (RuntimeException e) {
            ((lpe) ((lpe) ((lpe) AiAiAugmentedAutofillService.a.h()).i(e)).j("com/google/android/apps/miphone/aiai/app/AiAiAugmentedAutofillService$1", "requestAutofill", 'c', "AiAiAugmentedAutofillService.java")).s("Failed to requestAutofill.");
            return false;
        }
    }
}
