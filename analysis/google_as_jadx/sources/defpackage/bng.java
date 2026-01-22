package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* renamed from: bng  reason: default package */
/* loaded from: classes.dex */
public final class bng {
    public static final /* synthetic */ int a = 0;
    private static final List b;
    private static final List c;

    static {
        List P = obr.P("com.google.android.apps.maps", "com.google.android.dialer", "com.android.chrome", "com.google.android.gm", "com.google.android.youtube", "com.google.android.googlequicksearchbox", "com.google.android.contacts", "com.google.android.apps.messaging", "com.waze", "com.google.android.apps.googlevoice", "com.google.android.calendar", "com.spotify.music", "com.ubercab", "com.whatsapp", "com.google.android.music", "org.mozilla.firefox", "com.twitter.android", "com.discord", "com.microsoft.office.outlook", "me.lyft.android", "com.yelp.android", "com.zillow.android.zillowmap", "com.textra", "com.paypal.android.p2pmobile", "com.facebook.orca", "com.skype.raider");
        b = P;
        List P2 = obr.P("com.google.android.apps.photos", "com.google.android.apps.maps", "com.google.android.gm", "com.google.android.deskclock", "com.android.settings", "com.whatsapp", "com.facebook.katana", "com.facebook.orca", "com.google.android.youtube", "com.yodo1.crossyroad", "com.spotify.music", "com.android.chrome", "com.instagram.android", "com.skype.raider", "com.snapchat.android", "com.viber.voip", "com.twitter.android", "com.android.phone", "com.google.android.music", "com.google.android.calendar", "com.google.android.apps.genie.geniewidget", "com.netflix.mediaclient", "bbc.iplayer.android", "com.google.android.videos", "com.amazon.mShop.android.shopping", "com.microsoft.office.word", "com.google.android.apps.docs", "com.google.android.keep", "com.google.android.apps.plus", "com.google.android.talk", "com.pandora.android", "com.sdu.didi.psnger", "com.amazon.mp3", "com.ubercab", "com.olacabs.customer");
        c = P2;
        ogo.e(P, "<this>");
        ogo.e(P2, "other");
        Set aw = obr.aw(P);
        obr.aA(aw, P2);
        List ak = obr.ak(aw);
        int i = bkr.a;
        ogo.e(ak, "itemList");
        List ak2 = obr.ak(ak);
        ArrayList arrayList = new ArrayList(obr.aC(ak2));
        int i2 = 0;
        for (Object obj : ak2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                obr.T();
            }
            arrayList.add(new ocb(obj, Integer.valueOf(i2)));
            i2 = i3;
        }
        ogo.d(lgy.h(obr.F(arrayList)), "copyOf(...)");
    }
}
