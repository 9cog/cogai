.class public final synthetic Ldap;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Laed;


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
.method public final a(Landroidx/preference/Preference;)V
    .locals 5

    .line 1
    sget-object p0, Ldar;->a:Llph;

    .line 2
    .line 3
    new-instance p0, Landroid/content/Intent;

    .line 4
    .line 5
    invoke-direct {p0}, Landroid/content/Intent;-><init>()V

    .line 6
    .line 7
    .line 8
    iget-object p1, p1, Landroidx/preference/Preference;->i:Landroid/content/Context;

    .line 9
    .line 10
    const-class v0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/ec/ExpressiveCaptionsSettingsActivity;

    .line 11
    .line 12
    invoke-virtual {p0, p1, v0}, Landroid/content/Intent;->setClass(Landroid/content/Context;Ljava/lang/Class;)Landroid/content/Intent;

    .line 13
    .line 14
    .line 15
    instance-of v0, p1, Landroid/app/Application;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    sget-object v0, Ldar;->a:Llph;

    .line 20
    .line 21
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "attachToPreference"

    .line 26
    .line 27
    const/16 v2, 0x32

    .line 28
    .line 29
    const-string v3, "com/google/android/apps/miphone/aiai/captions/settingsui/settingsfragments/ecimpl/ExpressiveCaptionSettingsAttacherImpl"

    .line 30
    .line 31
    const-string v4, "ExpressiveCaptionSettingsAttacherImpl.java"

    .line 32
    .line 33
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Llpe;

    .line 38
    .line 39
    const-string v1, "Context is an Application"

    .line 40
    .line 41
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    const/high16 v0, 0x10000000

    .line 45
    .line 46
    invoke-virtual {p0, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 47
    .line 48
    .line 49
    :cond_0
    invoke-virtual {p1, p0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 50
    .line 51
    .line 52
    return-void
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
