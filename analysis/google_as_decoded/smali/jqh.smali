.class public final synthetic Ljqh;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzb;


# instance fields
.field public final synthetic a:Ljqk;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Ljqk;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, Ljqh;->c:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ljqh;->a:Ljqk;

    .line 7
    .line 8
    iput-object p2, p0, Ljqh;->b:Ljava/lang/Object;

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
.method public final a()Lman;
    .locals 8

    .line 1
    iget v0, p0, Ljqh;->c:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Ljqh;->a:Ljqk;

    .line 8
    .line 9
    iget-boolean v3, v0, Ljqk;->h:Z

    .line 10
    .line 11
    if-nez v3, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Ljqh;->b:Ljava/lang/Object;

    .line 14
    .line 15
    iput-boolean v2, v0, Ljqk;->h:Z

    .line 16
    .line 17
    sget-object v2, Ljqk;->a:Llob;

    .line 18
    .line 19
    invoke-virtual {v2}, Llns;->g()Lloq;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    sget-object v3, Llpi;->a:Llot;

    .line 24
    .line 25
    const-string v4, "ModelDownloadCallback"

    .line 26
    .line 27
    invoke-interface {v2, v3, v4}, Lloq;->h(Llot;Ljava/lang/Object;)Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    check-cast v2, Llnz;

    .line 32
    .line 33
    const-string v3, "onFailure"

    .line 34
    .line 35
    const/16 v4, 0x8c

    .line 36
    .line 37
    const-string v5, "com/google/android/libraries/speech/modelmanager/languagepack/ModelDownloadCallback"

    .line 38
    .line 39
    const-string v6, "ModelDownloadCallback.java"

    .line 40
    .line 41
    invoke-interface {v2, v5, v3, v4, v6}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 42
    .line 43
    .line 44
    move-result-object v2

    .line 45
    check-cast v2, Llnz;

    .line 46
    .line 47
    iget-object v3, v0, Ljqk;->b:Ljkw;

    .line 48
    .line 49
    iget v4, v3, Ljkw;->b:I

    .line 50
    .line 51
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    check-cast p0, Ljava/lang/Throwable;

    .line 56
    .line 57
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    const-string v5, "Language pack %s[%s] download MDD failure: %s"

    .line 62
    .line 63
    iget-object v3, v3, Ljkw;->a:Ljava/util/Locale;

    .line 64
    .line 65
    invoke-interface {v2, v5, v3, v4, p0}, Llnz;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    const-string p0, "onSchedule"

    .line 69
    .line 70
    const/4 v2, 0x3

    .line 71
    invoke-virtual {v0, p0, v2}, Ljqk;->e(Ljava/lang/String;I)V

    .line 72
    .line 73
    .line 74
    iget-object p0, v0, Ljqk;->d:Lj$/util/Optional;

    .line 75
    .line 76
    new-instance v0, Ljqf;

    .line 77
    .line 78
    invoke-direct {v0, v1}, Ljqf;-><init>(I)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v0}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 82
    .line 83
    .line 84
    :cond_0
    sget-object p0, Lmai;->a:Lman;

    .line 85
    .line 86
    return-object p0

    .line 87
    :cond_1
    iget-object v0, p0, Ljqh;->a:Ljqk;

    .line 88
    .line 89
    iget-boolean v3, v0, Ljqk;->h:Z

    .line 90
    .line 91
    if-nez v3, :cond_2

    .line 92
    .line 93
    iget-object p0, p0, Ljqh;->b:Ljava/lang/Object;

    .line 94
    .line 95
    iput-boolean v2, v0, Ljqk;->h:Z

    .line 96
    .line 97
    iget-wide v3, v0, Ljqk;->c:J

    .line 98
    .line 99
    new-instance v5, Ljava/lang/StringBuilder;

    .line 100
    .line 101
    const-string v6, "onSchedule: "

    .line 102
    .line 103
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    const-wide/16 v6, 0x3e8

    .line 107
    .line 108
    div-long/2addr v3, v6

    .line 109
    invoke-virtual {v5, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    const-string v3, " sec timeout."

    .line 113
    .line 114
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-virtual {v0, v3, v2}, Ljqk;->e(Ljava/lang/String;I)V

    .line 122
    .line 123
    .line 124
    new-instance v0, Ljqf;

    .line 125
    .line 126
    invoke-direct {v0, v1}, Ljqf;-><init>(I)V

    .line 127
    .line 128
    .line 129
    check-cast p0, Lj$/util/Optional;

    .line 130
    .line 131
    invoke-virtual {p0, v0}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 132
    .line 133
    .line 134
    :cond_2
    sget-object p0, Lmai;->a:Lman;

    .line 135
    .line 136
    return-object p0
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
