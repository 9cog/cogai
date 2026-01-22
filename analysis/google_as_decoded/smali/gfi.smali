.class final Lgfi;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Loc;


# instance fields
.field final synthetic a:Lgfj;


# direct methods
.method public constructor <init>(Lgfj;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lgfi;->a:Lgfj;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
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
.method public final a()V
    .locals 2

    .line 1
    iget-object p0, p0, Lgfi;->a:Lgfj;

    .line 2
    .line 3
    iget-boolean v0, p0, Lgfj;->p:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lgfj;->p:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lgfj;->bh()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    check-cast p0, Lcom/google/android/apps/miphone/aiai/settings/ui/quicksettings/QuickSettingsTileDispatchActivity;

    .line 14
    .line 15
    new-instance v0, Landroid/content/Intent;

    .line 16
    .line 17
    const-string v1, "com.android.settings.action.live_caption_from_qs"

    .line 18
    .line 19
    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    const-class v1, Lcom/google/android/apps/miphone/aiai/captions/quicksetting/CaptionsTileService;

    .line 23
    .line 24
    invoke-static {v1, v0}, Llgy;->j(Ljava/lang/Object;Ljava/lang/Object;)Llgy;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/settings/ui/quicksettings/QuickSettingsTileDispatchActivity;->q:Ljava/util/Map;

    .line 29
    .line 30
    :cond_0
    return-void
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
.end method
