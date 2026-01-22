.class public Lcom/google/android/apps/miphone/aiai/autofill/candidates/smartreply/SmartActionDelegateActivity;
.super Landroid/app/Activity;
.source "PG"


# static fields
.field public static final synthetic a:I

.field private static final b:Llph;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lflb;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/autofill/candidates/smartreply/SmartActionDelegateActivity;->b:Llph;

    .line 4
    .line 5
    return-void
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

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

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

.method private final a()V
    .locals 7

    .line 1
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/autofill/candidates/smartreply/SmartActionDelegateActivity;->getIntent()Landroid/content/Intent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string v1, "realAction"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Landroid/app/PendingIntent;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    :try_start_0
    new-instance v1, Landroid/content/Intent;

    .line 19
    .line 20
    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    .line 21
    .line 22
    .line 23
    const/high16 v2, 0x10000000

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-virtual {v0, p0, v2, v1}, Landroid/app/PendingIntent;->send(Landroid/content/Context;ILandroid/content/Intent;)V
    :try_end_0
    .catch Landroid/app/PendingIntent$CanceledException; {:try_start_0 .. :try_end_0} :catch_0

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :catch_0
    move-exception p0

    .line 35
    move-object v6, p0

    .line 36
    sget-object p0, Lcom/google/android/apps/miphone/aiai/autofill/candidates/smartreply/SmartActionDelegateActivity;->b:Llph;

    .line 37
    .line 38
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const-string v3, "launchAction"

    .line 43
    .line 44
    const/16 v4, 0x57

    .line 45
    .line 46
    const-string v1, "Action intent got canceled"

    .line 47
    .line 48
    const-string v2, "com/google/android/apps/miphone/aiai/autofill/candidates/smartreply/SmartActionDelegateActivity"

    .line 49
    .line 50
    const-string v5, "SmartActionDelegateActivity.java"

    .line 51
    .line 52
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    :goto_0
    return-void
    .line 56
    .line 57
    .line 58
    .line 59
.end method


# virtual methods
.method protected final onCreate(Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lcom/google/android/apps/miphone/aiai/autofill/candidates/smartreply/SmartActionDelegateActivity;->a()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/autofill/candidates/smartreply/SmartActionDelegateActivity;->finish()V

    .line 8
    .line 9
    .line 10
    return-void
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
