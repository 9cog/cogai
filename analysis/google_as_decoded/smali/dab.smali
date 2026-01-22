.class public final synthetic Ldab;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;I)V
    .locals 0

    .line 1
    iput p2, p0, Ldab;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ldab;->a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;

    .line 7
    .line 8
    return-void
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
    .line 26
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
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, Ldab;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Ldah;

    .line 6
    .line 7
    iget-object p0, p0, Ldab;->a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;

    .line 8
    .line 9
    const v0, 0x7f1300bd

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->N(I)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p0, v0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->a(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/android/settingslib/widget/TwoTargetSwitchPreference;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->ai:Lcom/android/settingslib/widget/TwoTargetSwitchPreference;

    .line 23
    .line 24
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->ai:Lcom/android/settingslib/widget/TwoTargetSwitchPreference;

    .line 25
    .line 26
    invoke-interface {p1, v0}, Ldah;->a(Lcom/android/settingslib/widget/TwoTargetSwitchPreference;)V

    .line 27
    .line 28
    .line 29
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->ai:Lcom/android/settingslib/widget/TwoTargetSwitchPreference;

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    invoke-virtual {p1, v0}, Landroidx/preference/Preference;->M(Z)V

    .line 33
    .line 34
    .line 35
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->af:Landroidx/preference/SwitchPreference;

    .line 36
    .line 37
    const/4 p1, 0x0

    .line 38
    invoke-virtual {p0, p1}, Landroidx/preference/Preference;->M(Z)V

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :cond_0
    check-cast p1, Ldau;

    .line 43
    .line 44
    iget-object p0, p0, Ldab;->a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;

    .line 45
    .line 46
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/CaptionsAdditionalSettingsPreferenceFragment;->d:Landroidx/preference/Preference;

    .line 47
    .line 48
    invoke-virtual {p1, p0}, Ldau;->e(Landroidx/preference/Preference;)V

    .line 49
    .line 50
    .line 51
    return-void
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

.method public final synthetic andThen(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
    .locals 1

    .line 1
    iget v0, p0, Ldab;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    return-object p0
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
