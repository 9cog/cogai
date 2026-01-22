package androidx.core.app;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.graphics.drawable.Icon;
import androidx.core.graphics.drawable.IconCompat;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class RemoteActionCompat implements alj {
    public IconCompat a;
    public CharSequence b;
    public CharSequence c;
    public PendingIntent d;
    public boolean e;
    public boolean f;

    public RemoteActionCompat() {
    }

    public static RemoteActionCompat b(RemoteAction remoteAction) {
        IconCompat f;
        wl.s(remoteAction);
        Icon icon = remoteAction.getIcon();
        wl.s(icon);
        int F = ta.F(icon);
        if (F != 2) {
            if (F != 4) {
                if (F != 6) {
                    f = new IconCompat(-1);
                    f.c = icon;
                } else {
                    f = IconCompat.c(ta.G(icon));
                }
            } else {
                f = IconCompat.d(ta.G(icon));
            }
        } else {
            f = IconCompat.f(null, ta.H(icon), ta.E(icon));
        }
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat(f, remoteAction.getTitle(), remoteAction.getContentDescription(), remoteAction.getActionIntent());
        remoteActionCompat.e = remoteAction.isEnabled();
        remoteActionCompat.f = remoteAction.shouldShowIcon();
        return remoteActionCompat;
    }

    public final RemoteAction a() {
        RemoteAction remoteAction = new RemoteAction(this.a.b(), this.b, this.c, this.d);
        remoteAction.setEnabled(this.e);
        remoteAction.setShouldShowIcon(this.f);
        return remoteAction;
    }

    public RemoteActionCompat(IconCompat iconCompat, CharSequence charSequence, CharSequence charSequence2, PendingIntent pendingIntent) {
        this.a = iconCompat;
        wl.s(charSequence);
        this.b = charSequence;
        wl.s(charSequence2);
        this.c = charSequence2;
        wl.s(pendingIntent);
        this.d = pendingIntent;
        this.e = true;
        this.f = true;
    }
}
