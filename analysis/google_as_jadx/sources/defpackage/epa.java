package defpackage;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: epa  reason: default package */
/* loaded from: classes.dex */
public final class epa {
    private Object a;
    private Object b;

    public epa() {
        this.a = "";
        this.b = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.CharSequence, java.lang.Object] */
    public final synchronized Notification a(Context context) {
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        if (notificationManager.getNotificationChannel("aiai_superpacks_channel_id") == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("aiai_superpacks_channel_id", context.getString(R.string.superpacks_download_notification), 2));
        }
        return new Notification.Builder(context, "aiai_superpacks_channel_id").setContentTitle(this.a).setContentText(this.b).setSmallIcon(17301633).setProgress(0, 100, true).build();
    }

    public final synchronized void b(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final cah c() {
        if (this.b != null && this.a != null) {
            return new cag((bol) this.b, (bol) this.a);
        }
        StringBuilder sb = new StringBuilder();
        if (this.b == null) {
            sb.append(" fromCandidateProviders");
        }
        if (this.a == null) {
            sb.append(" fromFinalRanker");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    public final void d(bol bolVar) {
        if (bolVar != null) {
            this.b = bolVar;
            return;
        }
        throw new NullPointerException("Null fromCandidateProviders");
    }

    public final void e(bol bolVar) {
        if (bolVar != null) {
            this.a = bolVar;
            return;
        }
        throw new NullPointerException("Null fromFinalRanker");
    }

    public epa(byte[] bArr) {
    }
}
