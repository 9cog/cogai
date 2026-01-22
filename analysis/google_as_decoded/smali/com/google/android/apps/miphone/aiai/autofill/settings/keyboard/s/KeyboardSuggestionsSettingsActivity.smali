.class public Lcom/google/android/apps/miphone/aiai/autofill/settings/keyboard/s/KeyboardSuggestionsSettingsActivity;
.super Lbin;
.source "PG"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lbin;-><init>()V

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
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Lbin;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    const p1, 0x7f130246

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p1}, Lbin;->setTitle(I)V

    .line 8
    .line 9
    .line 10
    const p1, 0x7f0d006c

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lni;->setContentView(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lah;->bj()Lbd;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const-string v0, "keyboard_suggestions"

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Lbd;->e(Ljava/lang/String;)Lac;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;

    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    const/4 v2, 0x1

    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    const/4 v3, 0x6

    .line 33
    invoke-static {p1, v2, v1, v3}, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->aG(Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;ILoft;I)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    new-instance p1, Lcaf;

    .line 38
    .line 39
    invoke-direct {p1}, Lcaf;-><init>()V

    .line 40
    .line 41
    .line 42
    sget v3, Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;->ah:I

    .line 43
    .line 44
    const v3, 0x7f160027

    .line 45
    .line 46
    .line 47
    invoke-static {v3, v2, v1, p1}, Ldoz;->k(IILoft;Loft;)Lcom/google/android/apps/miphone/aiai/common/settings/ui/SettingsFragment;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    :goto_0
    invoke-virtual {p0}, Lah;->bj()Lbd;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    new-instance v1, Ld;

    .line 56
    .line 57
    invoke-direct {v1, p0}, Ld;-><init>(Lbd;)V

    .line 58
    .line 59
    .line 60
    const p0, 0x7f0a016a

    .line 61
    .line 62
    .line 63
    invoke-virtual {v1, p0, p1, v0}, Lbp;->s(ILac;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v1}, Lbp;->i()V

    .line 67
    .line 68
    .line 69
    return-void
.end method
