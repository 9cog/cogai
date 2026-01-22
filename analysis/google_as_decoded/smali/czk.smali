.class public final synthetic Lczk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/ec/ExpressiveCaptionsSettingsActivity;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/ec/ExpressiveCaptionsSettingsActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lczk;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lczk;->a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/ec/ExpressiveCaptionsSettingsActivity;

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
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lczk;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    iget-object p0, p0, Lczk;->a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/ec/ExpressiveCaptionsSettingsActivity;

    .line 7
    .line 8
    if-eq v0, v1, :cond_0

    .line 9
    .line 10
    const-string v0, "com.google.android.apps.miphone.aiai.captions.SETTINGS_ACTIVITY_STARTED"

    .line 11
    .line 12
    invoke-static {p0, v0}, Lws;->w(Landroid/app/Activity;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    const-string v0, "com.google.android.apps.miphone.aiai.captions.SETTINGS_ACTIVITY_STOPPED"

    .line 17
    .line 18
    invoke-static {p0, v0}, Lws;->w(Landroid/app/Activity;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    iget-object p0, p0, Lczk;->a:Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/ec/ExpressiveCaptionsSettingsActivity;

    .line 23
    .line 24
    const v0, 0x7f0d005d

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/ec/ExpressiveCaptionsSettingsActivity;->setContentView(I)V

    .line 28
    .line 29
    .line 30
    const v0, 0x7f16001a

    .line 31
    .line 32
    .line 33
    invoke-static {p0, v0}, Laez;->g(Landroid/content/Context;I)V

    .line 34
    .line 35
    .line 36
    const v0, 0x7f0a0146

    .line 37
    .line 38
    .line 39
    invoke-virtual {p0, v0}, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/ec/ExpressiveCaptionsSettingsActivity;->findViewById(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Landroid/widget/TextView;

    .line 44
    .line 45
    new-instance v1, Lczj;

    .line 46
    .line 47
    invoke-direct {v1, p0}, Lczj;-><init>(Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/ec/ExpressiveCaptionsSettingsActivity;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 51
    .line 52
    .line 53
    return-void
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method
