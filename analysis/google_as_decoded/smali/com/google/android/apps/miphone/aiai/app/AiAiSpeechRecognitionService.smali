.class public Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;
.super Lbsu;
.source "PG"


# static fields
.field public static final a:Llph;


# instance fields
.field public b:Lj$/util/Optional;

.field public c:Leqg;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfkx;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;->a:Llph;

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
    invoke-direct {p0}, Lbsu;-><init>()V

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


# virtual methods
.method protected final dump(Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;->c:Leqg;

    .line 2
    .line 3
    const-string p3, "AiAiSpeechRecognitionService"

    .line 4
    .line 5
    const-string v0, "dump"

    .line 6
    .line 7
    invoke-interface {p1, p3, v0}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    new-instance p3, Lbsi;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-direct {p3, p0, p2, v0}, Lbsi;-><init>(Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;Ljava/io/PrintWriter;I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1, p3}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method

.method public final getMaxConcurrentSessionsCount()I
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
    const-string v1, "getMaxConcurrentSessionsCount"

    .line 10
    .line 11
    const/16 v2, 0x44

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
    const-string v1, "AiAiSpeechRecognitionService#getMaxConcurrentSessionsCount"

    .line 24
    .line 25
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;->b:Lj$/util/Optional;

    .line 29
    .line 30
    new-instance v0, Lbsk;

    .line 31
    .line 32
    invoke-direct {v0}, Lbsk;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, v0}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    const/4 v0, 0x1

    .line 40
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {p0, v0}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    check-cast p0, Ljava/lang/Integer;

    .line 49
    .line 50
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    return p0
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method protected final onCancel(Landroid/speech/RecognitionService$Callback;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;->c:Leqg;

    .line 2
    .line 3
    const-string v1, "AiAiSpeechRecognitionService"

    .line 4
    .line 5
    const-string v2, "onCancel"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lbsi;

    .line 11
    .line 12
    const/4 v2, 0x3

    .line 13
    invoke-direct {v1, p0, p1, v2}, Lbsi;-><init>(Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final onCheckRecognitionSupport(Landroid/content/Intent;Landroid/content/AttributionSource;Landroid/speech/RecognitionService$SupportCallback;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;->c:Leqg;

    const-string v1, "AiAiSpeechRecognitionService"

    const-string v2, "onCheckRecognitionSupport"

    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    new-instance v1, Lbsp;

    const/4 v8, 0x1

    move-object v3, v1

    move-object v4, p0

    move-object v5, p1

    move-object v6, p2

    move-object v7, p3

    invoke-direct/range {v3 .. v8}, Lbsp;-><init>(Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;Landroid/content/Intent;Landroid/content/AttributionSource;Ljava/lang/Object;I)V

    .line 2
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final onCheckRecognitionSupport(Landroid/content/Intent;Landroid/speech/RecognitionService$SupportCallback;)V
    .locals 3

    .line 3
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;->c:Leqg;

    const-string v1, "AiAiSpeechRecognitionService"

    const-string v2, "onCheckRecognitionSupport"

    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    new-instance v1, Lbso;

    const/4 v2, 0x1

    invoke-direct {v1, p0, p1, p2, v2}, Lbso;-><init>(Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;Landroid/content/Intent;Ljava/lang/Object;I)V

    .line 4
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final onDestroy()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;->c:Leqg;

    .line 2
    .line 3
    const-string v1, "AiAiSpeechRecognitionService"

    .line 4
    .line 5
    const-string v2, "onDestroy"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lbsn;

    .line 11
    .line 12
    invoke-direct {v1, p0}, Lbsn;-><init>(Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method protected final onStartListening(Landroid/content/Intent;Landroid/speech/RecognitionService$Callback;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;->c:Leqg;

    .line 2
    .line 3
    const-string v1, "AiAiSpeechRecognitionService"

    .line 4
    .line 5
    const-string v2, "onStartListening"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lbso;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-direct {v1, p0, p1, p2, v2}, Lbso;-><init>(Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;Landroid/content/Intent;Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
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

.method protected final onStopListening(Landroid/speech/RecognitionService$Callback;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;->c:Leqg;

    .line 2
    .line 3
    const-string v1, "AiAiSpeechRecognitionService"

    .line 4
    .line 5
    const-string v2, "onStopListening"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    new-instance v1, Lbsi;

    .line 11
    .line 12
    const/4 v2, 0x2

    .line 13
    invoke-direct {v1, p0, p1, v2}, Lbsi;-><init>(Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;Ljava/lang/Object;I)V

    .line 14
    .line 15
    .line 16
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    .line 17
    .line 18
    .line 19
    return-void
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final onTriggerModelDownload(Landroid/content/Intent;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;->c:Leqg;

    const-string v1, "AiAiSpeechRecognitionService"

    const-string v2, "onTriggerModelDownload"

    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    new-instance v1, Lbsi;

    const/4 v2, 0x1

    invoke-direct {v1, p0, p1, v2}, Lbsi;-><init>(Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;Ljava/lang/Object;I)V

    .line 2
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final onTriggerModelDownload(Landroid/content/Intent;Landroid/content/AttributionSource;Landroid/speech/ModelDownloadListener;)V
    .locals 9

    .line 3
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;->c:Leqg;

    const-string v1, "AiAiSpeechRecognitionService"

    const-string v2, "onTriggerModelDownload"

    invoke-interface {v0, v1, v2}, Leqg;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    new-instance v1, Lbsp;

    const/4 v8, 0x0

    move-object v3, v1

    move-object v4, p0

    move-object v5, p1

    move-object v6, p2

    move-object v7, p3

    invoke-direct/range {v3 .. v8}, Lbsp;-><init>(Lcom/google/android/apps/miphone/aiai/app/AiAiSpeechRecognitionService;Landroid/content/Intent;Landroid/content/AttributionSource;Ljava/lang/Object;I)V

    .line 4
    invoke-interface {v0, v1}, Leqg;->h(Ljava/lang/Runnable;)V

    return-void
.end method
