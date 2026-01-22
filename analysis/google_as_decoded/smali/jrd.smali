.class final Ljrd;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lj$/util/Optional;

.field final synthetic b:Ljre;


# direct methods
.method public constructor <init>(Ljre;Lj$/util/Optional;)V
    .locals 0

    .line 1
    iput-object p2, p0, Ljrd;->a:Lj$/util/Optional;

    .line 2
    .line 3
    iput-object p1, p0, Ljrd;->b:Ljre;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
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
.method public final a(Ljava/lang/Throwable;)V
    .locals 5

    .line 1
    sget-object v0, Ljre;->a:Llob;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->b()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Llpi;->a:Llot;

    .line 8
    .line 9
    const-string v2, "ScheduleDownloadHelper"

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
    const-string v1, "onFailure"

    .line 18
    .line 19
    const/16 v2, 0x7d

    .line 20
    .line 21
    const-string v3, "com/google/android/libraries/speech/modelmanager/languagepack/ScheduleDownloadHelper$1"

    .line 22
    .line 23
    const-string v4, "ScheduleDownloadHelper.java"

    .line 24
    .line 25
    invoke-interface {v0, v3, v1, v2, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    check-cast v0, Llnz;

    .line 30
    .line 31
    const-string v1, "#onFailure: %s"

    .line 32
    .line 33
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    invoke-interface {v0, v1, p1}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    new-instance p1, Ljra;

    .line 41
    .line 42
    const/4 v0, 0x0

    .line 43
    invoke-direct {p1, v0}, Ljra;-><init>(I)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Ljrd;->b:Ljre;

    .line 47
    .line 48
    iget-object v0, v0, Ljre;->b:Lj$/util/Optional;

    .line 49
    .line 50
    invoke-virtual {v0, p1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 51
    .line 52
    .line 53
    iget-object p0, p0, Ljrd;->a:Lj$/util/Optional;

    .line 54
    .line 55
    const/4 p1, 0x3

    .line 56
    invoke-static {p0, p1}, Ljre;->b(Lj$/util/Optional;I)V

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
    check-cast p1, Lbjt;

    .line 2
    .line 3
    iget p1, p1, Lbjt;->c:I

    .line 4
    .line 5
    invoke-static {p1}, Lbjs;->b(I)Lbjs;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    sget-object p1, Lbjs;->a:Lbjs;

    .line 12
    .line 13
    :cond_0
    sget-object v0, Lbjs;->c:Lbjs;

    .line 14
    .line 15
    if-ne p1, v0, :cond_1

    .line 16
    .line 17
    iget-object v0, p0, Ljrd;->b:Ljre;

    .line 18
    .line 19
    iget-object p0, p0, Ljrd;->a:Lj$/util/Optional;

    .line 20
    .line 21
    new-instance v1, Ljrb;

    .line 22
    .line 23
    invoke-direct {v1, p1, p0}, Ljrb;-><init>(Lbjs;Lj$/util/Optional;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, v0, Ljre;->b:Lj$/util/Optional;

    .line 27
    .line 28
    invoke-virtual {p0, v1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    iget-object v0, p0, Ljrd;->b:Ljre;

    .line 33
    .line 34
    new-instance v1, Ljrc;

    .line 35
    .line 36
    invoke-direct {v1, p1}, Ljrc;-><init>(Lbjs;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, v0, Ljre;->b:Lj$/util/Optional;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1}, Lbjs;->ordinal()I

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    const/4 v0, 0x3

    .line 49
    if-eqz p1, :cond_5

    .line 50
    .line 51
    const/4 v1, 0x1

    .line 52
    if-eq p1, v1, :cond_4

    .line 53
    .line 54
    if-eq p1, v0, :cond_3

    .line 55
    .line 56
    const/4 v0, 0x4

    .line 57
    if-eq p1, v0, :cond_2

    .line 58
    .line 59
    return-void

    .line 60
    :cond_2
    iget-object p0, p0, Ljrd;->a:Lj$/util/Optional;

    .line 61
    .line 62
    new-instance p1, Ljra;

    .line 63
    .line 64
    const/4 v0, 0x2

    .line 65
    invoke-direct {p1, v0}, Ljra;-><init>(I)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, p1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 69
    .line 70
    .line 71
    return-void

    .line 72
    :cond_3
    iget-object p0, p0, Ljrd;->a:Lj$/util/Optional;

    .line 73
    .line 74
    const/16 p1, 0xd

    .line 75
    .line 76
    invoke-static {p0, p1}, Ljre;->b(Lj$/util/Optional;I)V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_4
    iget-object p0, p0, Ljrd;->a:Lj$/util/Optional;

    .line 81
    .line 82
    new-instance p1, Ljra;

    .line 83
    .line 84
    invoke-direct {p1, v0}, Ljra;-><init>(I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, p1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 88
    .line 89
    .line 90
    return-void

    .line 91
    :cond_5
    iget-object p0, p0, Ljrd;->a:Lj$/util/Optional;

    .line 92
    .line 93
    invoke-static {p0, v0}, Ljre;->b(Lj$/util/Optional;I)V

    .line 94
    .line 95
    .line 96
    return-void
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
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
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method
