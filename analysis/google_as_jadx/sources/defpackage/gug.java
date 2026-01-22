package defpackage;

import com.google.android.apps.miphone.aiai.translate.settings.settingsui.captions.LiveCaptionLanguagePortalActivity;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: gug  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class gug implements Consumer {
    private final /* synthetic */ int a;

    public /* synthetic */ gug(int i) {
        this.a = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    gsf gsfVar = (gsf) obj;
                    lph lphVar = LiveCaptionLanguagePortalActivity.q;
                    return;
                }
                gsf gsfVar2 = (gsf) obj;
                lph lphVar2 = LiveCaptionLanguagePortalActivity.q;
                return;
            }
            gsf gsfVar3 = (gsf) obj;
            lph lphVar3 = LiveCaptionLanguagePortalActivity.q;
            return;
        }
        gsf gsfVar4 = (gsf) obj;
        lph lphVar4 = LiveCaptionLanguagePortalActivity.q;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        int i = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
                return Consumer$CC.$default$andThen(this, consumer);
            }
            return Consumer$CC.$default$andThen(this, consumer);
        }
        return Consumer$CC.$default$andThen(this, consumer);
    }
}
