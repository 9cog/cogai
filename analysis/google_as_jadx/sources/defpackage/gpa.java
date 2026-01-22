package defpackage;

import android.app.RemoteAction;
import android.view.textclassifier.SelectionEvent;
import android.view.textclassifier.TextClassificationSessionId;
import j$.util.Collection;
import j$.util.Comparator;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
/* compiled from: PG */
/* renamed from: gpa  reason: default package */
/* loaded from: classes.dex */
public final class gpa implements gov {
    public static final /* synthetic */ int a = 0;
    private static final lgy b;
    private final egr c;
    private final icq d;

    static {
        lgu lguVar = new lgu();
        lguVar.h(1, msb.SELECTION_STARTED);
        lguVar.h(2, msb.SELECTION_MODIFIED);
        lguVar.h(3, msb.SMART_SELECTION_SINGLE);
        lguVar.h(4, msb.SMART_SELECTION_MULTI);
        lguVar.h(5, msb.AUTO_SELECTION);
        lguVar.h(100, msb.OVERTYPE);
        lguVar.h(101, msb.COPY_ACTION);
        lguVar.h(102, msb.PASTE_ACTION);
        lguVar.h(103, msb.CUT_ACTION);
        lguVar.h(104, msb.SHARE_ACTION);
        lguVar.h(105, msb.SMART_SHARE_ACTION);
        lguVar.h(106, msb.DRAG_ACTION);
        lguVar.h(107, msb.ABANDON_ACTION);
        lguVar.h(108, msb.OTHER_ACTION);
        lguVar.h(200, msb.SELECT_ALL_ACTION);
        lguVar.h(201, msb.RESET_ACTION);
        b = lguVar.b();
    }

    public gpa(egr egrVar, icq icqVar) {
        this.c = egrVar;
        this.d = icqVar;
    }

    private static bgw c(SelectionEvent selectionEvent, lgq lgqVar, Optional optional) {
        String str;
        int i;
        TextClassificationSessionId sessionId = selectionEvent.getSessionId();
        final mns createBuilder = bgw.a.createBuilder();
        String str2 = "";
        if (sessionId == null) {
            str = "";
        } else {
            str = sessionId.toString();
        }
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bgw bgwVar = (bgw) createBuilder.b;
        str.getClass();
        bgwVar.b |= 1;
        bgwVar.c = str;
        msb msbVar = (msb) b.getOrDefault(Integer.valueOf(selectionEvent.getEventType()), msb.EVENT_TYPE_UNKNOWN);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bgw bgwVar2 = (bgw) createBuilder.b;
        bgwVar2.d = msbVar.r;
        bgwVar2.b |= 2;
        msi k = wq.k(selectionEvent.getEntityType());
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bgw bgwVar3 = (bgw) createBuilder.b;
        bgwVar3.e = k.W;
        bgwVar3.b |= 4;
        String resultId = selectionEvent.getResultId();
        String c = gng.c(resultId);
        long j = 0;
        if (c.equals("androidtc") || c.equals("aiaiwebreftc")) {
            lgq a2 = gng.a(resultId);
            if (!a2.isEmpty()) {
                try {
                    j = Long.parseLong(dor.aa((String) a2.get(0), gng.d(resultId)).d);
                } catch (NumberFormatException unused) {
                }
            }
        }
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bgw bgwVar4 = (bgw) createBuilder.b;
        bgwVar4.b |= 8;
        bgwVar4.f = j;
        int start = selectionEvent.getStart();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bgw bgwVar5 = (bgw) createBuilder.b;
        bgwVar5.b |= 16;
        bgwVar5.g = start;
        int end = selectionEvent.getEnd();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bgw bgwVar6 = (bgw) createBuilder.b;
        bgwVar6.b |= 32;
        bgwVar6.h = end;
        int smartStart = selectionEvent.getSmartStart();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bgw bgwVar7 = (bgw) createBuilder.b;
        bgwVar7.b |= 64;
        bgwVar7.i = smartStart;
        int smartEnd = selectionEvent.getSmartEnd();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        bgw bgwVar8 = (bgw) createBuilder.b;
        bgwVar8.b |= 128;
        bgwVar8.j = smartEnd;
        if (!lgqVar.isEmpty()) {
            lgq lgqVar2 = (lgq) Collection.EL.stream(lgqVar).max(Comparator.CC.comparingDouble(new ToDoubleFunction() { // from class: gnh
                @Override // java.util.function.ToDoubleFunction
                public final double applyAsDouble(Object obj) {
                    return ((bpg) obj).b;
                }
            })).map(new Function() { // from class: gni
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
                        return ((bpg) obj).c;
                    }
                    return ((lhz) obj).w();
                }

                public final /* synthetic */ Function compose(Function function) {
                    if (r1 != 0) {
                        return Function$CC.$default$compose(this, function);
                    }
                    return Function$CC.$default$compose(this, function);
                }
            }).map(new Function() { // from class: gni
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
                        return ((bpg) obj).c;
                    }
                    return ((lhz) obj).w();
                }

                public final /* synthetic */ Function compose(Function function) {
                    if (r1 != 0) {
                        return Function$CC.$default$compose(this, function);
                    }
                    return Function$CC.$default$compose(this, function);
                }
            }).orElse(lmc.a);
            if (!lgqVar2.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                for (int i2 = 0; i2 < lgqVar2.size(); i2++) {
                    if (((String) lgqVar2.get(i2)).startsWith("/collection/")) {
                        String replace = ((String) lgqVar2.get(i2)).replace("/collection/", "");
                        int length = sb.length();
                        if (sb.length() > 0) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        if (length + i + replace.length() > 80) {
                            break;
                        }
                        if (sb.length() > 0) {
                            sb.append(",");
                        }
                        sb.append(replace);
                    }
                }
                str2 = sb.toString();
            }
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            bgw bgwVar9 = (bgw) createBuilder.b;
            bgwVar9.b |= 256;
            bgwVar9.k = str2;
        }
        optional.ifPresent(new Consumer() { // from class: goz
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                String str3 = (String) obj;
                int i3 = gpa.a;
                String substring = str3.substring(0, Math.min(str3.length(), 6));
                mns mnsVar = mns.this;
                if (!mnsVar.b.isMutable()) {
                    mnsVar.o();
                }
                bgw bgwVar10 = (bgw) mnsVar.b;
                bgw bgwVar11 = bgw.a;
                substring.getClass();
                bgwVar10.b |= 512;
                bgwVar10.l = substring;
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        return (bgw) createBuilder.m();
    }

    @Override // defpackage.gov
    public final void a(TextClassificationSessionId textClassificationSessionId, SelectionEvent selectionEvent) {
        Optional j = this.d.j(selectionEvent.getResultId());
        if (j.isEmpty()) {
            egr egrVar = this.c;
            int i = lgq.d;
            egrVar.z(c(selectionEvent, lmc.a, Optional.empty()));
            return;
        }
        this.c.z(c(selectionEvent, ((bpp) j.get()).d, Collection.EL.stream(((bpp) j.get()).c).findFirst().map(new Function() { // from class: goy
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
                    return ((RemoteAction) obj).getTitle();
                }
                return ((CharSequence) obj).toString();
            }

            public final /* synthetic */ Function compose(Function function) {
                if (r1 != 0) {
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
        }).map(new Function() { // from class: goy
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
                    return ((RemoteAction) obj).getTitle();
                }
                return ((CharSequence) obj).toString();
            }

            public final /* synthetic */ Function compose(Function function) {
                if (r1 != 0) {
                    return Function$CC.$default$compose(this, function);
                }
                return Function$CC.$default$compose(this, function);
            }
        })));
    }

    @Override // defpackage.gov
    public final void b(TextClassificationSessionId textClassificationSessionId, Object obj) {
    }
}
