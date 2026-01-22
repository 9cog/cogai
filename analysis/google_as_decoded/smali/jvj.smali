.class public final synthetic Ljvj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljuw;

.field public final synthetic c:Ljux;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljuw;Ljux;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ljvj;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Ljvj;->b:Ljuw;

    .line 7
    .line 8
    iput-object p3, p0, Ljvj;->c:Ljux;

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
.method public final accept(Ljava/lang/Object;)V
    .locals 5

    .line 1
    check-cast p1, Ljts;

    .line 2
    .line 3
    sget-object v0, Ljvm;->a:Llob;

    .line 4
    .line 5
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Llnz;

    .line 10
    .line 11
    const-string v1, "onInitializeRecognizer"

    .line 12
    .line 13
    const/16 v2, 0x193

    .line 14
    .line 15
    const-string v3, "com/google/android/libraries/speech/transcription/recognition/service/RecognitionServiceImpl$2"

    .line 16
    .line 17
    const-string v4, "RecognitionServiceImpl.java"

    .line 18
    .line 19
    invoke-interface {v0, v3, v1, v2, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Llnz;

    .line 24
    .line 25
    const-string v1, "Log languagePackInfo and personalizationInfo to westWorld logger."

    .line 26
    .line 27
    invoke-interface {v0, v1}, Llnz;->s(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Ljvj;->a:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v1, p0, Ljvj;->b:Ljuw;

    .line 33
    .line 34
    iget-object p0, p0, Ljvj;->c:Ljux;

    .line 35
    .line 36
    invoke-interface {p1, v0, v1, p0}, Ljts;->e(Ljava/lang/String;Ljuw;Ljux;)V

    .line 37
    .line 38
    .line 39
    return-void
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
.end method

.method public final synthetic andThen(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
