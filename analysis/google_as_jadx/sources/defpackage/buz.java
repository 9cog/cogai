package defpackage;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.BlendMode;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.apps.miphone.aiai.autofill.candidates.smartreply.SmartActionDelegateActivity;
import j$.time.Instant;
import j$.util.Collection;
import j$.util.Comparator;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.Locale;
import java.util.Set;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: buz  reason: default package */
/* loaded from: classes.dex */
public final class buz implements bon {
    public static final /* synthetic */ int a = 0;
    private static final lph b = flb.a;
    private final nco c;
    private final edg d;
    private final bxv e;
    private final hdy f;
    private msf g = msf.MODEL_STATUS_UNKNOWN;
    private final gax h;
    private final nzn i;

    public buz(nco ncoVar, edg edgVar, bxv bxvVar, Context context, hdy hdyVar) {
        this.c = ncoVar;
        this.d = edgVar;
        this.e = bxvVar;
        gax gaxVar = gax.SMART_REPLY;
        this.h = gaxVar;
        this.i = new nzn(context, edgVar, gaxVar, (char[]) null);
        this.f = hdyVar;
    }

    @Override // defpackage.bon
    public final int a() {
        return 5;
    }

    @Override // defpackage.bon
    public final bom b() {
        lhz lhzVar = ((bvy) this.d.b()).b;
        ogo.d(lhzVar, "targets(...)");
        return new bom(lhzVar);
    }

    @Override // defpackage.bon
    public final gax c() {
        return this.h;
    }

    @Override // defpackage.bon
    public final gbj d() {
        gbj gbjVar = ((bvy) this.d.b()).g;
        ogo.d(gbjVar, "uiMode(...)");
        return gbjVar;
    }

    @Override // defpackage.bon
    public final msf e() {
        return this.g;
    }

    @Override // defpackage.bon
    public final void f() {
        this.g = msf.MODEL_STATUS_TIME_OUT;
    }

    @Override // defpackage.bon
    public final void g(eay eayVar) {
        this.e.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f6, code lost:
        if (j$.util.Objects.equals(defpackage.bpl.a, ((defpackage.bpl) defpackage.hgz.v(r2.d)).c) == false) goto L48;
     */
    /* JADX WARN: Type inference failed for: r10v1, types: [edg, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v7, types: [edg, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3, types: [edg, java.lang.Object] */
    @Override // defpackage.bon
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(boc bocVar) {
        boolean equals;
        msf msfVar;
        lgq lgqVar;
        Object obj;
        bpb bpbVar;
        int i;
        int i2;
        boolean z;
        Optional empty;
        boolean z2;
        Set set;
        Set set2;
        this.g = msf.MODEL_STATUS_NOT_RUN;
        if (!((bvh) this.f.f()).e) {
            return bol.e(":d");
        }
        if (((bvh) this.f.f()).d.contains(bocVar.d.a)) {
            return bol.e(":b");
        }
        lhz lhzVar = ((bvy) this.d.b()).i;
        String str = bocVar.g;
        efu efuVar = bvc.a;
        if (!str.isEmpty() && !lhzVar.isEmpty()) {
            LocaleList forLanguageTags = LocaleList.forLanguageTags(str);
            for (int i3 = 0; i3 < forLanguageTags.size(); i3++) {
                Locale locale = forLanguageTags.get(i3);
                if (!lhzVar.contains(locale.toLanguageTag()) && !lhzVar.contains(locale.getLanguage())) {
                }
            }
            return bol.e(":nl");
        }
        if (!((bvy) this.d.b()).c.contains(bocVar.d.a)) {
            return bol.e(":ntgt");
        }
        this.e.b(bocVar.e);
        bxu bxuVar = this.e.a;
        if (bxuVar == null) {
            return bol.e(":nconv");
        }
        boq boqVar = bocVar.d;
        String str2 = boqVar.a;
        ComponentName componentName = bxuVar.b;
        boolean equals2 = str2.equals(componentName.getPackageName());
        String str3 = boqVar.b;
        if (str3 == null) {
            if (componentName.getClassName() == null) {
                equals = true;
            } else {
                equals = false;
            }
        } else {
            equals = str3.equals(componentName.getClassName());
        }
        if (equals2 && equals) {
            if (!bxuVar.d.isEmpty()) {
                if (!bxuVar.d.isEmpty()) {
                }
                StringBuilder sb = new StringBuilder(":tc");
                int min = Math.min(((bvy) this.d.b()).d, bocVar.f);
                lgq lgqVar2 = bxuVar.d;
                Bundle bundle = Bundle.EMPTY;
                iji a2 = bpc.a();
                a2.n(lgqVar2);
                a2.m(min);
                a2.k("");
                a2.l(bundle);
                bpc j = a2.j();
                lph lphVar = b;
                lphVar.m().z("TC request with last %d messages: %s", j.a.size(), j);
                nco ncoVar = this.c;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                bpe a3 = ((bpq) ncoVar.a()).a(j, true);
                sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                lphVar.m().v("TC response: %s", a3);
                if (a3.a.isEmpty()) {
                    msfVar = msf.MODEL_STATUS_EMPTY_RESULT;
                } else {
                    msfVar = msf.MODEL_STATUS_SUCCEED;
                }
                this.g = msfVar;
                nzn nznVar = this.i;
                ComponentName componentName2 = bxuVar.b;
                Instant instant = bxuVar.a;
                boq c = boq.c(componentName2);
                long epochMilli = instant.toEpochMilli();
                bol bolVar = bol.d;
                nqj nqjVar = new nqj(null, null, null, null, null);
                lgq lgqVar3 = a3.a;
                if (((bvy) nznVar.a.b()).j) {
                    lgqVar3 = (lgq) Collection.EL.stream(lgqVar3).sorted(Comparator.EL.reversed(Comparator.CC.comparing(new Function() { // from class: bvb
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo39andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            return Float.valueOf(((bpb) obj2).d);
                        }

                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }))).collect(led.a);
                }
                int size = lgqVar3.size();
                int i4 = 1;
                int i5 = 0;
                while (i5 < size) {
                    bpb bpbVar2 = (bpb) lgqVar3.get(i5);
                    if ("text_reply".equals(bpbVar2.a) && !TextUtils.isEmpty(bpbVar2.b)) {
                        obj = "text_reply";
                        bpbVar = bpbVar2;
                        lgqVar = lgqVar3;
                        i = i5;
                        i2 = i4;
                        empty = Optional.of(boa.b(bnz.a(bpbVar2.b.toString(), "text_reply"), c, (gax) nznVar.c, 1, epochMilli));
                        z = true;
                    } else {
                        lgqVar = lgqVar3;
                        obj = "text_reply";
                        bpbVar = bpbVar2;
                        i = i5;
                        i2 = i4;
                        RemoteAction remoteAction = bpbVar.c;
                        if (((bvy) nznVar.a.b()).h && remoteAction != null) {
                            bny a4 = boa.a();
                            a4.b = bnz.a(remoteAction.getTitle().toString(), bpbVar.a);
                            a4.c = c;
                            a4.b((gax) nznVar.c);
                            a4.d(epochMilli);
                            z = true;
                            a4.c(1);
                            a4.d = Optional.of(remoteAction.getIcon().setTintBlendMode(BlendMode.DST));
                            Object obj2 = nznVar.b;
                            PendingIntent actionIntent = remoteAction.getActionIntent();
                            int i6 = SmartActionDelegateActivity.a;
                            Context context = (Context) obj2;
                            Optional of = Optional.of(PendingIntent.getActivity(context, i2, new Intent(context, SmartActionDelegateActivity.class).putExtra("realAction", actionIntent), 167772160));
                            if (of != null) {
                                a4.e = of;
                                empty = Optional.of(a4.a());
                            } else {
                                throw new NullPointerException("Null actionOnSelect");
                            }
                        } else {
                            z = true;
                            empty = Optional.empty();
                        }
                    }
                    if (!empty.isEmpty()) {
                        float f = bpbVar.d;
                        float f2 = ((bvy) nznVar.a.b()).f;
                        java.util.Comparator comparator = boh.a;
                        jjy jjyVar = new jjy(null, null);
                        int i7 = (f > f2 ? 1 : (f == f2 ? 0 : -1));
                        if (i7 >= 0) {
                            z2 = z;
                        } else {
                            z2 = false;
                        }
                        jjyVar.f(z2);
                        boa boaVar = (boa) empty.get();
                        if (boaVar.i.isPresent()) {
                            set = new lmy(gbe.CHAT_SMART_ACTION);
                        } else if (boaVar.b.b.equals(obj)) {
                            set = new lmy(gbe.CHAT_SMART_REPLY);
                        } else {
                            set = lmi.a;
                        }
                        jjyVar.g(set);
                        if (i7 < 0) {
                            set2 = new lmy(bog.MODEL_SCORE);
                        } else {
                            set2 = lmi.a;
                        }
                        jjyVar.h(set2);
                        i4 = i2 + 1;
                        jjyVar.d(i2);
                        nqjVar.y((boa) empty.get(), jjyVar.c());
                    } else {
                        i4 = i2;
                    }
                    i5 = i + 1;
                    lgqVar3 = lgqVar;
                }
                bol w = nqjVar.w();
                String sb2 = sb.toString();
                nqj nqjVar2 = new nqj(w);
                nqjVar2.z(Optional.of(sb2));
                return nqjVar2.w();
            }
            return bol.e(":ntc");
        }
        return bol.e(":nconv");
    }

    @Override // defpackage.bon
    public final /* synthetic */ void i() {
    }
}
