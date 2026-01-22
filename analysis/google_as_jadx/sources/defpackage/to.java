package defpackage;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
/* compiled from: PG */
/* renamed from: to  reason: default package */
/* loaded from: classes.dex */
public final class to {
    public final Context a;
    CharSequence e;
    CharSequence f;
    public PendingIntent g;
    public int h;
    tp i;
    int j;
    int k;
    boolean l;
    public String n;
    Bundle o;
    public String p;
    public final Notification q;
    @Deprecated
    public final ArrayList r;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    final ArrayList d = new ArrayList();
    public boolean m = false;

    public to(Context context, String str) {
        Notification notification = new Notification();
        this.q = notification;
        this.a = context;
        this.p = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.h = 0;
        this.r = new ArrayList();
    }

    public static CharSequence c(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        if (charSequence.length() > 5120) {
            return charSequence.subSequence(0, 5120);
        }
        return charSequence;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.CharSequence[], java.lang.CharSequence, android.net.Uri, java.lang.String, long[]] */
    public final Notification a() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Bundle bundle;
        int i;
        Icon icon;
        new ArrayList();
        Bundle bundle2 = new Bundle();
        Notification.Builder builder = new Notification.Builder(this.a, this.p);
        Notification notification = this.q;
        ?? r6 = 0;
        Bundle[] bundleArr = null;
        Notification.Builder lights = builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS);
        if ((notification.flags & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        Notification.Builder ongoing = lights.setOngoing(z);
        if ((notification.flags & 8) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Notification.Builder onlyAlertOnce = ongoing.setOnlyAlertOnce(z2);
        if ((notification.flags & 16) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        Notification.Builder deleteIntent = onlyAlertOnce.setAutoCancel(z3).setDefaults(notification.defaults).setContentTitle(this.e).setContentText(this.f).setContentInfo(null).setContentIntent(this.g).setDeleteIntent(notification.deleteIntent);
        if ((notification.flags & 128) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        deleteIntent.setFullScreenIntent(null, z4).setNumber(0).setProgress(this.j, this.k, this.l);
        builder.setLargeIcon((Icon) null);
        builder.setSubText(null).setUsesChronometer(false).setPriority(this.h);
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            tm tmVar = (tm) arrayList.get(i2);
            IconCompat a = tmVar.a();
            if (a != null) {
                icon = a.b();
            } else {
                icon = null;
            }
            Notification.Action.Builder builder2 = new Notification.Action.Builder(icon, tmVar.e, tmVar.f);
            ta[] taVarArr = tmVar.g;
            if (taVarArr != null) {
                int length = taVarArr.length;
                RemoteInput[] remoteInputArr = new RemoteInput[length];
                if (length <= 0) {
                    for (int i3 = 0; i3 < length; i3++) {
                        builder2.addRemoteInput(remoteInputArr[i3]);
                    }
                } else {
                    ta taVar = taVarArr[0];
                    throw null;
                }
            }
            Bundle bundle3 = new Bundle(tmVar.a);
            boolean z5 = tmVar.b;
            bundle3.putBoolean("android.support.allowGeneratedReplies", true);
            boolean z6 = tmVar.b;
            builder2.setAllowGeneratedReplies(true);
            bundle3.putInt("android.support.action.semanticAction", 0);
            builder2.setSemanticAction(0);
            builder2.setContextual(false);
            builder2.setAuthenticationRequired(false);
            bundle3.putBoolean("android.support.action.showsUserInterface", tmVar.c);
            builder2.addExtras(bundle3);
            builder.addAction(builder2.build());
        }
        Bundle bundle4 = this.o;
        if (bundle4 != null) {
            bundle2.putAll(bundle4);
        }
        builder.setShowWhen(true);
        builder.setLocalOnly(this.m);
        builder.setGroup(null);
        builder.setSortKey(null);
        builder.setGroupSummary(false);
        builder.setCategory(this.n);
        builder.setColor(0);
        builder.setVisibility(0);
        builder.setPublicVersion(null);
        builder.setSound(notification.sound, notification.audioAttributes);
        ArrayList<String> arrayList2 = this.r;
        if (!arrayList2.isEmpty()) {
            for (String str : arrayList2) {
                builder.addPerson(str);
            }
        }
        if (this.d.size() > 0) {
            Bundle bundle5 = b().getBundle("android.car.EXTENSIONS");
            if (bundle5 == null) {
                bundle5 = new Bundle();
            }
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i4 = 0;
            while (i4 < this.d.size()) {
                ArrayList arrayList3 = this.d;
                String num = Integer.toString(i4);
                tm tmVar2 = (tm) arrayList3.get(i4);
                Bundle bundle8 = new Bundle();
                IconCompat a2 = tmVar2.a();
                if (a2 != null) {
                    i = a2.a();
                } else {
                    i = 0;
                }
                bundle8.putInt("icon", i);
                bundle8.putCharSequence("title", tmVar2.e);
                bundle8.putParcelable("actionIntent", tmVar2.f);
                Bundle bundle9 = new Bundle(tmVar2.a);
                boolean z7 = tmVar2.b;
                bundle9.putBoolean("android.support.allowGeneratedReplies", true);
                bundle8.putBundle("extras", bundle9);
                ta[] taVarArr2 = tmVar2.g;
                if (taVarArr2 != null) {
                    int length2 = taVarArr2.length;
                    bundleArr = new Bundle[length2];
                    if (length2 > 0) {
                        ta taVar2 = taVarArr2[0];
                        new Bundle();
                        throw null;
                    }
                }
                bundle8.putParcelableArray("remoteInputs", bundleArr);
                bundle8.putBoolean("showsUserInterface", tmVar2.c);
                bundle8.putInt("semanticAction", 0);
                bundle7.putBundle(num, bundle8);
                i4++;
                bundleArr = null;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            b().putBundle("android.car.EXTENSIONS", bundle5);
            bundle2.putBundle("android.car.EXTENSIONS", bundle6);
            r6 = bundleArr;
        }
        builder.setExtras(this.o);
        builder.setRemoteInputHistory(r6);
        builder.setBadgeIconType(0);
        builder.setSettingsText(r6);
        builder.setShortcutId(r6);
        builder.setTimeoutAfter(0L);
        builder.setGroupAlertBehavior(0);
        if (!TextUtils.isEmpty(this.p)) {
            builder.setSound(r6).setDefaults(0).setLights(0, 0, 0).setVibrate(r6);
        }
        ArrayList arrayList4 = this.c;
        int size2 = arrayList4.size();
        for (int i5 = 0; i5 < size2; i5++) {
            builder.addPerson(a.k((tv) arrayList4.get(i5)));
        }
        builder.setAllowSystemGeneratedContextualActions(true);
        builder.setBubbleMetadata(null);
        tp tpVar = this.i;
        if (tpVar != null) {
            new Notification.BigTextStyle(builder).setBigContentTitle(null).bigText(((tn) tpVar).a);
        }
        Notification build = builder.build();
        if (tpVar != null && (bundle = build.extras) != null) {
            bundle.putString("android.support.v4.app.extra.COMPAT_TEMPLATE", "androidx.core.app.NotificationCompat$BigTextStyle");
        }
        return build;
    }

    public final Bundle b() {
        if (this.o == null) {
            this.o = new Bundle();
        }
        return this.o;
    }

    public final void d(int i, boolean z) {
        Notification notification = this.q;
        if (z) {
            notification.flags = i | notification.flags;
        } else {
            notification.flags = (~i) & notification.flags;
        }
    }

    public final void e(CharSequence charSequence) {
        this.f = c(charSequence);
    }

    public final void f(CharSequence charSequence) {
        this.e = c(charSequence);
    }

    public final void g(boolean z) {
        d(2, z);
    }

    public final void h(int i, int i2, boolean z) {
        this.j = i;
        this.k = i2;
        this.l = z;
    }

    public final void i(int i) {
        this.q.icon = i;
    }

    public final void j(tp tpVar) {
        if (this.i != tpVar) {
            this.i = tpVar;
            if (tpVar != null && tpVar.b != this) {
                tpVar.b = this;
                to toVar = tpVar.b;
                if (toVar != null) {
                    toVar.j(tpVar);
                }
            }
        }
    }
}
