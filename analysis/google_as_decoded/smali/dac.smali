.class public final synthetic Ldac;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Laed;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldac;->a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;

    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final a(Landroidx/preference/Preference;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    .line 2
    .line 3
    const-string v1, "android.settings.CAPTIONING_SETTINGS"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p1, Landroidx/preference/Preference;->i:Landroid/content/Context;

    .line 9
    .line 10
    invoke-virtual {v1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Ldac;->a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;

    .line 14
    .line 15
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->aq:Lcnt;

    .line 16
    .line 17
    iget-object v0, p1, Landroidx/preference/Preference;->q:Ljava/lang/String;

    .line 18
    .line 19
    invoke-static {p1}, Ldor;->u(Landroidx/preference/Preference;)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    invoke-interface {p0, v0, p1}, Lcnt;->w(Ljava/lang/String;I)V

    .line 24
    .line 25
    .line 26
    return-void
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
