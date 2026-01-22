.class public final Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;
.super Landroidx/preference/DialogPreference;
.source "PG"


# static fields
.field private static final g:Llph;


# instance fields
.field public final f:Lgly;

.field private final h:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "DownloadedLPDialogPref"

    .line 2
    .line 3
    invoke-static {v0}, Llph;->o(Ljava/lang/String;)Llph;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;->g:Llph;

    .line 8
    .line 9
    return-void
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

.method public constructor <init>(Landroid/content/Context;Lgly;)V
    .locals 5

    .line 1
    invoke-direct {p0, p1}, Landroidx/preference/DialogPreference;-><init>(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;->g:Llph;

    .line 5
    .line 6
    invoke-virtual {v0}, Llns;->b()Lloq;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Llpe;

    .line 11
    .line 12
    const-string v1, "<init>"

    .line 13
    .line 14
    const/16 v2, 0x18

    .line 15
    .line 16
    const-string v3, "com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference"

    .line 17
    .line 18
    const-string v4, "DownloadedLanguageDialogPreference.java"

    .line 19
    .line 20
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Llpe;

    .line 25
    .line 26
    const-string v1, "DownloadedLanguageDialogPreference constructor"

    .line 27
    .line 28
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    iput-object p2, p0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;->f:Lgly;

    .line 32
    .line 33
    iput-object p1, p0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;->h:Landroid/content/Context;

    .line 34
    .line 35
    return-void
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
.method public final a(Lafc;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroidx/preference/DialogPreference;->a(Lafc;)V

    .line 2
    .line 3
    .line 4
    const v0, 0x1020006

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lafc;->C(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Landroid/widget/ImageView;

    .line 12
    .line 13
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;->h:Landroid/content/Context;

    .line 14
    .line 15
    invoke-static {p0, p1}, Lgkb;->l(Landroid/content/Context;Landroid/widget/ImageView;)V

    .line 16
    .line 17
    .line 18
    return-void
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method protected final i(Ljava/lang/Object;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/preference/Preference;->Y()V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/DownloadedLanguageDialogPreference;->f:Lgly;

    .line 5
    .line 6
    iget-object v0, p1, Lgly;->b:Lgkk;

    .line 7
    .line 8
    iget-boolean v0, v0, Lgkk;->g:Z

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    iget-object p1, p1, Lgly;->c:Lj$/util/Optional;

    .line 13
    .line 14
    invoke-virtual {p1}, Lj$/util/Optional;->isEmpty()Z

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    invoke-virtual {p0, p1}, Landroidx/preference/Preference;->F(Z)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
    .line 25
.end method
