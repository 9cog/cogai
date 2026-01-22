.class public final synthetic Lbsn;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbsn;->a:Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;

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
    .locals 5

    .line 1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llpe;

    .line 8
    .line 9
    const-string v1, "onDestroy"

    .line 10
    .line 11
    const/16 v2, 0x70

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService"

    .line 14
    .line 15
    const-string v4, "AiAiSpeechRecognitionService.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    const-string v1, "AiAiSpeechRecognitionService#onDestroy"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lbsn;->a:Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;

    .line 29
    .line 30
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;->b:Lj$/util/Optional;

    .line 31
    .line 32
    new-instance v0, Lbsl;

    .line 33
    .line 34
    invoke-direct {v0}, Lbsl;-><init>()V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v0}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 38
    .line 39
    .line 40
    return-void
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
