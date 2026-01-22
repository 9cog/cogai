.class public final Lbvk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lecz;


# instance fields
.field final synthetic a:Ledc;

.field final synthetic b:Lefw;


# direct methods
.method public constructor <init>(Ledc;Lefw;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lbvk;->a:Ledc;

    .line 2
    .line 3
    iput-object p2, p0, Lbvk;->b:Lefw;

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
.method public final a()I
    .locals 1

    .line 1
    iget-object v0, p0, Lbvk;->b:Lefw;

    .line 2
    .line 3
    iget-object p0, p0, Lbvk;->a:Ledc;

    .line 4
    .line 5
    invoke-interface {p0}, Ledc;->a()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-interface {v0}, Lefw;->a()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    add-int/2addr p0, v0

    .line 14
    return p0
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final synthetic b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, Lgav;

    .line 2
    .line 3
    const-string v0, "model"

    .line 4
    .line 5
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p1, Lgav;->c:Lgaw;

    .line 9
    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    sget-object v0, Lgaw;->a:Lgaw;

    .line 13
    .line 14
    :cond_0
    move-object v2, v0

    .line 15
    iget-object p1, p1, Lgav;->f:Lmoo;

    .line 16
    .line 17
    iget-object v0, p0, Lbvk;->a:Ledc;

    .line 18
    .line 19
    iget-object p0, p0, Lbvk;->b:Lefw;

    .line 20
    .line 21
    invoke-interface {v0}, Ledc;->b()Lede;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-interface {p0}, Lefw;->b()Lefu;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    sget-object v1, Lbvx;->a:Ljava/util/regex/Pattern;

    .line 30
    .line 31
    sget-object v1, Lbvc;->a:Lefu;

    .line 32
    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-static {p1}, Llhz;->G(Ljava/util/Collection;)Llhz;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    move-object v8, p1

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    :goto_0
    sget-object p1, Lbvc;->a:Lefu;

    .line 49
    .line 50
    invoke-virtual {p1}, Lefu;->b()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    new-instance v1, Llmy;

    .line 55
    .line 56
    invoke-direct {v1, p1}, Llmy;-><init>(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    move-object v8, v1

    .line 60
    :goto_1
    iget-object p1, p0, Lefu;->a:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v8, p1}, Llhz;->contains(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-eqz p1, :cond_3

    .line 67
    .line 68
    iget-object p1, v2, Lgaw;->c:Lmoo;

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_3
    sget p1, Llgq;->d:I

    .line 72
    .line 73
    sget-object p1, Llmc;->a:Llgq;

    .line 74
    .line 75
    :goto_2
    new-instance v5, Losh;

    .line 76
    .line 77
    invoke-direct {v5, p1, v0, p0}, Losh;-><init>(Ljava/util/Collection;Lede;Lefu;)V

    .line 78
    .line 79
    .line 80
    iget-object p0, v2, Lgaw;->d:Lmnj;

    .line 81
    .line 82
    if-nez p0, :cond_4

    .line 83
    .line 84
    sget-object p0, Lmnj;->a:Lmnj;

    .line 85
    .line 86
    :cond_4
    invoke-static {p0}, Lmra;->c(Lmnj;)V

    .line 87
    .line 88
    .line 89
    iget-wide v0, p0, Lmnj;->b:J

    .line 90
    .line 91
    const-wide/16 v3, 0x3e8

    .line 92
    .line 93
    invoke-static {v0, v1, v3, v4}, Lmgb;->ah(JJ)J

    .line 94
    .line 95
    .line 96
    move-result-wide v0

    .line 97
    iget p0, p0, Lmnj;->c:I

    .line 98
    .line 99
    const p1, 0xf4240

    .line 100
    .line 101
    .line 102
    div-int/2addr p0, p1

    .line 103
    int-to-long p0, p0

    .line 104
    invoke-static {v0, v1, p0, p1}, Lmgb;->ag(JJ)J

    .line 105
    .line 106
    .line 107
    move-result-wide v3

    .line 108
    new-instance v6, Lbyq;

    .line 109
    .line 110
    invoke-direct {v6}, Lbyq;-><init>()V

    .line 111
    .line 112
    .line 113
    iget-object p0, v2, Lgaw;->f:Lmoo;

    .line 114
    .line 115
    invoke-interface {p0}, Lmoo;->size()I

    .line 116
    .line 117
    .line 118
    move-result p0

    .line 119
    if-lez p0, :cond_5

    .line 120
    .line 121
    iget-object p0, v2, Lgaw;->f:Lmoo;

    .line 122
    .line 123
    invoke-static {p0}, Lbvx;->a(Ljava/util/List;)Ljava/util/regex/Pattern;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    goto :goto_3

    .line 128
    :cond_5
    sget-object p0, Lbvx;->a:Ljava/util/regex/Pattern;

    .line 129
    .line 130
    :goto_3
    move-object v7, p0

    .line 131
    if-eqz v2, :cond_8

    .line 132
    .line 133
    if-eqz v7, :cond_7

    .line 134
    .line 135
    if-eqz v8, :cond_6

    .line 136
    .line 137
    new-instance p0, Lbvx;

    .line 138
    .line 139
    move-object v1, p0

    .line 140
    invoke-direct/range {v1 .. v8}, Lbvx;-><init>(Lgaw;JLosh;Lbop;Ljava/util/regex/Pattern;Llhz;)V

    .line 141
    .line 142
    .line 143
    return-object p0

    .line 144
    :cond_6
    new-instance p0, Ljava/lang/NullPointerException;

    .line 145
    .line 146
    const-string p1, "Null supportedLocales"

    .line 147
    .line 148
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    throw p0

    .line 152
    :cond_7
    new-instance p0, Ljava/lang/NullPointerException;

    .line 153
    .line 154
    const-string p1, "Null ignoredPackages"

    .line 155
    .line 156
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 157
    .line 158
    .line 159
    throw p0

    .line 160
    :cond_8
    new-instance p0, Ljava/lang/NullPointerException;

    .line 161
    .line 162
    const-string p1, "Null screenModel"

    .line 163
    .line 164
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 165
    .line 166
    .line 167
    throw p0
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method
