package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class y1 implements Iterable<Intent> {

    /* renamed from: e  reason: collision with root package name */
    private final ArrayList<Intent> f3294e = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    private final Context f3295f;

    /* loaded from: classes.dex */
    public interface a {
        Intent getSupportParentActivityIntent();
    }

    private y1(Context context) {
        this.f3295f = context;
    }

    public static y1 s(Context context) {
        return new y1(context);
    }

    public y1 g(Intent intent) {
        this.f3294e.add(intent);
        return this;
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f3294e.iterator();
    }

    public y1 m(Activity activity) {
        Intent supportParentActivityIntent = activity instanceof a ? ((a) activity).getSupportParentActivityIntent() : null;
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = u.a(activity);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(this.f3295f.getPackageManager());
            }
            o(component);
            g(supportParentActivityIntent);
        }
        return this;
    }

    public y1 o(ComponentName componentName) {
        int size = this.f3294e.size();
        try {
            Context context = this.f3295f;
            while (true) {
                Intent b10 = u.b(context, componentName);
                if (b10 == null) {
                    return this;
                }
                this.f3294e.add(size, b10);
                context = this.f3295f;
                componentName = b10.getComponent();
            }
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e10);
        }
    }

    public void u() {
        v(null);
    }

    public void v(Bundle bundle) {
        if (this.f3294e.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) this.f3294e.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        if (androidx.core.content.a.m(this.f3295f, intentArr, bundle)) {
            return;
        }
        Intent intent = new Intent(intentArr[intentArr.length - 1]);
        intent.addFlags(268435456);
        this.f3295f.startActivity(intent);
    }
}
