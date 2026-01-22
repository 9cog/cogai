.class public final Lgqv;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lgqr;


# static fields
.field public static final a:Llph;


# instance fields
.field public final b:Liwp;

.field final c:Lhdy;

.field private final d:Lgpf;

.field private e:Lmar;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfmf;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lgqv;->a:Llph;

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

.method public constructor <init>(Lgpf;Liwp;Lhdy;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgqv;->d:Lgpf;

    .line 5
    .line 6
    iput-object p2, p0, Lgqv;->b:Liwp;

    .line 7
    .line 8
    iput-object p3, p0, Lgqv;->c:Lhdy;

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
.method public final a(Lmar;)V
    .locals 4

    .line 1
    iput-object p1, p0, Lgqv;->e:Lmar;

    .line 2
    .line 3
    invoke-virtual {p0}, Lgqv;->b()V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lgqv;->a:Llph;

    .line 7
    .line 8
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Llpe;

    .line 13
    .line 14
    const-string v0, "setDownloadTriggeringByModelVersion"

    .line 15
    .line 16
    const/16 v1, 0x39

    .line 17
    .line 18
    const-string v2, "com/google/android/apps/miphone/aiai/textclassifier/model/tokenizer/impl/SentencePieceTokenizerModelManagerImpl"

    .line 19
    .line 20
    const-string v3, "SentencePieceTokenizerModelManagerImpl.java"

    .line 21
    .line 22
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Llpe;

    .line 27
    .line 28
    const-string v0, "[SentencePieceTokenizerModelManagerImpl]: initializeTcLibModelDownload: Setting listener for model versions change."

    .line 29
    .line 30
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    new-instance p1, Lgqs;

    .line 34
    .line 35
    invoke-direct {p1, p0}, Lgqs;-><init>(Lgqv;)V

    .line 36
    .line 37
    .line 38
    iget-object p0, p0, Lgqv;->c:Lhdy;

    .line 39
    .line 40
    invoke-interface {p0, p1}, Lhdy;->g(Lhel;)V

    .line 41
    .line 42
    .line 43
    return-void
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

.method public final b()V
    .locals 8

    .line 1
    iget-object v0, p0, Lgqv;->c:Lhdy;

    .line 2
    .line 3
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lgnm;

    .line 8
    .line 9
    iget-boolean v1, v0, Lgnm;->M:Z

    .line 10
    .line 11
    const-string v2, "downloadNewModel"

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/textclassifier/model/tokenizer/impl/SentencePieceTokenizerModelManagerImpl"

    .line 14
    .line 15
    const-string v4, "SentencePieceTokenizerModelManagerImpl.java"

    .line 16
    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    sget-object p0, Lgqv;->a:Llph;

    .line 20
    .line 21
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, Llpe;

    .line 26
    .line 27
    const/16 v0, 0x57

    .line 28
    .line 29
    invoke-interface {p0, v3, v2, v0, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Llpe;

    .line 34
    .line 35
    const-string v0, "[SentencePieceTokenizerModelManagerImpl]: downloadNewModel: Downloading Sentence Piece Tokenizer model using Superpacks is disabled."

    .line 36
    .line 37
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    iget-object v1, p0, Lgqv;->b:Liwp;

    .line 42
    .line 43
    const-string v5, "sentence_piece_tokenizer"

    .line 44
    .line 45
    invoke-virtual {v1, v5}, Liwp;->c(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    iget v0, v0, Lgnm;->O:I

    .line 49
    .line 50
    iget-object v1, p0, Lgqv;->c:Lhdy;

    .line 51
    .line 52
    invoke-interface {v1}, Lhdy;->f()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    check-cast v1, Lgnm;

    .line 57
    .line 58
    iget-object v1, v1, Lgnm;->N:Ljava/lang/String;

    .line 59
    .line 60
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v6

    .line 64
    const-string v7, "%{VERSION}"

    .line 65
    .line 66
    invoke-virtual {v1, v7, v6}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v1

    .line 70
    sget-object v6, Lgqv;->a:Llph;

    .line 71
    .line 72
    invoke-virtual {v6}, Llns;->f()Lloq;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    check-cast v6, Llpe;

    .line 77
    .line 78
    const/16 v7, 0x61

    .line 79
    .line 80
    invoke-interface {v6, v3, v2, v7, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 81
    .line 82
    .line 83
    move-result-object v2

    .line 84
    check-cast v2, Llpe;

    .line 85
    .line 86
    const-string v3, "[SentencePieceTokenizerModelManagerImpl]: downloadNewModel: Start download of Sentence Piece Tokenizer model version: %s."

    .line 87
    .line 88
    invoke-interface {v2, v3, v0}, Llpe;->t(Ljava/lang/String;I)V

    .line 89
    .line 90
    .line 91
    iget-object v2, p0, Lgqv;->d:Lgpf;

    .line 92
    .line 93
    invoke-static {}, Limd;->j()Limc;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    iput-object v1, v3, Limc;->a:Ljava/lang/String;

    .line 98
    .line 99
    const-string v1, "zip"

    .line 100
    .line 101
    iput-object v1, v3, Limc;->b:Ljava/lang/String;

    .line 102
    .line 103
    invoke-virtual {v3}, Limc;->a()Limd;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    invoke-interface {v2, v0, v5, v1}, Lgpf;->a(ILjava/lang/String;Limd;)Lman;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-static {v0}, Lmaf;->q(Lman;)Lmaf;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    new-instance v1, Lgqu;

    .line 116
    .line 117
    invoke-direct {v1}, Lgqu;-><init>()V

    .line 118
    .line 119
    .line 120
    iget-object p0, p0, Lgqv;->e:Lmar;

    .line 121
    .line 122
    invoke-static {v0, v1, p0}, Lmgb;->Q(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 123
    .line 124
    .line 125
    return-void
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method
