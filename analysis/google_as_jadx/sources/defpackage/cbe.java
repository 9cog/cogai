package defpackage;

import android.util.Pair;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.Collection;
import java.util.EnumSet;
import java.util.List;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: cbe  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class cbe implements Runnable {
    public final /* synthetic */ Object a;
    public final /* synthetic */ Object b;
    private final /* synthetic */ int c;

    public /* synthetic */ cbe(cbi cbiVar, Object obj, int i) {
        this.c = i;
        this.a = cbiVar;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                bys bysVar = (bys) this.b;
                ((lpe) cbi.a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/LearningControllerImpl", "onInputSessionCompletedInternal", 188, "LearningControllerImpl.java")).G("LearningControllerImpl#onInputSessionCompletedInternal: slot: %s, autofillId: %s", bysVar.a(), bysVar.b);
                final cbi cbiVar = (cbi) this.a;
                cbiVar.b.b(bysVar).ifPresent(new Consumer() { // from class: cbd
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        lgq f;
                        String str;
                        int i2;
                        cao caoVar = (cao) obj;
                        lgq lgqVar = caoVar.a;
                        boolean isEmpty = lgqVar.isEmpty();
                        cbi cbiVar2 = cbi.this;
                        String str2 = "evaluateInputSessionData";
                        if (isEmpty) {
                            ((lpe) caz.a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataEvaluator", "evaluateInputSessionData", 59, "InputSessionDataEvaluator.java")).s("InputSessionDataEvaluator#evaluateInputSessionData: data.fillRequests() is empty.");
                            f = lmc.a;
                        } else {
                            lmc lmcVar = (lmc) lgqVar;
                            int i3 = lmcVar.c;
                            EnumSet noneOf = EnumSet.noneOf(caw.class);
                            if (i3 > 1) {
                                ((lpe) caz.a.l().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataEvaluator", "evaluateInputSessionData", 65, "InputSessionDataEvaluator.java")).t("InputSessionDataEvaluator#evaluateInputSessionData: input session with multiple (%d) Autofill requests.", lmcVar.c);
                                noneOf.add(caw.INPUT_SESSION_WITH_MULTIPLE_REQUESTS);
                            }
                            Optional optional = caoVar.b;
                            String str3 = "";
                            if (optional.isEmpty()) {
                                ((lpe) caz.a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataEvaluator", "evaluateInputSessionData", 79, "InputSessionDataEvaluator.java")).s("InputSessionDataEvaluator#evaluateInputSessionData: input session not available.");
                                noneOf.add(caw.INPUT_SESSION_NOT_AVAILABLE);
                            } else {
                                Pair pair = (Pair) hgz.u(((bys) optional.get()).c, null);
                                if (pair != null) {
                                    str3 = hgz.ax((String) pair.second);
                                }
                                if (((bys) optional.get()).g) {
                                    ((lpe) caz.a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataEvaluator", "evaluateInputSessionData", 95, "InputSessionDataEvaluator.java")).s("InputSessionDataEvaluator#evaluateInputSessionData: text pasted interaction.");
                                    noneOf.add(caw.MAYBE_CLIPBOARD_PASTED);
                                }
                            }
                            if (str3.isEmpty()) {
                                ((lpe) caz.a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataEvaluator", "evaluateInputSessionData", 101, "InputSessionDataEvaluator.java")).s("InputSessionDataEvaluator#evaluateInputSessionData: no label.");
                                noneOf.add(caw.NO_LABEL);
                            }
                            EnumSet copyOf = EnumSet.copyOf((Collection) noneOf);
                            copyOf.add(caw.NO_USER_INTERACTION);
                            lgl lglVar = new lgl();
                            int i4 = lmcVar.c;
                            int i5 = 0;
                            while (i5 < i4) {
                                caz cazVar = cbiVar2.c;
                                cav cavVar = (cav) lgqVar.get(i5);
                                String str4 = str2;
                                long j = cavVar.a;
                                if (optional.isPresent()) {
                                    bys bysVar2 = (bys) optional.get();
                                    bysVar2.b();
                                    byr byrVar = (byr) bysVar2.f.get(Long.valueOf(j));
                                    if (byrVar != null && byrVar.a) {
                                        lglVar.h(cazVar.a(cavVar, str3, noneOf));
                                        str = str4;
                                        i5++;
                                        str2 = str;
                                    }
                                }
                                str = str4;
                                ((lpe) caz.a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataEvaluator", str, 115, "InputSessionDataEvaluator.java")).s("InputSessionDataEvaluator#evaluateInputSessionData: no user interaction.");
                                lglVar.h(cazVar.a(cavVar, str3, copyOf));
                                i5++;
                                str2 = str;
                            }
                            f = lglVar.f();
                        }
                        int i6 = 0;
                        while (i6 < ((lmc) f).c) {
                            cax caxVar = (cax) f.get(i6);
                            ((lpe) cbi.a.l().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/LearningControllerImpl", "sendDataToLogger", 213, "LearningControllerImpl.java")).v("LearningControllerImpl#sendDataToLogger: ### %s", caxVar);
                            lnq it = cbiVar2.d.iterator();
                            while (true) {
                                i2 = i6 + 1;
                                if (it.hasNext()) {
                                    ((caj) it.next()).a(caxVar);
                                }
                            }
                            i6 = i2;
                        }
                    }

                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                return;
            }
            ?? r0 = this.a;
            if (!r0.isEmpty()) {
                ((cbi) this.b).b.d(r0);
                return;
            }
            return;
        }
        final cbi cbiVar2 = (cbi) this.a;
        Collection.EL.forEach(cbiVar2.b.a((boq) this.b), new Consumer() { // from class: cbd
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                lgq f;
                String str;
                int i2;
                cao caoVar = (cao) obj;
                lgq lgqVar = caoVar.a;
                boolean isEmpty = lgqVar.isEmpty();
                cbi cbiVar22 = cbi.this;
                String str2 = "evaluateInputSessionData";
                if (isEmpty) {
                    ((lpe) caz.a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataEvaluator", "evaluateInputSessionData", 59, "InputSessionDataEvaluator.java")).s("InputSessionDataEvaluator#evaluateInputSessionData: data.fillRequests() is empty.");
                    f = lmc.a;
                } else {
                    lmc lmcVar = (lmc) lgqVar;
                    int i3 = lmcVar.c;
                    EnumSet noneOf = EnumSet.noneOf(caw.class);
                    if (i3 > 1) {
                        ((lpe) caz.a.l().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataEvaluator", "evaluateInputSessionData", 65, "InputSessionDataEvaluator.java")).t("InputSessionDataEvaluator#evaluateInputSessionData: input session with multiple (%d) Autofill requests.", lmcVar.c);
                        noneOf.add(caw.INPUT_SESSION_WITH_MULTIPLE_REQUESTS);
                    }
                    Optional optional = caoVar.b;
                    String str3 = "";
                    if (optional.isEmpty()) {
                        ((lpe) caz.a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataEvaluator", "evaluateInputSessionData", 79, "InputSessionDataEvaluator.java")).s("InputSessionDataEvaluator#evaluateInputSessionData: input session not available.");
                        noneOf.add(caw.INPUT_SESSION_NOT_AVAILABLE);
                    } else {
                        Pair pair = (Pair) hgz.u(((bys) optional.get()).c, null);
                        if (pair != null) {
                            str3 = hgz.ax((String) pair.second);
                        }
                        if (((bys) optional.get()).g) {
                            ((lpe) caz.a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataEvaluator", "evaluateInputSessionData", 95, "InputSessionDataEvaluator.java")).s("InputSessionDataEvaluator#evaluateInputSessionData: text pasted interaction.");
                            noneOf.add(caw.MAYBE_CLIPBOARD_PASTED);
                        }
                    }
                    if (str3.isEmpty()) {
                        ((lpe) caz.a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataEvaluator", "evaluateInputSessionData", 101, "InputSessionDataEvaluator.java")).s("InputSessionDataEvaluator#evaluateInputSessionData: no label.");
                        noneOf.add(caw.NO_LABEL);
                    }
                    EnumSet copyOf = EnumSet.copyOf((java.util.Collection) noneOf);
                    copyOf.add(caw.NO_USER_INTERACTION);
                    lgl lglVar = new lgl();
                    int i4 = lmcVar.c;
                    int i5 = 0;
                    while (i5 < i4) {
                        caz cazVar = cbiVar22.c;
                        cav cavVar = (cav) lgqVar.get(i5);
                        String str4 = str2;
                        long j = cavVar.a;
                        if (optional.isPresent()) {
                            bys bysVar2 = (bys) optional.get();
                            bysVar2.b();
                            byr byrVar = (byr) bysVar2.f.get(Long.valueOf(j));
                            if (byrVar != null && byrVar.a) {
                                lglVar.h(cazVar.a(cavVar, str3, noneOf));
                                str = str4;
                                i5++;
                                str2 = str;
                            }
                        }
                        str = str4;
                        ((lpe) caz.a.m().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/InputSessionDataEvaluator", str, 115, "InputSessionDataEvaluator.java")).s("InputSessionDataEvaluator#evaluateInputSessionData: no user interaction.");
                        lglVar.h(cazVar.a(cavVar, str3, copyOf));
                        i5++;
                        str2 = str;
                    }
                    f = lglVar.f();
                }
                int i6 = 0;
                while (i6 < ((lmc) f).c) {
                    cax caxVar = (cax) f.get(i6);
                    ((lpe) cbi.a.l().j("com/google/android/apps/miphone/aiai/autofill/supervision/impl/LearningControllerImpl", "sendDataToLogger", 213, "LearningControllerImpl.java")).v("LearningControllerImpl#sendDataToLogger: ### %s", caxVar);
                    lnq it = cbiVar22.d.iterator();
                    while (true) {
                        i2 = i6 + 1;
                        if (it.hasNext()) {
                            ((caj) it.next()).a(caxVar);
                        }
                    }
                    i6 = i2;
                }
            }

            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    public /* synthetic */ cbe(cbi cbiVar, List list, int i) {
        this.c = i;
        this.b = cbiVar;
        this.a = list;
    }
}
