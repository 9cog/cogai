.class public final synthetic Liex;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:J


# direct methods
.method public synthetic constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Liex;->a:J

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    iget-wide v0, p0, Liex;->a:J

    .line 2
    .line 3
    check-cast p1, Lhvx;

    .line 4
    .line 5
    const-wide/16 v2, 0x64

    .line 6
    .line 7
    rem-long v4, v2, v0

    .line 8
    .line 9
    const-wide/16 v6, 0x0

    .line 10
    .line 11
    cmp-long p0, v4, v6

    .line 12
    .line 13
    const/4 v4, 0x1

    .line 14
    if-eqz p0, :cond_0

    .line 15
    .line 16
    move p0, v4

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    :goto_0
    if-eqz p0, :cond_1

    .line 20
    .line 21
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 22
    .line 23
    .line 24
    move-result-object v5

    .line 25
    const-string v6, "Bad sample interval (1 percent cohort will not log): %d"

    .line 26
    .line 27
    invoke-static {v6, v5}, Liey;->d(Ljava/lang/String;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :cond_1
    iget-wide v5, p1, Lhvx;->c:J

    .line 31
    .line 32
    invoke-static {v5, v6, v0, v1}, Lggp;->r(JJ)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-nez v0, :cond_2

    .line 37
    .line 38
    sget-object p0, Lkyi;->a:Lkyi;

    .line 39
    .line 40
    goto/16 :goto_1

    .line 41
    .line 42
    :cond_2
    sget-object v0, Llxh;->a:Llxh;

    .line 43
    .line 44
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 49
    .line 50
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-nez v1, :cond_3

    .line 55
    .line 56
    invoke-virtual {v0}, Lmns;->o()V

    .line 57
    .line 58
    .line 59
    :cond_3
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 60
    .line 61
    check-cast v1, Llxh;

    .line 62
    .line 63
    iget v5, v1, Llxh;->b:I

    .line 64
    .line 65
    or-int/2addr v5, v4

    .line 66
    iput v5, v1, Llxh;->b:I

    .line 67
    .line 68
    iput-boolean v4, v1, Llxh;->c:Z

    .line 69
    .line 70
    iget-object v1, p1, Lhvx;->d:Lmqg;

    .line 71
    .line 72
    if-nez v1, :cond_4

    .line 73
    .line 74
    sget-object v1, Lmqg;->a:Lmqg;

    .line 75
    .line 76
    :cond_4
    invoke-static {v1}, Lmrc;->a(Lmqg;)J

    .line 77
    .line 78
    .line 79
    move-result-wide v4

    .line 80
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 81
    .line 82
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    if-nez v1, :cond_5

    .line 87
    .line 88
    invoke-virtual {v0}, Lmns;->o()V

    .line 89
    .line 90
    .line 91
    :cond_5
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 92
    .line 93
    check-cast v1, Llxh;

    .line 94
    .line 95
    iget v6, v1, Llxh;->b:I

    .line 96
    .line 97
    or-int/lit8 v6, v6, 0x2

    .line 98
    .line 99
    iput v6, v1, Llxh;->b:I

    .line 100
    .line 101
    iput-wide v4, v1, Llxh;->d:J

    .line 102
    .line 103
    iget-wide v4, p1, Lhvx;->c:J

    .line 104
    .line 105
    invoke-static {v4, v5, v2, v3}, Lggp;->r(JJ)Z

    .line 106
    .line 107
    .line 108
    move-result p1

    .line 109
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 110
    .line 111
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-nez v1, :cond_6

    .line 116
    .line 117
    invoke-virtual {v0}, Lmns;->o()V

    .line 118
    .line 119
    .line 120
    :cond_6
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 121
    .line 122
    move-object v2, v1

    .line 123
    check-cast v2, Llxh;

    .line 124
    .line 125
    iget v3, v2, Llxh;->b:I

    .line 126
    .line 127
    or-int/lit8 v3, v3, 0x4

    .line 128
    .line 129
    iput v3, v2, Llxh;->b:I

    .line 130
    .line 131
    iput-boolean p1, v2, Llxh;->e:Z

    .line 132
    .line 133
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    if-nez p1, :cond_7

    .line 138
    .line 139
    invoke-virtual {v0}, Lmns;->o()V

    .line 140
    .line 141
    .line 142
    :cond_7
    iget-object p1, v0, Lmns;->b:Lmnz;

    .line 143
    .line 144
    check-cast p1, Llxh;

    .line 145
    .line 146
    iget v1, p1, Llxh;->b:I

    .line 147
    .line 148
    or-int/lit8 v1, v1, 0x8

    .line 149
    .line 150
    iput v1, p1, Llxh;->b:I

    .line 151
    .line 152
    iput-boolean p0, p1, Llxh;->f:Z

    .line 153
    .line 154
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 155
    .line 156
    .line 157
    move-result-object p0

    .line 158
    check-cast p0, Llxh;

    .line 159
    .line 160
    invoke-static {p0}, Lkzi;->h(Ljava/lang/Object;)Lkzi;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    :goto_1
    return-object p0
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
