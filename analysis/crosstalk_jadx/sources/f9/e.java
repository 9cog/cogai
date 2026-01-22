package f9;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
/* loaded from: classes.dex */
public class e {

    /* renamed from: c  reason: collision with root package name */
    private static final p<g9.f> f8889c = new p<>(k9.o.c(), "ChannelManager", g9.f.class, "NotificationChannelModel");

    /* renamed from: d  reason: collision with root package name */
    private static e f8890d;

    /* renamed from: a  reason: collision with root package name */
    private final k9.o f8891a;

    /* renamed from: b  reason: collision with root package name */
    private final k9.a f8892b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8893a;

        static {
            int[] iArr = new int[me.carda.awesome_notifications.core.enumerators.b.values().length];
            f8893a = iArr;
            try {
                iArr[me.carda.awesome_notifications.core.enumerators.b.Ringtone.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8893a[me.carda.awesome_notifications.core.enumerators.b.Alarm.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8893a[me.carda.awesome_notifications.core.enumerators.b.Notification.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private e(k9.o oVar, k9.a aVar) {
        this.f8891a = oVar;
        this.f8892b = aVar;
    }

    private boolean a(g9.f fVar, NotificationChannel notificationChannel) {
        Integer num;
        Uri sound = notificationChannel.getSound();
        return (Arrays.equals(fVar.f9056s, notificationChannel.getVibrationPattern()) && Objects.equals(fVar.f9061x, notificationChannel.getGroup()) && fVar.f9049l.booleanValue() == notificationChannel.canShowBadge() && ((num = fVar.f9058u) == null || num.intValue() == notificationChannel.getLightColor()) && fVar.G == me.carda.awesome_notifications.core.enumerators.n.values()[notificationChannel.getLockscreenVisibility()] && fVar.f9051n == me.carda.awesome_notifications.core.enumerators.i.values()[notificationChannel.getImportance()] && ((!fVar.f9052o.booleanValue() && sound == null) || sound.getPath().contains(fVar.f9053p))) ? false : true;
    }

    private boolean b(g9.f fVar, NotificationChannel notificationChannel) {
        return (notificationChannel.getName().equals(fVar.f9047j) && notificationChannel.getDescription().equals(fVar.f9048k)) ? false : true;
    }

    public static e h() {
        if (f8890d == null) {
            f8890d = new e(k9.o.c(), k9.a.f());
        }
        return f8890d;
    }

    private void j(Context context, String str, String str2) {
        NotificationManager f10 = f(context);
        f10.deleteNotificationChannel(str);
        if (this.f8891a.e(str2).booleanValue()) {
            return;
        }
        f10.deleteNotificationChannel(str2);
    }

    private void n(Context context, g9.f fVar, g9.f fVar2, Boolean bool) {
        StringBuilder sb;
        String U = fVar2.U(context, false);
        NotificationChannel e10 = e(context, fVar2.f9046i, U);
        if (e10 == null) {
            if (fVar != null) {
                l(context, fVar.f9046i, fVar.f9047j);
            }
            p(context, fVar2, true);
            if (!t8.a.f15586h.booleanValue()) {
                return;
            }
            sb = new StringBuilder();
            sb.append("Notification channel ");
            sb.append(fVar2.f9047j);
            sb.append(" created");
        } else {
            String id = e10.getId();
            if (fVar2.f9046i.equals(id)) {
                if (bool.booleanValue() && a(fVar2, e10)) {
                    j(context, id, null);
                    p(context, fVar2, false);
                    if (!t8.a.f15586h.booleanValue()) {
                        return;
                    }
                    sb = new StringBuilder();
                    sb.append("Notification channel ");
                    sb.append(fVar2.f9047j);
                    sb.append(" updated with forceUpdate");
                } else if (!b(fVar2, e10)) {
                    return;
                } else {
                    p(context, fVar2, true);
                    if (!t8.a.f15586h.booleanValue()) {
                        return;
                    }
                    sb = new StringBuilder();
                    sb.append("Notification channel ");
                    sb.append(fVar2.f9047j);
                    sb.append(" updated");
                }
            } else if (!id.equals(U) && bool.booleanValue()) {
                j(context, id, U);
                p(context, fVar2, false);
                if (!t8.a.f15586h.booleanValue()) {
                    return;
                }
                sb = new StringBuilder();
                sb.append("Notification channel ");
                sb.append(fVar2.f9047j);
                sb.append(" updated with forceUpdate");
            } else if (!b(fVar2, e10)) {
                return;
            } else {
                p(context, fVar2, false);
                if (!t8.a.f15586h.booleanValue()) {
                    return;
                }
                sb = new StringBuilder();
                sb.append("Notification channel ");
                sb.append(fVar2.f9047j);
                sb.append(" updated");
            }
        }
        e9.a.a("ChannelManager", sb.toString());
    }

    private void q(g9.f fVar, NotificationChannel notificationChannel) {
        fVar.f9047j = String.valueOf(notificationChannel.getName());
        fVar.f9048k = notificationChannel.getDescription();
        fVar.f9049l = Boolean.valueOf(notificationChannel.canShowBadge());
        fVar.f9052o = Boolean.valueOf(notificationChannel.getSound() != null);
        fVar.f9057t = Boolean.valueOf(notificationChannel.shouldShowLights());
        fVar.f9055r = Boolean.valueOf(notificationChannel.shouldVibrate());
        fVar.f9051n = me.carda.awesome_notifications.core.enumerators.i.i(notificationChannel.getImportance());
    }

    public void c(Context context) {
        f8889c.a(context);
    }

    public NotificationChannel d(Context context, String str) {
        return e(context, str, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0006, code lost:
        r0 = r6.getNotificationChannel(r7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public NotificationChannel e(Context context, String str, String str2) {
        List<NotificationChannel> notificationChannels;
        NotificationChannel notificationChannel;
        NotificationChannel notificationChannel2;
        NotificationManager f10 = f(context);
        if (str == null || notificationChannel2 == null) {
            notificationChannels = f10.getNotificationChannels();
            for (NotificationChannel notificationChannel3 : notificationChannels) {
                String id = notificationChannel3.getId();
                if (id.startsWith(str + "_")) {
                    return notificationChannel3;
                }
            }
            if (str2 == null) {
                return null;
            }
            notificationChannel = f10.getNotificationChannel(str2);
            return notificationChannel;
        }
        return notificationChannel2;
    }

    public NotificationManager f(Context context) {
        return (NotificationManager) context.getSystemService("notification");
    }

    public g9.f g(Context context, String str) {
        if (this.f8891a.e(str).booleanValue()) {
            if (t8.a.f15586h.booleanValue()) {
                e9.a.e("ChannelManager", "'" + str + "' cannot be empty or null");
            }
            return null;
        }
        g9.f c10 = f8889c.c(context, "channels", str);
        if (c10 == null) {
            if (t8.a.f15586h.booleanValue()) {
                e9.a.e("ChannelManager", "Channel model '" + str + "' was not found");
            }
            return null;
        }
        c10.W(context);
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel d10 = d(context, str);
            if (d10 == null) {
                if (t8.a.f15586h.booleanValue()) {
                    e9.a.e("ChannelManager", "Android native channel '" + str + "' was not found");
                }
                return null;
            }
            if (d10.getImportance() == 0 && t8.a.f15586h.booleanValue()) {
                e9.a.e("ChannelManager", "Android native channel '" + str + "' is disabled");
            }
            q(c10, d10);
        }
        return c10;
    }

    public boolean i(Context context, String str) {
        if (this.f8891a.e(str).booleanValue()) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 26) {
            g9.f g10 = g(context, str);
            return g10 != null && g10.V();
        }
        NotificationChannel d10 = d(context, str);
        if (d10 != null) {
            return d10.getImportance() != 0;
        }
        NotificationChannel e10 = e(context, null, g(context, str).U(context, false));
        return (e10 == null || e10.getImportance() == 0) ? false : true;
    }

    public Boolean k(Context context, String str) {
        g9.f g10 = g(context, str);
        if (Build.VERSION.SDK_INT >= 26) {
            j(context, str, g10 != null ? g10.U(context, false) : null);
        }
        return f8889c.f(context, "channels", str);
    }

    public void l(Context context, String str, String str2) {
        List<NotificationChannel> notificationChannels;
        NotificationManager f10 = f(context);
        notificationChannels = f10.getNotificationChannels();
        for (NotificationChannel notificationChannel : notificationChannels) {
            String id = notificationChannel.getId();
            if (!id.equals(str) && id.length() == 32 && notificationChannel.getName().equals(str2)) {
                f10.deleteNotificationChannel(id);
            }
        }
    }

    public Uri m(Context context, me.carda.awesome_notifications.core.enumerators.b bVar, String str) {
        if (this.f8891a.e(str).booleanValue()) {
            int i10 = a.f8893a[bVar.ordinal()];
            int i11 = 2;
            if (i10 == 1) {
                i11 = 1;
            } else if (i10 == 2) {
                i11 = 4;
            }
            return RingtoneManager.getDefaultUri(i11);
        }
        int e10 = this.f8892b.e(context, str);
        if (e10 > 0) {
            return Uri.parse("android.resource://" + t8.a.K(context) + "/" + e10);
        }
        return null;
    }

    public e o(Context context, g9.f fVar, Boolean bool, Boolean bool2) {
        fVar.W(context);
        fVar.Q(context);
        g9.f g10 = g(context, fVar.f9046i);
        if (!bool.booleanValue() || g10 == null || g10.equals(fVar)) {
            if (Build.VERSION.SDK_INT >= 26) {
                p<g9.f> pVar = f8889c;
                pVar.h(context, "channels", fVar.f9046i, fVar);
                pVar.a(context);
                n(context, g10, fVar, bool2);
            } else if (g10 != null && g10.equals(fVar)) {
                return this;
            } else {
                p<g9.f> pVar2 = f8889c;
                pVar2.h(context, "channels", fVar.f9046i, fVar);
                pVar2.a(context);
                if (t8.a.f15586h.booleanValue()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Notification channel ");
                    sb.append(fVar.f9047j);
                    sb.append(g10 == null ? " created" : " updated");
                    e9.a.a("ChannelManager", sb.toString());
                }
            }
            return this;
        }
        return this;
    }

    public void p(Context context, g9.f fVar, boolean z9) {
        g9.e eVar;
        Integer num;
        NotificationManager f10 = f(context);
        NotificationChannel notificationChannel = new NotificationChannel(z9 ? fVar.f9046i : fVar.U(context, false), fVar.f9047j, fVar.f9051n.ordinal());
        notificationChannel.setDescription(fVar.f9048k);
        if (this.f8891a.e(fVar.f9050m).booleanValue()) {
            eVar = null;
        } else {
            eVar = d.a(context, fVar.f9050m);
            if (eVar != null) {
                notificationChannel.setGroup(fVar.f9050m);
            } else {
                b9.b.e().h("ChannelManager", "INVALID_ARGUMENTS", "Channel group " + fVar.f9050m + " does not exist.", "arguments.invalid.channelGroup." + fVar.f9050m);
            }
        }
        if (eVar != null) {
            notificationChannel.setGroup(fVar.f9050m);
        }
        if (fVar.f9052o.booleanValue()) {
            notificationChannel.setSound(m(context, fVar.f9054q, fVar.f9053p), new AudioAttributes.Builder().setContentType(4).setUsage(5).build());
        } else {
            notificationChannel.setSound(null, null);
        }
        notificationChannel.enableVibration(k9.c.a().b(fVar.f9055r));
        long[] jArr = fVar.f9056s;
        if (jArr != null && jArr.length > 0) {
            notificationChannel.setVibrationPattern(jArr);
        }
        boolean b10 = k9.c.a().b(fVar.f9057t);
        notificationChannel.enableLights(b10);
        if (b10 && (num = fVar.f9058u) != null) {
            notificationChannel.setLightColor(num.intValue());
        }
        if (fVar.F.booleanValue()) {
            notificationChannel.setBypassDnd(true);
        }
        notificationChannel.setShowBadge(k9.c.a().b(fVar.f9049l));
        f10.createNotificationChannel(notificationChannel);
    }
}
