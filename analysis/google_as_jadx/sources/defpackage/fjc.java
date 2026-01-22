package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.text.style.ClickableSpan;
import android.view.View;
/* compiled from: PG */
/* renamed from: fjc  reason: default package */
/* loaded from: classes.dex */
public final class fjc extends ClickableSpan {
    final /* synthetic */ Context a;

    public fjc(Context context) {
        this.a = context;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        ogo.e(view, "widget");
        Intent intent = new Intent();
        intent.setAction("com.google.android.ambient.intent.action.CONFIGURE_AMBIENT_DATA");
        intent.putExtra("com.google.android.ambient.intent.extra.AMBIENT_SCHEMA_NAME", "AmbientDataSchema:SportsScore");
        intent.setPackage("com.google.android.googlequicksearchbox");
        try {
            this.a.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            ((lpe) fli.a.g()).s("Unable to resolve sports settings");
        } catch (SecurityException unused2) {
            ((lpe) fli.a.g()).s("Unable to open sports settings");
        }
    }
}
