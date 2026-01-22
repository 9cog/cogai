.class public final synthetic Lcaf;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Loft;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
    .line 6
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
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;

    .line 2
    .line 3
    const p0, 0x7f130355

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p0}, Lac;->N(I)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-virtual {p1, p0}, Laen;->a(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Lcom/android/settingslib/widget/MainSwitchPreference;

    .line 15
    .line 16
    const v0, 0x7f130356

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v0}, Lac;->N(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p1, v0}, Laen;->a(Ljava/lang/CharSequence;)Landroidx/preference/Preference;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Landroidx/preference/SwitchPreference;

    .line 28
    .line 29
    if-eqz p0, :cond_1

    .line 30
    .line 31
    if-nez p1, :cond_0

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-boolean v0, p0, Landroidx/preference/TwoStatePreference;->a:Z

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroidx/preference/Preference;->M(Z)V

    .line 37
    .line 38
    .line 39
    new-instance v0, Lcae;

    .line 40
    .line 41
    invoke-direct {v0, p1}, Lcae;-><init>(Landroidx/preference/SwitchPreference;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v0}, Lcom/android/settingslib/widget/MainSwitchPreference;->ae(Lbjc;)V

    .line 45
    .line 46
    .line 47
    sget-object p0, Locn;->a:Locn;

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    :goto_0
    sget-object p0, Locn;->a:Locn;

    .line 51
    .line 52
    :goto_1
    return-object p0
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
