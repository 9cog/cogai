package androidx.window.embedding;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import androidx.window.core.ExperimentalWindowApi;
import h8.n;
import h8.o;
import kotlin.jvm.internal.k;
@ExperimentalWindowApi
/* loaded from: classes.dex */
public final class MatcherUtils {
    public static final MatcherUtils INSTANCE = new MatcherUtils();
    public static final boolean sDebugMatchers = false;
    public static final String sMatchersTag = "SplitRuleResolution";

    private MatcherUtils() {
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean wildcardMatch(String str, String str2) {
        boolean s9;
        int B;
        int G;
        boolean z9;
        boolean p10;
        boolean i10;
        s9 = o.s(str2, "*", false, 2, null);
        if (!s9) {
            return false;
        }
        if (k.a(str2, "*")) {
            return true;
        }
        B = o.B(str2, "*", 0, false, 6, null);
        G = o.G(str2, "*", 0, false, 6, null);
        if (B == G) {
            i10 = n.i(str2, "*", false, 2, null);
            if (i10) {
                z9 = true;
                if (z9) {
                    throw new IllegalArgumentException("Name pattern with a wildcard must only contain a single wildcard in the end".toString());
                }
                String substring = str2.substring(0, str2.length() - 1);
                k.d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                p10 = n.p(str, substring, false, 2, null);
                return p10;
            }
        }
        z9 = false;
        if (z9) {
        }
    }

    public final boolean areActivityOrIntentComponentsMatching$window_release(Activity activity, ComponentName ruleComponent) {
        ComponentName component;
        k.e(activity, "activity");
        k.e(ruleComponent, "ruleComponent");
        if (areComponentsMatching$window_release(activity.getComponentName(), ruleComponent)) {
            return true;
        }
        Intent intent = activity.getIntent();
        if (intent == null || (component = intent.getComponent()) == null) {
            return false;
        }
        return INSTANCE.areComponentsMatching$window_release(component, ruleComponent);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008a A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean areComponentsMatching$window_release(ComponentName componentName, ComponentName ruleComponent) {
        boolean s9;
        boolean z9;
        boolean z10;
        k.e(ruleComponent, "ruleComponent");
        if (componentName == null) {
            return k.a(ruleComponent.getPackageName(), "*") && k.a(ruleComponent.getClassName(), "*");
        }
        String componentName2 = componentName.toString();
        k.d(componentName2, "activityComponent.toString()");
        s9 = o.s(componentName2, "*", false, 2, null);
        if (!(!s9)) {
            throw new IllegalArgumentException("Wildcard can only be part of the rule.".toString());
        }
        if (!k.a(componentName.getPackageName(), ruleComponent.getPackageName())) {
            String packageName = componentName.getPackageName();
            k.d(packageName, "activityComponent.packageName");
            String packageName2 = ruleComponent.getPackageName();
            k.d(packageName2, "ruleComponent.packageName");
            if (!wildcardMatch(packageName, packageName2)) {
                z9 = false;
                if (!k.a(componentName.getClassName(), ruleComponent.getClassName())) {
                    String className = componentName.getClassName();
                    k.d(className, "activityComponent.className");
                    String className2 = ruleComponent.getClassName();
                    k.d(className2, "ruleComponent.className");
                    if (!wildcardMatch(className, className2)) {
                        z10 = false;
                        return !z9 && z10;
                    }
                }
                z10 = true;
                if (z9) {
                }
            }
        }
        z9 = true;
        if (!k.a(componentName.getClassName(), ruleComponent.getClassName())) {
        }
        z10 = true;
        if (z9) {
        }
    }
}
