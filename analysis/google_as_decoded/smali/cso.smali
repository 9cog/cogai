.class public final synthetic Lcso;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llab;


# instance fields
.field public final synthetic a:Lcsz;


# direct methods
.method public synthetic constructor <init>(Lcsz;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcso;->a:Lcsz;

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
.method public final a()Ljava/lang/Object;
    .locals 5

    .line 1
    new-instance v0, Lmbc;

    .line 2
    .line 3
    invoke-direct {v0}, Lmbc;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcss;

    .line 7
    .line 8
    iget-object p0, p0, Lcso;->a:Lcsz;

    .line 9
    .line 10
    invoke-direct {v1, p0, v0}, Lcss;-><init>(Lcsz;Lmbc;)V

    .line 11
    .line 12
    .line 13
    new-instance v2, Landroid/content/Intent;

    .line 14
    .line 15
    invoke-direct {v2}, Landroid/content/Intent;-><init>()V

    .line 16
    .line 17
    .line 18
    iget-object v3, p0, Lcsz;->b:Landroid/content/Context;

    .line 19
    .line 20
    const-string v4, "com.google.android.apps.miphone.aiai.common.superpacks.impl.AiAiSuperpacksService"

    .line 21
    .line 22
    invoke-virtual {v2, v3, v4}, Landroid/content/Intent;->setClassName(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;

    .line 23
    .line 24
    .line 25
    iget-object p0, p0, Lcsz;->b:Landroid/content/Context;

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    invoke-virtual {p0, v2, v1, v3}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    if-nez p0, :cond_0

    .line 33
    .line 34
    new-instance p0, Ljava/lang/RuntimeException;

    .line 35
    .line 36
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 37
    .line 38
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    const-string v2, "Failed to bind \'%s\'"

    .line 43
    .line 44
    invoke-static {v0, v2, v1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-static {p0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0

    .line 56
    :cond_0
    return-object v0
    .line 57
    .line 58
    .line 59
.end method
