package defpackage;

import android.app.Notification;
import android.os.Bundle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.text.SpannableString;
import android.text.TextUtils;
import j$.util.DesugarArrays;
import j$.util.Optional;
import j$.util.stream.Collectors;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
/* compiled from: PG */
/* renamed from: eit  reason: default package */
/* loaded from: classes.dex */
public final class eit implements eis {
    private static final lph a = flq.a;
    private final lgq b;
    private final bpq c;
    private lhz d;
    private bpj e;

    public eit(Collection collection, bpq bpqVar) {
        this.b = lgq.j(collection);
        this.c = bpqVar;
        e();
    }

    private static void f(String str, HashMap hashMap, Bundle bundle, boolean z) {
        String string;
        if (z) {
            Object obj = bundle.get(str);
            if (obj instanceof SpannableString) {
                string = obj.toString();
            } else {
                string = bundle.getString(str);
            }
        } else {
            string = bundle.getString(str);
        }
        if (!TextUtils.isEmpty(string)) {
            hashMap.put(str, string);
        }
    }

    @Override // defpackage.eis
    public final void a() {
        lph lphVar = a;
        ((lpe) ((lpe) lphVar.f()).j("com/google/android/apps/miphone/aiai/common/notification/impl/StatusBarNotificationProcessorImpl", "onCreate", 98, "StatusBarNotificationProcessorImpl.java")).s("StatusBarNotificationProcessor created.");
        ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/common/notification/impl/StatusBarNotificationProcessorImpl", "onCreate", 101, "StatusBarNotificationProcessorImpl.java")).t("There are %d NotificationContentProcessors.", this.b.size());
    }

    @Override // defpackage.eis
    public final void b() {
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/common/notification/impl/StatusBarNotificationProcessorImpl", "onDestroy", 106, "StatusBarNotificationProcessorImpl.java")).s("StatusBarNotificationProcessor destroyed.");
    }

    @Override // defpackage.eis
    public final synchronized void c(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap) {
        lgy h;
        if (!this.b.isEmpty()) {
            String packageName = statusBarNotification.getPackageName();
            if (!this.d.contains(packageName)) {
                ((lpe) a.m().j("com/google/android/apps/miphone/aiai/common/notification/impl/StatusBarNotificationProcessorImpl", "onNotificationPosted", 65, "StatusBarNotificationProcessorImpl.java")).v("Discarding notification from irrelevant app (%s).", packageName);
                return;
            }
            Notification notification = statusBarNotification.getNotification();
            if (notification != null && !TextUtils.isEmpty(notification.tickerText)) {
                bpy d = this.c.d(bpx.b(notification.tickerText.toString(), this.e), true);
                if (packageName != null) {
                    statusBarNotification.getPostTime();
                    long j = notification.when;
                    if (((String) Optional.ofNullable(notification.category).orElse("")) != null) {
                        if (notification.tickerText.toString() != null) {
                            if (notification.extras == null) {
                                h = lmh.a;
                            } else {
                                HashMap hashMap = new HashMap();
                                f("android.title", hashMap, notification.extras, false);
                                f("android.text", hashMap, notification.extras, true);
                                f("android.bigText", hashMap, notification.extras, true);
                                f("android.subText", hashMap, notification.extras, false);
                                f("android.summaryText", hashMap, notification.extras, false);
                                f("android.infoText", hashMap, notification.extras, false);
                                CharSequence[] charSequenceArray = notification.extras.getCharSequenceArray("android.textLines");
                                if (charSequenceArray != null && charSequenceArray.length > 0) {
                                    hashMap.put("android.textLines", (String) DesugarArrays.stream(charSequenceArray).collect(Collectors.joining("\n\n")));
                                }
                                h = lgy.h(hashMap);
                            }
                            if (h != null) {
                                if (d.b != null) {
                                    ((lpe) a.m().j("com/google/android/apps/miphone/aiai/common/notification/impl/StatusBarNotificationProcessorImpl", "onNotificationPosted", 88, "StatusBarNotificationProcessorImpl.java")).v("Sending notification from %s to content processors.", packageName);
                                    lgq lgqVar = this.b;
                                    int size = lgqVar.size();
                                    for (int i = 0; i < size; i++) {
                                        eir eirVar = (eir) lgqVar.get(i);
                                        if (eirVar.b().contains(packageName)) {
                                            eirVar.c();
                                        }
                                    }
                                } else {
                                    throw new NullPointerException("Null links");
                                }
                            } else {
                                throw new NullPointerException("Null allText");
                            }
                        } else {
                            throw new NullPointerException("Null text");
                        }
                    } else {
                        throw new NullPointerException("Null category");
                    }
                } else {
                    throw new NullPointerException("Null packageName");
                }
            }
        }
    }

    final synchronized void e() {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        lgq lgqVar = this.b;
        int size = lgqVar.size();
        for (int i = 0; i < size; i++) {
            eir eirVar = (eir) lgqVar.get(i);
            hashSet.addAll(eirVar.b());
            hashSet2.addAll(eirVar.a());
        }
        this.d = lhz.G(hashSet);
        this.e = bpj.b(lhz.G(hashSet2));
    }

    @Override // defpackage.eis
    public final /* synthetic */ void d(StatusBarNotification statusBarNotification, NotificationListenerService.RankingMap rankingMap, int i) {
    }
}
