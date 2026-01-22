.class public final Ljqx;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# static fields
.field private static final b:Llob;


# instance fields
.field public final a:Ljava/lang/String;

.field private final c:Lj$/util/Optional;

.field private final d:Landroid/speech/RecognitionService$SupportCallback;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl$RecognitionSupportCallback"

    .line 2
    .line 3
    invoke-static {v0}, Llob;->m(Ljava/lang/String;)Llob;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Ljqx;->b:Llob;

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

.method public constructor <init>(Ljava/lang/String;Landroid/speech/RecognitionService$SupportCallback;Lj$/util/Optional;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ljqx;->d:Landroid/speech/RecognitionService$SupportCallback;

    .line 5
    .line 6
    iput-object p3, p0, Ljqx;->c:Lj$/util/Optional;

    .line 7
    .line 8
    iput-object p1, p0, Ljqx;->a:Ljava/lang/String;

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


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    sget-object v0, Ljqx;->b:Llob;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Llpi;->a:Llot;

    .line 8
    .line 9
    const-string v2, "RecogSupportCallback"

    .line 10
    .line 11
    invoke-interface {v0, v1, v2}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Llnz;

    .line 16
    .line 17
    invoke-interface {v0, p1}, Llnz;->i(Ljava/lang/Throwable;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Llnz;

    .line 22
    .line 23
    const-string v0, "onFailure"

    .line 24
    .line 25
    const/16 v1, 0x1b6

    .line 26
    .line 27
    const-string v2, "com/google/android/libraries/speech/modelmanager/languagepack/ModelManagerImpl$RecognitionSupportCallback"

    .line 28
    .line 29
    const-string v3, "ModelManagerImpl.java"

    .line 30
    .line 31
    invoke-interface {p1, v2, v0, v1, v3}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Llnz;

    .line 36
    .line 37
    const-string v0, "Recognition support fetch failed. Returning error."

    .line 38
    .line 39
    invoke-interface {p1, v0}, Llnz;->s(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    new-instance p1, Ljqv;

    .line 43
    .line 44
    invoke-direct {p1, p0}, Ljqv;-><init>(Ljqx;)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Ljqx;->c:Lj$/util/Optional;

    .line 48
    .line 49
    invoke-virtual {v0, p1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 50
    .line 51
    .line 52
    iget-object p0, p0, Ljqx;->d:Landroid/speech/RecognitionService$SupportCallback;

    .line 53
    .line 54
    const/16 p1, 0xe

    .line 55
    .line 56
    invoke-virtual {p0, p1}, Landroid/speech/RecognitionService$SupportCallback;->onError(I)V

    .line 57
    .line 58
    .line 59
    return-void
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
.end method

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lnzn;

    .line 2
    .line 3
    new-instance v0, Ljqw;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v0, p0, p1, v1}, Ljqw;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Ljqx;->c:Lj$/util/Optional;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Landroid/speech/RecognitionSupport$Builder;

    .line 15
    .line 16
    invoke-direct {v0}, Landroid/speech/RecognitionSupport$Builder;-><init>()V

    .line 17
    .line 18
    .line 19
    iget-object v1, p1, Lnzn;->a:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v1, Llhz;

    .line 22
    .line 23
    invoke-static {v1}, Ljqy;->a(Llhz;)Llgq;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Landroid/speech/RecognitionSupport$Builder;->setSupportedOnDeviceLanguages(Ljava/util/List;)Landroid/speech/RecognitionSupport$Builder;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iget-object v1, p1, Lnzn;->c:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v1, Llhz;

    .line 34
    .line 35
    invoke-static {v1}, Ljqy;->a(Llhz;)Llgq;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Landroid/speech/RecognitionSupport$Builder;->setPendingOnDeviceLanguages(Ljava/util/List;)Landroid/speech/RecognitionSupport$Builder;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    iget-object p1, p1, Lnzn;->b:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p1, Llhz;

    .line 46
    .line 47
    invoke-static {p1}, Ljqy;->a(Llhz;)Llgq;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    invoke-virtual {v0, p1}, Landroid/speech/RecognitionSupport$Builder;->setInstalledOnDeviceLanguages(Ljava/util/List;)Landroid/speech/RecognitionSupport$Builder;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p1}, Landroid/speech/RecognitionSupport$Builder;->build()Landroid/speech/RecognitionSupport;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    iget-object p0, p0, Ljqx;->d:Landroid/speech/RecognitionService$SupportCallback;

    .line 60
    .line 61
    invoke-virtual {p0, p1}, Landroid/speech/RecognitionService$SupportCallback;->onSupportResult(Landroid/speech/RecognitionSupport;)V

    .line 62
    .line 63
    .line 64
    return-void
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
