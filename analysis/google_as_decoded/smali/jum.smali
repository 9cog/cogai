.class public final synthetic Ljum;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Ljum;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ljum;->a:Ljava/lang/Object;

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
.method public final call()Ljava/lang/Object;
    .locals 6

    .line 1
    iget v0, p0, Ljum;->b:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "SodaSpeechRecognizer.java"

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    sget-object v0, Ljuo;->a:Llob;

    .line 9
    .line 10
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Llnz;

    .line 15
    .line 16
    const-string v3, "cancel"

    .line 17
    .line 18
    const/16 v4, 0x10e

    .line 19
    .line 20
    const-string v5, "com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer"

    .line 21
    .line 22
    invoke-interface {v0, v5, v3, v4, v2}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Llnz;

    .line 27
    .line 28
    const-string v2, "Offline recognizer - stop detection"

    .line 29
    .line 30
    invoke-interface {v0, v2}, Llnz;->s(Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    iget-object p0, p0, Ljum;->a:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p0, Ljuo;

    .line 36
    .line 37
    iget-object v0, p0, Ljuo;->v:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 38
    .line 39
    const/4 v2, 0x0

    .line 40
    const/4 v3, 0x1

    .line 41
    invoke-virtual {v0, v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    if-eqz v0, :cond_0

    .line 46
    .line 47
    iget-object v0, p0, Ljuo;->l:Ljur;

    .line 48
    .line 49
    new-instance v2, Ljse;

    .line 50
    .line 51
    invoke-direct {v2}, Ljse;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-interface {v0, v2}, Ljur;->e(Ljsk;)V

    .line 55
    .line 56
    .line 57
    iget-object p0, p0, Ljuo;->w:Lhqd;

    .line 58
    .line 59
    if-eqz p0, :cond_0

    .line 60
    .line 61
    invoke-virtual {p0}, Lhqd;->f()V

    .line 62
    .line 63
    .line 64
    :cond_0
    return-object v1

    .line 65
    :cond_1
    sget-object v0, Ljuo;->a:Llob;

    .line 66
    .line 67
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Llnz;

    .line 72
    .line 73
    const-string v3, "handleStart"

    .line 74
    .line 75
    const/16 v4, 0x34d

    .line 76
    .line 77
    const-string v5, "com/google/android/libraries/speech/transcription/recognition/SodaSpeechRecognizer$SodaCallbackImpl"

    .line 78
    .line 79
    invoke-interface {v0, v5, v3, v4, v2}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    check-cast v0, Llnz;

    .line 84
    .line 85
    const-string v2, "#handleStart"

    .line 86
    .line 87
    invoke-interface {v0, v2}, Llnz;->s(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    iget-object p0, p0, Ljum;->a:Ljava/lang/Object;

    .line 91
    .line 92
    check-cast p0, Ljun;

    .line 93
    .line 94
    iget-object v0, p0, Ljun;->b:Ljuo;

    .line 95
    .line 96
    iget-object v0, v0, Ljuo;->w:Lhqd;

    .line 97
    .line 98
    if-eqz v0, :cond_2

    .line 99
    .line 100
    invoke-virtual {v0}, Lhqd;->d()V

    .line 101
    .line 102
    .line 103
    :cond_2
    iget-object v0, p0, Ljun;->b:Ljuo;

    .line 104
    .line 105
    iget-object v0, v0, Ljuo;->f:Lkzi;

    .line 106
    .line 107
    invoke-virtual {v0}, Lkzi;->e()Z

    .line 108
    .line 109
    .line 110
    move-result v2

    .line 111
    if-eqz v2, :cond_3

    .line 112
    .line 113
    invoke-virtual {v0}, Lkzi;->b()Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    check-cast v0, Ljsl;

    .line 118
    .line 119
    invoke-interface {v0}, Ljsl;->a()V

    .line 120
    .line 121
    .line 122
    :cond_3
    iget-object p0, p0, Ljun;->a:Lkzi;

    .line 123
    .line 124
    invoke-virtual {p0}, Lkzi;->e()Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-eqz v0, :cond_4

    .line 129
    .line 130
    invoke-virtual {p0}, Lkzi;->b()Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    check-cast p0, Ljtx;

    .line 135
    .line 136
    invoke-interface {p0}, Ljtx;->c()V

    .line 137
    .line 138
    .line 139
    :cond_4
    return-object v1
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
