.class public final synthetic Lglk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Laed;


# instance fields
.field public final synthetic a:Lglm;


# direct methods
.method public synthetic constructor <init>(Lglm;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lglk;->a:Lglm;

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
    .locals 4

    .line 1
    iget-object p0, p0, Lglk;->a:Lglm;

    .line 2
    .line 3
    iget-object p1, p0, Lglm;->c:Llph;

    .line 4
    .line 5
    invoke-virtual {p1}, Llns;->b()Lloq;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Llpe;

    .line 10
    .line 11
    const-string v0, "onCreatePreferences"

    .line 12
    .line 13
    const/16 v1, 0x68

    .line 14
    .line 15
    const-string v2, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/SettingsFragment"

    .line 16
    .line 17
    const-string v3, "SettingsFragment.java"

    .line 18
    .line 19
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Llpe;

    .line 24
    .line 25
    const-string v0, "\'Add a language\' preference clicked"

    .line 26
    .line 27
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Lglm;->F()Lbd;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    new-instance p1, Ld;

    .line 35
    .line 36
    invoke-direct {p1, p0}, Ld;-><init>(Lbd;)V

    .line 37
    .line 38
    .line 39
    new-instance p0, Lgkx;

    .line 40
    .line 41
    invoke-direct {p0}, Lgkx;-><init>()V

    .line 42
    .line 43
    .line 44
    const v0, 0x7f0a01bf

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v0, p0}, Lbp;->u(ILac;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1}, Lbp;->t()V

    .line 51
    .line 52
    .line 53
    const/16 p0, 0x1003

    .line 54
    .line 55
    iput p0, p1, Lbp;->i:I

    .line 56
    .line 57
    const-string p0, "Add a language"

    .line 58
    .line 59
    invoke-virtual {p1, p0}, Lbp;->q(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1}, Lbp;->i()V

    .line 63
    .line 64
    .line 65
    return-void
    .line 66
    .line 67
    .line 68
    .line 69
.end method
