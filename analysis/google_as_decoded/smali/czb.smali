.class public final synthetic Lczb;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lczb;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lczb;->a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;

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
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget p1, p0, Lczb;->b:I

    .line 2
    .line 3
    if-eqz p1, :cond_3

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p1, v0, :cond_2

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-eq p1, v0, :cond_1

    .line 10
    .line 11
    const/4 v0, 0x3

    .line 12
    iget-object p0, p0, Lczb;->a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;

    .line 13
    .line 14
    if-eq p1, v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->t()V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->t()V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    :cond_1
    iget-object p0, p0, Lczb;->a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->v()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_2
    new-instance p1, Landroid/content/Intent;

    .line 31
    .line 32
    const-string v0, "android.intent.action.VIEW"

    .line 33
    .line 34
    invoke-direct {p1, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, Lczb;->a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;

    .line 38
    .line 39
    const v0, 0x7f13027b

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, v0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->getString(I)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {p1, v0}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p0, p1}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->startActivity(Landroid/content/Intent;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_3
    iget-object p0, p0, Lczb;->a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;

    .line 58
    .line 59
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->v()V

    .line 60
    .line 61
    .line 62
    return-void
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
