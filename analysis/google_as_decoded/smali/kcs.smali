.class public final Lkcs;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:J


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    iput-wide v0, p0, Lkcs;->a:J

    return-void
.end method

.method public constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lkcs;->a:J

    return-void
.end method


# virtual methods
.method public final a()Lmnj;
    .locals 8

    .line 1
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-wide v2, p0, Lkcs;->a:J

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    sget-object p0, Lmnj;->a:Lmnj;

    .line 9
    .line 10
    invoke-virtual {p0}, Lmnz;->createBuilder()Lmns;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    iget-object v2, p0, Lmns;->b:Lmnz;

    .line 15
    .line 16
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-nez v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {p0}, Lmns;->o()V

    .line 23
    .line 24
    .line 25
    :cond_0
    const-wide/32 v2, 0x3b9aca00

    .line 26
    .line 27
    .line 28
    div-long v4, v0, v2

    .line 29
    .line 30
    iget-object v6, p0, Lmns;->b:Lmnz;

    .line 31
    .line 32
    move-object v7, v6

    .line 33
    check-cast v7, Lmnj;

    .line 34
    .line 35
    iput-wide v4, v7, Lmnj;->b:J

    .line 36
    .line 37
    rem-long/2addr v0, v2

    .line 38
    invoke-virtual {v6}, Lmnz;->isMutable()Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-nez v2, :cond_1

    .line 43
    .line 44
    invoke-virtual {p0}, Lmns;->o()V

    .line 45
    .line 46
    .line 47
    :cond_1
    long-to-int v0, v0

    .line 48
    iget-object v1, p0, Lmns;->b:Lmnz;

    .line 49
    .line 50
    check-cast v1, Lmnj;

    .line 51
    .line 52
    iput v0, v1, Lmnj;->c:I

    .line 53
    .line 54
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    check-cast p0, Lmnj;

    .line 59
    .line 60
    return-object p0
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
.end method

.method public final b()Lmqg;
    .locals 8

    .line 1
    sget-object v0, Lmqg;->a:Lmqg;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 8
    .line 9
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lmns;->o()V

    .line 16
    .line 17
    .line 18
    :cond_0
    iget-wide v1, p0, Lkcs;->a:J

    .line 19
    .line 20
    iget-object p0, v0, Lmns;->b:Lmnz;

    .line 21
    .line 22
    move-object v3, p0

    .line 23
    check-cast v3, Lmqg;

    .line 24
    .line 25
    const-wide/32 v4, 0x3b9aca00

    .line 26
    .line 27
    .line 28
    div-long v6, v1, v4

    .line 29
    .line 30
    iput-wide v6, v3, Lmqg;->b:J

    .line 31
    .line 32
    invoke-virtual {p0}, Lmnz;->isMutable()Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-nez p0, :cond_1

    .line 37
    .line 38
    invoke-virtual {v0}, Lmns;->o()V

    .line 39
    .line 40
    .line 41
    :cond_1
    rem-long/2addr v1, v4

    .line 42
    iget-object p0, v0, Lmns;->b:Lmnz;

    .line 43
    .line 44
    check-cast p0, Lmqg;

    .line 45
    .line 46
    long-to-int v1, v1

    .line 47
    iput v1, p0, Lmqg;->c:I

    .line 48
    .line 49
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    check-cast p0, Lmqg;

    .line 54
    .line 55
    return-object p0
    .line 56
    .line 57
    .line 58
    .line 59
.end method
