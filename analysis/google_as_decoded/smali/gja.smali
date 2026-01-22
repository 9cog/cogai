.class public final Lgja;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lefv;


# instance fields
.field private final a:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgja;->a:Landroid/content/Context;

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
.method public final a(Lefu;)V
    .locals 4

    .line 1
    sget-object p1, Lfmb;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Llpe;

    .line 8
    .line 9
    const-string v0, "onLocaleChanged"

    .line 10
    .line 11
    const/16 v1, 0x8e

    .line 12
    .line 13
    const-string v2, "com/google/android/apps/miphone/aiai/speech/languagepacks/LanguagePackMddTaskScheduler$LanguagePackLocaleChangeListener"

    .line 14
    .line 15
    const-string v3, "LanguagePackMddTaskScheduler.java"

    .line 16
    .line 17
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Llpe;

    .line 22
    .line 23
    const-string v0, "Triggering LanguagePackMaintenance in AiAi due to system locale change"

    .line 24
    .line 25
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lgja;->a:Landroid/content/Context;

    .line 29
    .line 30
    invoke-static {p0}, Laaw;->c(Landroid/content/Context;)Laqi;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    sget-object p1, Lapg;->d:Lapg;

    .line 35
    .line 36
    const-class v0, Lcom/google/android/libraries/speech/modeldownload/languagepacks/backgroundtask/workmanager/LanguagePackAutoUpdateWorker;

    .line 37
    .line 38
    invoke-static {v0}, Lnzn;->ac(Ljava/lang/Class;)Lnzn;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const-string v1, "existingWorkPolicy"

    .line 43
    .line 44
    invoke-static {p1, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-static {v0}, Lobr;->N(Ljava/lang/Object;)Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    new-instance v1, Larv;

    .line 52
    .line 53
    check-cast p0, Lask;

    .line 54
    .line 55
    const-string v2, "com.google.android.libraries.speech.modeldownload.languagepacks.backgroundtask.workmanager.LanguagePackAutoUpdateWorker_Locale"

    .line 56
    .line 57
    invoke-direct {v1, p0, v2, p1, v0}, Larv;-><init>(Lask;Ljava/lang/String;Lapg;Ljava/util/List;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v1}, Larv;->h()Lapz;

    .line 61
    .line 62
    .line 63
    return-void
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final synthetic b()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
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
