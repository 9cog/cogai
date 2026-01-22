.class public final Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/SettingsActivity;
.super Lglf;
.source "PG"


# instance fields
.field private final q:Llph;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lglf;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lfmb;->a:Llph;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/SettingsActivity;->q:Llph;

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
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Lglf;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/SettingsActivity;->q:Llph;

    .line 5
    .line 6
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Llpe;

    .line 11
    .line 12
    const-string v0, "onCreate"

    .line 13
    .line 14
    const/16 v1, 0x39

    .line 15
    .line 16
    const-string v2, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/SettingsActivity"

    .line 17
    .line 18
    const-string v3, "SettingsActivity.java"

    .line 19
    .line 20
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Llpe;

    .line 25
    .line 26
    const-string v0, "#onCreate SettingsActivity"

    .line 27
    .line 28
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const p1, 0x7f0d0020

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lni;->setContentView(I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Lah;->bj()Lbd;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    new-instance p1, Ld;

    .line 42
    .line 43
    invoke-direct {p1, p0}, Ld;-><init>(Lbd;)V

    .line 44
    .line 45
    .line 46
    new-instance p0, Lglm;

    .line 47
    .line 48
    invoke-direct {p0}, Lglm;-><init>()V

    .line 49
    .line 50
    .line 51
    const v0, 0x7f0a01bf

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v0, p0}, Lbp;->u(ILac;)V

    .line 55
    .line 56
    .line 57
    const-string p0, "LanguagePackSettings"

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

.method public final onOptionsItemSelected(Landroid/view/MenuItem;)Z
    .locals 3

    .line 1
    invoke-interface {p1}, Landroid/view/MenuItem;->getItemId()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const v1, 0x102002c

    .line 6
    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    if-ne v0, v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/SettingsActivity;->finish()V

    .line 12
    .line 13
    .line 14
    return v2

    .line 15
    :cond_0
    invoke-virtual {p0, p1}, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/SettingsActivity;->onOptionsItemSelected(Landroid/view/MenuItem;)Z

    .line 16
    .line 17
    .line 18
    return v2
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
