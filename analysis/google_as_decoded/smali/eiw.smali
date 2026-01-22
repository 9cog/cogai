.class public final synthetic Leiw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Leiw;->a:Lcom/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService;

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
.method public final run()V
    .locals 4

    .line 1
    iget-object p0, p0, Leiw;->a:Lcom/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService;->b:Lnco;

    .line 4
    .line 5
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/util/Set;

    .line 10
    .line 11
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Leis;

    .line 26
    .line 27
    invoke-interface {v0}, Leis;->a()V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    sget-object p0, Lcom/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService;->a:Llph;

    .line 32
    .line 33
    invoke-virtual {p0}, Llpf;->l()Lloq;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    const-string v0, "onCreate"

    .line 38
    .line 39
    const/16 v1, 0x3a

    .line 40
    .line 41
    const-string v2, "com/google/android/apps/miphone/aiai/common/notification/service/AiAiNotificationListenerService"

    .line 42
    .line 43
    const-string v3, "AiAiNotificationListenerService.java"

    .line 44
    .line 45
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    check-cast p0, Llpe;

    .line 50
    .line 51
    const-string v0, "Notification listener services processors ready."

    .line 52
    .line 53
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    return-void
    .line 57
    .line 58
    .line 59
.end method
