package j3;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import com.google.errorprone.annotations.ResultIgnorabilityUnspecified;
/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    protected final Context f10925a;

    public c(Context context) {
        this.f10925a = context;
    }

    @ResultIgnorabilityUnspecified
    public ApplicationInfo a(String str, int i10) {
        return this.f10925a.getPackageManager().getApplicationInfo(str, i10);
    }

    public CharSequence b(String str) {
        Context context = this.f10925a;
        return context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str, 0));
    }

    @ResultIgnorabilityUnspecified
    public PackageInfo c(String str, int i10) {
        return this.f10925a.getPackageManager().getPackageInfo(str, i10);
    }
}
