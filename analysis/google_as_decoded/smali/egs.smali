.class public final Legs;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Legr;


# static fields
.field private static final a:Llph;


# instance fields
.field private final b:Lhdy;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfmc;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Legs;->a:Llph;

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

.method public constructor <init>(Lhdy;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Legs;->b:Lhdy;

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

.method private final S()Z
    .locals 4

    .line 1
    iget-object p0, p0, Legs;->b:Lhdy;

    .line 2
    .line 3
    invoke-interface {p0}, Lhdy;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Legu;

    .line 8
    .line 9
    iget-boolean p0, p0, Legu;->a:Z

    .line 10
    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    sget-object p0, Legs;->a:Llph;

    .line 14
    .line 15
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Llpe;

    .line 20
    .line 21
    const/16 v0, 0xf

    .line 22
    .line 23
    sget-object v1, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    .line 24
    .line 25
    invoke-interface {p0, v0, v1}, Llpe;->g(ILjava/util/concurrent/TimeUnit;)Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    check-cast p0, Llpe;

    .line 30
    .line 31
    const-string v0, "isEnabled"

    .line 32
    .line 33
    const/16 v1, 0x37

    .line 34
    .line 35
    const-string v2, "com/google/android/apps/miphone/aiai/common/logging/IntelligenceStatsLoggerImpl"

    .line 36
    .line 37
    const-string v3, "IntelligenceStatsLoggerImpl.java"

    .line 38
    .line 39
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    check-cast p0, Llpe;

    .line 44
    .line 45
    const-string v0, "Westworld/Statsd logging disabled."

    .line 46
    .line 47
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    const/4 p0, 0x0

    .line 51
    return p0

    .line 52
    :cond_0
    const/4 p0, 0x1

    .line 53
    return p0
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method


# virtual methods
.method public final A(Lbgx;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    iget p0, p1, Lbgx;->c:I

    .line 8
    .line 9
    invoke-static {p0}, Lmic;->L(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    :cond_0
    iget p1, p1, Lbgx;->d:I

    .line 17
    .line 18
    add-int/lit8 p0, p0, -0x1

    .line 19
    .line 20
    const v0, 0x30d74

    .line 21
    .line 22
    .line 23
    invoke-static {v0, p0, p1}, Ldoz;->s(III)V

    .line 24
    .line 25
    .line 26
    :cond_1
    return-void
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
.end method

.method public final B(Lbhb;)V
    .locals 10

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v1, p1, Lbhb;->c:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v2, p1, Lbhb;->d:Ljava/lang/String;

    .line 11
    .line 12
    iget-wide v3, p1, Lbhb;->e:J

    .line 13
    .line 14
    iget-wide v5, p1, Lbhb;->f:J

    .line 15
    .line 16
    iget-wide v7, p1, Lbhb;->g:J

    .line 17
    .line 18
    iget v9, p1, Lbhb;->h:I

    .line 19
    .line 20
    const v0, 0x30d5f

    .line 21
    .line 22
    .line 23
    invoke-static/range {v0 .. v9}, Ldoz;->u(ILjava/lang/String;Ljava/lang/String;JJJI)V

    .line 24
    .line 25
    .line 26
    return-void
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
.end method

.method public final C(Lbhc;)V
    .locals 14

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p0, p1, Lbhc;->c:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v0, p1, Lbhc;->d:Ljava/lang/String;

    .line 11
    .line 12
    iget-wide v1, p1, Lbhc;->e:J

    .line 13
    .line 14
    iget-wide v3, p1, Lbhc;->f:J

    .line 15
    .line 16
    iget-wide v5, p1, Lbhc;->g:J

    .line 17
    .line 18
    iget v7, p1, Lbhc;->h:I

    .line 19
    .line 20
    iget-wide v8, p1, Lbhc;->i:J

    .line 21
    .line 22
    iget-wide v10, p1, Lbhc;->j:J

    .line 23
    .line 24
    iget p1, p1, Lbhc;->k:I

    .line 25
    .line 26
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object v12

    .line 30
    const v13, 0x30d5b

    .line 31
    .line 32
    .line 33
    invoke-virtual {v12, v13}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v12, p0}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v12, v0}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v12, v1, v2}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v12, v3, v4}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v12, v5, v6}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v12, v7}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v12, v8, v9}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v12, v10, v11}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v12, p1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v12}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v12}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-static {p0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 71
    .line 72
    .line 73
    return-void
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

.method public final D(Lbhd;)V
    .locals 12

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p0, p1, Lbhd;->c:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v0, p1, Lbhd;->d:Ljava/lang/String;

    .line 11
    .line 12
    iget-wide v1, p1, Lbhd;->e:J

    .line 13
    .line 14
    iget-wide v3, p1, Lbhd;->f:J

    .line 15
    .line 16
    iget-wide v5, p1, Lbhd;->g:J

    .line 17
    .line 18
    iget v7, p1, Lbhd;->h:I

    .line 19
    .line 20
    iget v8, p1, Lbhd;->i:I

    .line 21
    .line 22
    iget v9, p1, Lbhd;->j:I

    .line 23
    .line 24
    iget p1, p1, Lbhd;->k:I

    .line 25
    .line 26
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 27
    .line 28
    .line 29
    move-result-object v10

    .line 30
    const v11, 0x30d5e

    .line 31
    .line 32
    .line 33
    invoke-virtual {v10, v11}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v10, p0}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v10, v0}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v10, v1, v2}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v10, v3, v4}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {v10, v5, v6}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v10, v7}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v10, v8}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v10, v9}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v10, p1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v10}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v10}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    invoke-static {p0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 71
    .line 72
    .line 73
    return-void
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

.method public final E(Lbhe;)V
    .locals 10

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v1, p1, Lbhe;->c:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v2, p1, Lbhe;->d:Ljava/lang/String;

    .line 11
    .line 12
    iget-wide v3, p1, Lbhe;->e:J

    .line 13
    .line 14
    iget-wide v5, p1, Lbhe;->f:J

    .line 15
    .line 16
    iget-wide v7, p1, Lbhe;->g:J

    .line 17
    .line 18
    iget v9, p1, Lbhe;->h:I

    .line 19
    .line 20
    const v0, 0x30d59

    .line 21
    .line 22
    .line 23
    invoke-static/range {v0 .. v9}, Ldoz;->u(ILjava/lang/String;Ljava/lang/String;JJJI)V

    .line 24
    .line 25
    .line 26
    return-void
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
.end method

.method public final F(Lbhf;)V
    .locals 10

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v1, p1, Lbhf;->c:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v2, p1, Lbhf;->d:Ljava/lang/String;

    .line 11
    .line 12
    iget-wide v3, p1, Lbhf;->e:J

    .line 13
    .line 14
    iget-wide v5, p1, Lbhf;->f:J

    .line 15
    .line 16
    iget-wide v7, p1, Lbhf;->g:J

    .line 17
    .line 18
    iget v9, p1, Lbhf;->h:I

    .line 19
    .line 20
    const v0, 0x30d5c

    .line 21
    .line 22
    .line 23
    invoke-static/range {v0 .. v9}, Ldoz;->u(ILjava/lang/String;Ljava/lang/String;JJJI)V

    .line 24
    .line 25
    .line 26
    return-void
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
.end method

.method public final G(Lbhg;)V
    .locals 10

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v1, p1, Lbhg;->c:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v2, p1, Lbhg;->d:Ljava/lang/String;

    .line 11
    .line 12
    iget-wide v3, p1, Lbhg;->e:J

    .line 13
    .line 14
    iget-wide v5, p1, Lbhg;->f:J

    .line 15
    .line 16
    iget-wide v7, p1, Lbhg;->g:J

    .line 17
    .line 18
    iget v9, p1, Lbhg;->h:I

    .line 19
    .line 20
    const v0, 0x30d5a

    .line 21
    .line 22
    .line 23
    invoke-static/range {v0 .. v9}, Ldoz;->u(ILjava/lang/String;Ljava/lang/String;JJJI)V

    .line 24
    .line 25
    .line 26
    return-void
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
.end method

.method public final H(Lbhh;)V
    .locals 10

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v1, p1, Lbhh;->c:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v2, p1, Lbhh;->d:Ljava/lang/String;

    .line 11
    .line 12
    iget-wide v3, p1, Lbhh;->e:J

    .line 13
    .line 14
    iget-wide v5, p1, Lbhh;->f:J

    .line 15
    .line 16
    iget-wide v7, p1, Lbhh;->g:J

    .line 17
    .line 18
    iget v9, p1, Lbhh;->h:I

    .line 19
    .line 20
    const v0, 0x30d5d

    .line 21
    .line 22
    .line 23
    invoke-static/range {v0 .. v9}, Ldoz;->u(ILjava/lang/String;Ljava/lang/String;JJJI)V

    .line 24
    .line 25
    .line 26
    return-void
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
.end method

.method public final I(Lbhi;)V
    .locals 10

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    iget-object v1, p1, Lbhi;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p1, Lbhi;->d:Ljava/lang/String;

    .line 10
    .line 11
    iget-wide v3, p1, Lbhi;->e:J

    .line 12
    .line 13
    iget-wide v5, p1, Lbhi;->f:J

    .line 14
    .line 15
    iget-wide v7, p1, Lbhi;->g:J

    .line 16
    .line 17
    iget p0, p1, Lbhi;->h:I

    .line 18
    .line 19
    invoke-static {p0}, Lmst;->b(I)Lmst;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-nez p0, :cond_0

    .line 24
    .line 25
    sget-object p0, Lmst;->a:Lmst;

    .line 26
    .line 27
    :cond_0
    const v0, 0x30d60

    .line 28
    .line 29
    .line 30
    iget v9, p0, Lmst;->f:I

    .line 31
    .line 32
    invoke-static/range {v0 .. v9}, Ldoz;->u(ILjava/lang/String;Ljava/lang/String;JJJI)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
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
.end method

.method public final J(Lbhj;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p0, p1, Lbhj;->c:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v0, p1, Lbhj;->d:Ljava/lang/String;

    .line 11
    .line 12
    iget-wide v1, p1, Lbhj;->e:J

    .line 13
    .line 14
    iget-wide v3, p1, Lbhj;->f:J

    .line 15
    .line 16
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    const v5, 0x30d51

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v5}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, p0}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v0}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, v1, v2}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v3, v4}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-static {p0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 46
    .line 47
    .line 48
    return-void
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

.method public final K(Lbhk;)V
    .locals 11

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v1, p1, Lbhk;->c:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v2, p1, Lbhk;->d:Ljava/lang/String;

    .line 11
    .line 12
    iget-wide v3, p1, Lbhk;->e:J

    .line 13
    .line 14
    iget-wide v5, p1, Lbhk;->f:J

    .line 15
    .line 16
    iget-wide v7, p1, Lbhk;->g:J

    .line 17
    .line 18
    iget-wide v9, p1, Lbhk;->h:J

    .line 19
    .line 20
    const v0, 0x30d56

    .line 21
    .line 22
    .line 23
    invoke-static/range {v0 .. v10}, Ldoz;->v(ILjava/lang/String;Ljava/lang/String;JJJJ)V

    .line 24
    .line 25
    .line 26
    return-void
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
.end method

.method public final L(Lbhl;)V
    .locals 11

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v1, p1, Lbhl;->c:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v2, p1, Lbhl;->d:Ljava/lang/String;

    .line 11
    .line 12
    iget-wide v3, p1, Lbhl;->e:J

    .line 13
    .line 14
    iget-wide v5, p1, Lbhl;->f:J

    .line 15
    .line 16
    iget-wide v7, p1, Lbhl;->g:J

    .line 17
    .line 18
    iget-wide v9, p1, Lbhl;->h:J

    .line 19
    .line 20
    const v0, 0x30d57

    .line 21
    .line 22
    .line 23
    invoke-static/range {v0 .. v10}, Ldoz;->v(ILjava/lang/String;Ljava/lang/String;JJJJ)V

    .line 24
    .line 25
    .line 26
    return-void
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
.end method

.method public final M(Lbhm;)V
    .locals 12

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p0, p1, Lbhm;->c:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v0, p1, Lbhm;->d:Ljava/lang/String;

    .line 11
    .line 12
    iget-wide v1, p1, Lbhm;->e:J

    .line 13
    .line 14
    iget-wide v3, p1, Lbhm;->f:J

    .line 15
    .line 16
    iget-wide v5, p1, Lbhm;->g:J

    .line 17
    .line 18
    iget-wide v7, p1, Lbhm;->h:J

    .line 19
    .line 20
    iget-wide v9, p1, Lbhm;->i:J

    .line 21
    .line 22
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const v11, 0x30d58

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, v11}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1, p0}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v1, v2}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, v3, v4}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v5, v6}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v7, v8}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v9, v10}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    invoke-static {p0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 61
    .line 62
    .line 63
    return-void
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final N(Lbhn;)V
    .locals 10

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_2

    .line 6
    .line 7
    iget-object p0, p1, Lbhn;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v0, p1, Lbhn;->d:Ljava/lang/String;

    .line 10
    .line 11
    iget-wide v1, p1, Lbhn;->e:J

    .line 12
    .line 13
    iget-wide v3, p1, Lbhn;->f:J

    .line 14
    .line 15
    iget-wide v5, p1, Lbhn;->g:J

    .line 16
    .line 17
    iget v7, p1, Lbhn;->h:I

    .line 18
    .line 19
    invoke-static {v7}, Lmss;->b(I)Lmss;

    .line 20
    .line 21
    .line 22
    move-result-object v7

    .line 23
    if-nez v7, :cond_0

    .line 24
    .line 25
    sget-object v7, Lmss;->a:Lmss;

    .line 26
    .line 27
    :cond_0
    iget p1, p1, Lbhn;->i:I

    .line 28
    .line 29
    invoke-static {p1}, Lmsq;->b(I)Lmsq;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-nez p1, :cond_1

    .line 34
    .line 35
    sget-object p1, Lmsq;->a:Lmsq;

    .line 36
    .line 37
    :cond_1
    iget v7, v7, Lmss;->k:I

    .line 38
    .line 39
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 40
    .line 41
    .line 42
    move-result-object v8

    .line 43
    const v9, 0x30d53

    .line 44
    .line 45
    .line 46
    invoke-virtual {v8, v9}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v8, p0}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v8, v0}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v8, v1, v2}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v8, v3, v4}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v8, v5, v6}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v8, v7}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 65
    .line 66
    .line 67
    iget p0, p1, Lmsq;->x:I

    .line 68
    .line 69
    invoke-virtual {v8, p0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v8}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v8}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    invoke-static {p0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 80
    .line 81
    .line 82
    :cond_2
    return-void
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

.method public final O(Lbho;)V
    .locals 10

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    iget-object v1, p1, Lbho;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p1, Lbho;->d:Ljava/lang/String;

    .line 10
    .line 11
    iget-wide v3, p1, Lbho;->e:J

    .line 12
    .line 13
    iget-wide v5, p1, Lbho;->f:J

    .line 14
    .line 15
    iget-wide v7, p1, Lbho;->g:J

    .line 16
    .line 17
    iget p0, p1, Lbho;->h:I

    .line 18
    .line 19
    invoke-static {p0}, Lmss;->b(I)Lmss;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    if-nez p0, :cond_0

    .line 24
    .line 25
    sget-object p0, Lmss;->a:Lmss;

    .line 26
    .line 27
    :cond_0
    const v0, 0x30d54

    .line 28
    .line 29
    .line 30
    iget v9, p0, Lmss;->k:I

    .line 31
    .line 32
    invoke-static/range {v0 .. v9}, Ldoz;->u(ILjava/lang/String;Ljava/lang/String;JJJI)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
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
.end method

.method public final P(Lbhp;)V
    .locals 11

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    iget-object p0, p1, Lbhp;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v0, p1, Lbhp;->d:Ljava/lang/String;

    .line 10
    .line 11
    iget-wide v1, p1, Lbhp;->e:J

    .line 12
    .line 13
    iget-wide v3, p1, Lbhp;->f:J

    .line 14
    .line 15
    iget-wide v5, p1, Lbhp;->g:J

    .line 16
    .line 17
    iget v7, p1, Lbhp;->h:I

    .line 18
    .line 19
    invoke-static {v7}, Lmss;->b(I)Lmss;

    .line 20
    .line 21
    .line 22
    move-result-object v7

    .line 23
    if-nez v7, :cond_0

    .line 24
    .line 25
    sget-object v7, Lmss;->a:Lmss;

    .line 26
    .line 27
    :cond_0
    iget-wide v8, p1, Lbhp;->i:J

    .line 28
    .line 29
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    const v10, 0x30d55

    .line 34
    .line 35
    .line 36
    invoke-virtual {p1, v10}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, p0}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v0}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v1, v2}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v3, v4}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, v5, v6}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 52
    .line 53
    .line 54
    iget p0, v7, Lmss;->k:I

    .line 55
    .line 56
    invoke-virtual {p1, p0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v8, v9}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {p1}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-static {p0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 70
    .line 71
    .line 72
    :cond_1
    return-void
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

.method public final Q(Lbhq;)V
    .locals 8

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p0, p1, Lbhq;->c:Ljava/lang/String;

    .line 9
    .line 10
    iget-object v0, p1, Lbhq;->d:Ljava/lang/String;

    .line 11
    .line 12
    iget-wide v1, p1, Lbhq;->e:J

    .line 13
    .line 14
    iget-wide v3, p1, Lbhq;->f:J

    .line 15
    .line 16
    iget-wide v5, p1, Lbhq;->g:J

    .line 17
    .line 18
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    const v7, 0x30d52

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1, v7}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, p0}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v1, v2}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v3, v4}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v5, v6}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    invoke-static {p0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 51
    .line 52
    .line 53
    return-void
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

.method public final R(Lbhs;)V
    .locals 14

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_3

    .line 6
    .line 7
    iget p0, p1, Lbhs;->c:I

    .line 8
    .line 9
    invoke-static {p0}, La;->C(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    const/4 v0, 0x1

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    move p0, v0

    .line 17
    :cond_0
    iget v1, p1, Lbhs;->d:I

    .line 18
    .line 19
    invoke-static {v1}, Lmyf;->b(I)Lmyf;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    sget-object v1, Lmyf;->a:Lmyf;

    .line 26
    .line 27
    :cond_1
    iget v2, p1, Lbhs;->e:I

    .line 28
    .line 29
    invoke-static {v2}, La;->B(I)I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_2

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    move v0, v2

    .line 37
    :goto_0
    iget v1, v1, Lmyf;->n:I

    .line 38
    .line 39
    add-int/lit8 p0, p0, -0x1

    .line 40
    .line 41
    iget-object v2, p1, Lbhs;->f:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v3, p1, Lbhs;->g:Ljava/lang/String;

    .line 44
    .line 45
    iget v4, p1, Lbhs;->h:I

    .line 46
    .line 47
    iget v5, p1, Lbhs;->i:I

    .line 48
    .line 49
    iget v6, p1, Lbhs;->j:I

    .line 50
    .line 51
    iget v7, p1, Lbhs;->k:I

    .line 52
    .line 53
    iget v8, p1, Lbhs;->l:I

    .line 54
    .line 55
    iget v9, p1, Lbhs;->m:I

    .line 56
    .line 57
    iget v10, p1, Lbhs;->n:I

    .line 58
    .line 59
    iget v11, p1, Lbhs;->o:I

    .line 60
    .line 61
    iget p1, p1, Lbhs;->p:I

    .line 62
    .line 63
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 64
    .line 65
    .line 66
    move-result-object v12

    .line 67
    const v13, 0x30d93

    .line 68
    .line 69
    .line 70
    invoke-virtual {v12, v13}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v12, p0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v12, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 77
    .line 78
    .line 79
    add-int/lit8 v0, v0, -0x1

    .line 80
    .line 81
    invoke-virtual {v12, v0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v12, v2}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v12, v3}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v12, v4}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v12, v5}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v12, v6}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {v12, v7}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v12, v8}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v12, v9}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 106
    .line 107
    .line 108
    invoke-virtual {v12, v10}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v12, v11}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v12, p1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v12}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v12}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    invoke-static {p0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 125
    .line 126
    .line 127
    :cond_3
    return-void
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

.method public final a(Lbht;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    iget-object p0, p1, Lbht;->c:Lbhz;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    sget-object p0, Lbhz;->a:Lbhz;

    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0}, Lmmh;->toByteArray()[B

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    const v0, 0x30d9c

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1, v0}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1, p0}, Landroid/util/StatsEvent$Builder;->writeByteArray([B)Landroid/util/StatsEvent$Builder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    invoke-static {p0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 38
    .line 39
    .line 40
    :cond_1
    return-void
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

.method public final b(Lbgh;)V
    .locals 14

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_6

    .line 6
    .line 7
    iget p0, p1, Lbgh;->c:I

    .line 8
    .line 9
    invoke-static {p0}, La;->B(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    const/4 v0, 0x1

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    move p0, v0

    .line 17
    :cond_0
    iget v1, p1, Lbgh;->d:I

    .line 18
    .line 19
    iget v2, p1, Lbgh;->e:I

    .line 20
    .line 21
    iget v3, p1, Lbgh;->f:I

    .line 22
    .line 23
    iget v4, p1, Lbgh;->g:F

    .line 24
    .line 25
    iget v5, p1, Lbgh;->h:I

    .line 26
    .line 27
    invoke-static {v5}, La;->A(I)I

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    if-nez v5, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    move v0, v5

    .line 35
    :goto_0
    iget v5, p1, Lbgh;->i:I

    .line 36
    .line 37
    invoke-static {v5}, Lbgg;->b(I)Lbgg;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    if-nez v5, :cond_2

    .line 42
    .line 43
    sget-object v5, Lbgg;->a:Lbgg;

    .line 44
    .line 45
    :cond_2
    iget v6, p1, Lbgh;->j:I

    .line 46
    .line 47
    invoke-static {v6}, Lbgf;->b(I)Lbgf;

    .line 48
    .line 49
    .line 50
    move-result-object v6

    .line 51
    if-nez v6, :cond_3

    .line 52
    .line 53
    sget-object v6, Lbgf;->a:Lbgf;

    .line 54
    .line 55
    :cond_3
    iget v7, p1, Lbgh;->k:I

    .line 56
    .line 57
    invoke-static {v7}, Lbgc;->b(I)Lbgc;

    .line 58
    .line 59
    .line 60
    move-result-object v7

    .line 61
    if-nez v7, :cond_4

    .line 62
    .line 63
    sget-object v7, Lbgc;->a:Lbgc;

    .line 64
    .line 65
    :cond_4
    iget v8, p1, Lbgh;->l:I

    .line 66
    .line 67
    iget v9, p1, Lbgh;->m:I

    .line 68
    .line 69
    iget v10, p1, Lbgh;->n:I

    .line 70
    .line 71
    invoke-static {v10}, Lbge;->b(I)Lbge;

    .line 72
    .line 73
    .line 74
    move-result-object v10

    .line 75
    if-nez v10, :cond_5

    .line 76
    .line 77
    sget-object v10, Lbge;->a:Lbge;

    .line 78
    .line 79
    :cond_5
    iget v7, v7, Lbgc;->s:I

    .line 80
    .line 81
    iget v6, v6, Lbgf;->m:I

    .line 82
    .line 83
    iget v5, v5, Lbgg;->e:I

    .line 84
    .line 85
    add-int/lit8 v0, v0, -0x1

    .line 86
    .line 87
    add-int/lit8 p0, p0, -0x1

    .line 88
    .line 89
    iget-boolean v11, p1, Lbgh;->o:Z

    .line 90
    .line 91
    iget p1, p1, Lbgh;->p:I

    .line 92
    .line 93
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 94
    .line 95
    .line 96
    move-result-object v12

    .line 97
    const v13, 0x30d4f

    .line 98
    .line 99
    .line 100
    invoke-virtual {v12, v13}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 101
    .line 102
    .line 103
    invoke-virtual {v12, p0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v12, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v12, v2}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v12, v3}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v12, v4}, Landroid/util/StatsEvent$Builder;->writeFloat(F)Landroid/util/StatsEvent$Builder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v12, v0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v12, v5}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v12, v6}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v12, v7}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v12, v8}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v12, v9}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 134
    .line 135
    .line 136
    iget p0, v10, Lbge;->e:I

    .line 137
    .line 138
    invoke-virtual {v12, p0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v12, v11}, Landroid/util/StatsEvent$Builder;->writeBoolean(Z)Landroid/util/StatsEvent$Builder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v12, p1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v12}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 148
    .line 149
    .line 150
    invoke-virtual {v12}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 151
    .line 152
    .line 153
    move-result-object p0

    .line 154
    invoke-static {p0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 155
    .line 156
    .line 157
    :cond_6
    return-void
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

.method public final c(Lbgi;)V
    .locals 16

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    invoke-direct/range {p0 .. p0}, Legs;->S()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_8

    .line 8
    .line 9
    iget v1, v0, Lbgi;->c:I

    .line 10
    .line 11
    iget-boolean v2, v0, Lbgi;->d:Z

    .line 12
    .line 13
    iget v3, v0, Lbgi;->e:I

    .line 14
    .line 15
    invoke-static {v3}, Ldor;->A(I)I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    const/4 v3, 0x1

    .line 22
    :cond_0
    iget-object v5, v0, Lbgi;->f:Lbhr;

    .line 23
    .line 24
    if-nez v5, :cond_1

    .line 25
    .line 26
    sget-object v5, Lbhr;->a:Lbhr;

    .line 27
    .line 28
    :cond_1
    invoke-virtual {v5}, Lmmh;->toByteArray()[B

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    iget-object v6, v0, Lbgi;->g:Lbhr;

    .line 33
    .line 34
    if-nez v6, :cond_2

    .line 35
    .line 36
    sget-object v6, Lbhr;->a:Lbhr;

    .line 37
    .line 38
    :cond_2
    invoke-virtual {v6}, Lmmh;->toByteArray()[B

    .line 39
    .line 40
    .line 41
    move-result-object v6

    .line 42
    iget-object v7, v0, Lbgi;->h:Lbhr;

    .line 43
    .line 44
    if-nez v7, :cond_3

    .line 45
    .line 46
    sget-object v7, Lbhr;->a:Lbhr;

    .line 47
    .line 48
    :cond_3
    invoke-virtual {v7}, Lmmh;->toByteArray()[B

    .line 49
    .line 50
    .line 51
    move-result-object v7

    .line 52
    iget-object v8, v0, Lbgi;->i:Lbhr;

    .line 53
    .line 54
    if-nez v8, :cond_4

    .line 55
    .line 56
    sget-object v8, Lbhr;->a:Lbhr;

    .line 57
    .line 58
    :cond_4
    invoke-virtual {v8}, Lmmh;->toByteArray()[B

    .line 59
    .line 60
    .line 61
    move-result-object v8

    .line 62
    iget v9, v0, Lbgi;->j:I

    .line 63
    .line 64
    iget v10, v0, Lbgi;->k:I

    .line 65
    .line 66
    iget v11, v0, Lbgi;->l:I

    .line 67
    .line 68
    invoke-static {v11}, Ldor;->A(I)I

    .line 69
    .line 70
    .line 71
    move-result v11

    .line 72
    if-nez v11, :cond_5

    .line 73
    .line 74
    const/4 v11, 0x1

    .line 75
    :cond_5
    iget v12, v0, Lbgi;->m:I

    .line 76
    .line 77
    invoke-static {v12}, Ldor;->A(I)I

    .line 78
    .line 79
    .line 80
    move-result v12

    .line 81
    if-nez v12, :cond_6

    .line 82
    .line 83
    const/4 v12, 0x1

    .line 84
    :cond_6
    iget v13, v0, Lbgi;->n:I

    .line 85
    .line 86
    invoke-static {v13}, Lgkb;->g(I)I

    .line 87
    .line 88
    .line 89
    move-result v13

    .line 90
    if-nez v13, :cond_7

    .line 91
    .line 92
    const/4 v13, 0x1

    .line 93
    :cond_7
    add-int/lit8 v12, v12, -0x1

    .line 94
    .line 95
    add-int/lit8 v11, v11, -0x1

    .line 96
    .line 97
    add-int/lit8 v3, v3, -0x1

    .line 98
    .line 99
    iget v14, v0, Lbgi;->o:I

    .line 100
    .line 101
    iget v15, v0, Lbgi;->p:I

    .line 102
    .line 103
    iget v0, v0, Lbgi;->q:I

    .line 104
    .line 105
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 106
    .line 107
    .line 108
    move-result-object v4

    .line 109
    move/from16 p1, v0

    .line 110
    .line 111
    const v0, 0x30d81

    .line 112
    .line 113
    .line 114
    invoke-virtual {v4, v0}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 115
    .line 116
    .line 117
    invoke-virtual {v4, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v4, v2}, Landroid/util/StatsEvent$Builder;->writeBoolean(Z)Landroid/util/StatsEvent$Builder;

    .line 121
    .line 122
    .line 123
    invoke-virtual {v4, v3}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v4, v5}, Landroid/util/StatsEvent$Builder;->writeByteArray([B)Landroid/util/StatsEvent$Builder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v4, v6}, Landroid/util/StatsEvent$Builder;->writeByteArray([B)Landroid/util/StatsEvent$Builder;

    .line 130
    .line 131
    .line 132
    invoke-virtual {v4, v7}, Landroid/util/StatsEvent$Builder;->writeByteArray([B)Landroid/util/StatsEvent$Builder;

    .line 133
    .line 134
    .line 135
    invoke-virtual {v4, v8}, Landroid/util/StatsEvent$Builder;->writeByteArray([B)Landroid/util/StatsEvent$Builder;

    .line 136
    .line 137
    .line 138
    invoke-virtual {v4, v9}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 139
    .line 140
    .line 141
    invoke-virtual {v4, v10}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v4, v11}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 145
    .line 146
    .line 147
    invoke-virtual {v4, v12}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 148
    .line 149
    .line 150
    add-int/lit8 v13, v13, -0x1

    .line 151
    .line 152
    invoke-virtual {v4, v13}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 153
    .line 154
    .line 155
    invoke-virtual {v4, v14}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 156
    .line 157
    .line 158
    const/4 v0, 0x1

    .line 159
    invoke-virtual {v4, v0, v0}, Landroid/util/StatsEvent$Builder;->addBooleanAnnotation(BZ)Landroid/util/StatsEvent$Builder;

    .line 160
    .line 161
    .line 162
    invoke-virtual {v4, v15}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 163
    .line 164
    .line 165
    move/from16 v1, p1

    .line 166
    .line 167
    invoke-virtual {v4, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 168
    .line 169
    .line 170
    invoke-virtual {v4, v0, v0}, Landroid/util/StatsEvent$Builder;->addBooleanAnnotation(BZ)Landroid/util/StatsEvent$Builder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v4}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v4}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-static {v0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 181
    .line 182
    .line 183
    :cond_8
    return-void
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
.end method

.method public final d(Lbgj;)V
    .locals 27

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    invoke-direct/range {p0 .. p0}, Legs;->S()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget v1, v0, Lbgj;->c:I

    .line 11
    .line 12
    iget v2, v0, Lbgj;->d:I

    .line 13
    .line 14
    iget v3, v0, Lbgj;->e:I

    .line 15
    .line 16
    iget v4, v0, Lbgj;->f:I

    .line 17
    .line 18
    iget v5, v0, Lbgj;->g:I

    .line 19
    .line 20
    iget v6, v0, Lbgj;->h:I

    .line 21
    .line 22
    iget-wide v7, v0, Lbgj;->i:J

    .line 23
    .line 24
    iget v9, v0, Lbgj;->j:I

    .line 25
    .line 26
    iget v10, v0, Lbgj;->k:I

    .line 27
    .line 28
    iget v11, v0, Lbgj;->l:I

    .line 29
    .line 30
    iget v12, v0, Lbgj;->m:F

    .line 31
    .line 32
    iget v13, v0, Lbgj;->n:F

    .line 33
    .line 34
    iget v14, v0, Lbgj;->o:I

    .line 35
    .line 36
    iget-boolean v15, v0, Lbgj;->p:Z

    .line 37
    .line 38
    move/from16 p0, v15

    .line 39
    .line 40
    iget v15, v0, Lbgj;->q:F

    .line 41
    .line 42
    move/from16 v16, v15

    .line 43
    .line 44
    iget v15, v0, Lbgj;->r:F

    .line 45
    .line 46
    move/from16 v17, v15

    .line 47
    .line 48
    iget v15, v0, Lbgj;->s:F

    .line 49
    .line 50
    move/from16 v18, v15

    .line 51
    .line 52
    iget v15, v0, Lbgj;->t:F

    .line 53
    .line 54
    move/from16 v19, v15

    .line 55
    .line 56
    iget v15, v0, Lbgj;->u:I

    .line 57
    .line 58
    move/from16 v20, v15

    .line 59
    .line 60
    iget v15, v0, Lbgj;->v:I

    .line 61
    .line 62
    move/from16 v21, v15

    .line 63
    .line 64
    iget v15, v0, Lbgj;->w:I

    .line 65
    .line 66
    move/from16 v22, v15

    .line 67
    .line 68
    iget-boolean v15, v0, Lbgj;->x:Z

    .line 69
    .line 70
    move/from16 v23, v15

    .line 71
    .line 72
    iget-boolean v15, v0, Lbgj;->y:Z

    .line 73
    .line 74
    move/from16 v24, v15

    .line 75
    .line 76
    iget-boolean v15, v0, Lbgj;->z:Z

    .line 77
    .line 78
    move/from16 v25, v15

    .line 79
    .line 80
    iget-boolean v15, v0, Lbgj;->A:Z

    .line 81
    .line 82
    iget v0, v0, Lbgj;->B:F

    .line 83
    .line 84
    move/from16 p1, v0

    .line 85
    .line 86
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    move/from16 v26, v15

    .line 91
    .line 92
    const v15, 0x30d41

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, v15}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 99
    .line 100
    .line 101
    invoke-virtual {v0, v2}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v0, v3}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 105
    .line 106
    .line 107
    invoke-virtual {v0, v4}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 108
    .line 109
    .line 110
    invoke-virtual {v0, v5}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v6}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 114
    .line 115
    .line 116
    invoke-virtual {v0, v7, v8}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v0, v9}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 120
    .line 121
    .line 122
    invoke-virtual {v0, v10}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v0, v11}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0, v12}, Landroid/util/StatsEvent$Builder;->writeFloat(F)Landroid/util/StatsEvent$Builder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v0, v13}, Landroid/util/StatsEvent$Builder;->writeFloat(F)Landroid/util/StatsEvent$Builder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v0, v14}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 135
    .line 136
    .line 137
    move/from16 v1, p0

    .line 138
    .line 139
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeBoolean(Z)Landroid/util/StatsEvent$Builder;

    .line 140
    .line 141
    .line 142
    move/from16 v1, v16

    .line 143
    .line 144
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeFloat(F)Landroid/util/StatsEvent$Builder;

    .line 145
    .line 146
    .line 147
    move/from16 v1, v17

    .line 148
    .line 149
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeFloat(F)Landroid/util/StatsEvent$Builder;

    .line 150
    .line 151
    .line 152
    move/from16 v1, v18

    .line 153
    .line 154
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeFloat(F)Landroid/util/StatsEvent$Builder;

    .line 155
    .line 156
    .line 157
    move/from16 v1, v19

    .line 158
    .line 159
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeFloat(F)Landroid/util/StatsEvent$Builder;

    .line 160
    .line 161
    .line 162
    move/from16 v1, v20

    .line 163
    .line 164
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 165
    .line 166
    .line 167
    move/from16 v1, v21

    .line 168
    .line 169
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 170
    .line 171
    .line 172
    move/from16 v1, v22

    .line 173
    .line 174
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 175
    .line 176
    .line 177
    move/from16 v1, v23

    .line 178
    .line 179
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeBoolean(Z)Landroid/util/StatsEvent$Builder;

    .line 180
    .line 181
    .line 182
    move/from16 v1, v24

    .line 183
    .line 184
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeBoolean(Z)Landroid/util/StatsEvent$Builder;

    .line 185
    .line 186
    .line 187
    move/from16 v1, v25

    .line 188
    .line 189
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeBoolean(Z)Landroid/util/StatsEvent$Builder;

    .line 190
    .line 191
    .line 192
    move/from16 v1, v26

    .line 193
    .line 194
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeBoolean(Z)Landroid/util/StatsEvent$Builder;

    .line 195
    .line 196
    .line 197
    move/from16 v1, p1

    .line 198
    .line 199
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeFloat(F)Landroid/util/StatsEvent$Builder;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v0}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 203
    .line 204
    .line 205
    invoke-virtual {v0}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 206
    .line 207
    .line 208
    move-result-object v0

    .line 209
    invoke-static {v0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 210
    .line 211
    .line 212
    return-void
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
.end method

.method public final e(Lbhu;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    iget p0, p1, Lbhu;->c:I

    .line 8
    .line 9
    invoke-static {p0}, La;->C(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    :cond_0
    add-int/lit8 p0, p0, -0x1

    .line 17
    .line 18
    const p1, 0x30da2

    .line 19
    .line 20
    .line 21
    invoke-static {p1, p0}, Ldoz;->r(II)V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
    .line 25
.end method

.method public final f(Lbhv;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_2

    .line 6
    .line 7
    iget p0, p1, Lbhv;->c:I

    .line 8
    .line 9
    invoke-static {p0}, Lmic;->N(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    const/4 v0, 0x1

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    move p0, v0

    .line 17
    :cond_0
    iget v1, p1, Lbhv;->d:I

    .line 18
    .line 19
    invoke-static {v1}, La;->B(I)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    move v0, v1

    .line 27
    :goto_0
    add-int/lit8 p0, p0, -0x1

    .line 28
    .line 29
    iget-object p1, p1, Lbhv;->e:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    const v2, 0x30d98

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1, p0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 42
    .line 43
    .line 44
    add-int/lit8 v0, v0, -0x1

    .line 45
    .line 46
    invoke-virtual {v1, v0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, p1}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v1}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-static {p0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 60
    .line 61
    .line 62
    :cond_2
    return-void
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final g(Lbhw;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    iget p0, p1, Lbhw;->c:I

    .line 8
    .line 9
    invoke-static {p0}, Ldor;->D(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    :cond_0
    add-int/lit8 p0, p0, -0x1

    .line 17
    .line 18
    const p1, 0x30d97

    .line 19
    .line 20
    .line 21
    invoke-static {p1, p0}, Ldoz;->r(II)V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
    .line 25
.end method

.method public final h(Lbhx;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_2

    .line 6
    .line 7
    iget p0, p1, Lbhx;->c:I

    .line 8
    .line 9
    invoke-static {p0}, Ldor;->B(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    const/4 v0, 0x1

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    move p0, v0

    .line 17
    :cond_0
    iget p1, p1, Lbhx;->d:I

    .line 18
    .line 19
    invoke-static {p1}, Lmic;->M(I)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-nez p1, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    move v0, p1

    .line 27
    :goto_0
    add-int/lit8 p0, p0, -0x1

    .line 28
    .line 29
    add-int/lit8 v0, v0, -0x1

    .line 30
    .line 31
    const p1, 0x30d99

    .line 32
    .line 33
    .line 34
    invoke-static {p1, p0, v0}, Ldoz;->s(III)V

    .line 35
    .line 36
    .line 37
    :cond_2
    return-void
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
.end method

.method public final i(Lbhy;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    iget p0, p1, Lbhy;->c:I

    .line 8
    .line 9
    invoke-static {p0}, Lmry;->b(I)Lmry;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    sget-object p0, Lmry;->a:Lmry;

    .line 16
    .line 17
    :cond_0
    iget p1, p1, Lbhy;->d:I

    .line 18
    .line 19
    const v0, 0x30d9a

    .line 20
    .line 21
    .line 22
    iget p0, p0, Lmry;->m:I

    .line 23
    .line 24
    invoke-static {v0, p0, p1}, Ldoz;->s(III)V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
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
.end method

.method public final j(Lbgk;)V
    .locals 7

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_3

    .line 6
    .line 7
    iget p0, p1, Lbgk;->c:I

    .line 8
    .line 9
    invoke-static {p0}, La;->C(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    const/4 v0, 0x1

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    move p0, v0

    .line 17
    :cond_0
    iget v1, p1, Lbgk;->d:I

    .line 18
    .line 19
    invoke-static {v1}, Lmyf;->b(I)Lmyf;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    sget-object v1, Lmyf;->a:Lmyf;

    .line 26
    .line 27
    :cond_1
    iget v2, p1, Lbgk;->e:I

    .line 28
    .line 29
    invoke-static {v2}, Lgbt;->b(I)I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    if-nez v2, :cond_2

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    move v0, v2

    .line 37
    :goto_0
    iget v1, v1, Lmyf;->n:I

    .line 38
    .line 39
    add-int/lit8 p0, p0, -0x1

    .line 40
    .line 41
    iget-object v2, p1, Lbgk;->f:Ljava/lang/String;

    .line 42
    .line 43
    iget-wide v3, p1, Lbgk;->g:J

    .line 44
    .line 45
    iget p1, p1, Lbgk;->h:I

    .line 46
    .line 47
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    const v6, 0x30d92

    .line 52
    .line 53
    .line 54
    invoke-virtual {v5, v6}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 55
    .line 56
    .line 57
    invoke-virtual {v5, p0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v5, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 61
    .line 62
    .line 63
    add-int/lit8 v0, v0, -0x1

    .line 64
    .line 65
    invoke-virtual {v5, v0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v5, v2}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {v5, v3, v4}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v5, p1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v5}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v5}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-static {p0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 85
    .line 86
    .line 87
    :cond_3
    return-void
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

.method public final k(Lbgl;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_2

    .line 6
    .line 7
    iget p0, p1, Lbgl;->c:I

    .line 8
    .line 9
    invoke-static {p0}, La;->E(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    :cond_0
    iget v0, p1, Lbgl;->d:I

    .line 17
    .line 18
    invoke-static {v0}, Lnav;->b(I)Lnav;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    sget-object v0, Lnav;->a:Lnav;

    .line 25
    .line 26
    :cond_1
    add-int/lit8 p0, p0, -0x1

    .line 27
    .line 28
    iget-wide v1, p1, Lbgl;->e:J

    .line 29
    .line 30
    iget p1, v0, Lnav;->f:I

    .line 31
    .line 32
    const v0, 0x30d91

    .line 33
    .line 34
    .line 35
    invoke-static {v0, p0, p1, v1, v2}, Ldoz;->t(IIIJ)V

    .line 36
    .line 37
    .line 38
    :cond_2
    return-void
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
.end method

.method public final l(Lbgm;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_2

    .line 6
    .line 7
    iget p0, p1, Lbgm;->c:I

    .line 8
    .line 9
    invoke-static {p0}, La;->C(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    const/4 v0, 0x1

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    move p0, v0

    .line 17
    :cond_0
    iget v1, p1, Lbgm;->d:I

    .line 18
    .line 19
    invoke-static {v1}, La;->C(I)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-nez v1, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    move v0, v1

    .line 27
    :goto_0
    add-int/lit8 p0, p0, -0x1

    .line 28
    .line 29
    iget-wide v1, p1, Lbgm;->e:J

    .line 30
    .line 31
    add-int/lit8 v0, v0, -0x1

    .line 32
    .line 33
    const p1, 0x30d77

    .line 34
    .line 35
    .line 36
    invoke-static {p1, p0, v0, v1, v2}, Ldoz;->t(IIIJ)V

    .line 37
    .line 38
    .line 39
    :cond_2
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

.method public final m(Lbgn;)V
    .locals 25

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    invoke-direct/range {p0 .. p0}, Legs;->S()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_5

    .line 8
    .line 9
    iget-wide v1, v0, Lbgn;->c:J

    .line 10
    .line 11
    iget-object v3, v0, Lbgn;->d:Ljava/lang/String;

    .line 12
    .line 13
    iget v4, v0, Lbgn;->e:I

    .line 14
    .line 15
    invoke-static {v4}, Lmsi;->b(I)Lmsi;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    if-nez v4, :cond_0

    .line 20
    .line 21
    sget-object v4, Lmsi;->a:Lmsi;

    .line 22
    .line 23
    :cond_0
    iget v5, v0, Lbgn;->f:I

    .line 24
    .line 25
    invoke-static {v5}, Lmrt;->b(I)Lmrt;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    if-nez v5, :cond_1

    .line 30
    .line 31
    sget-object v5, Lmrt;->a:Lmrt;

    .line 32
    .line 33
    :cond_1
    iget-boolean v6, v0, Lbgn;->g:Z

    .line 34
    .line 35
    iget-wide v7, v0, Lbgn;->h:J

    .line 36
    .line 37
    iget v9, v0, Lbgn;->i:I

    .line 38
    .line 39
    invoke-static {v9}, Lmrv;->b(I)Lmrv;

    .line 40
    .line 41
    .line 42
    move-result-object v9

    .line 43
    if-nez v9, :cond_2

    .line 44
    .line 45
    sget-object v9, Lmrv;->a:Lmrv;

    .line 46
    .line 47
    :cond_2
    iget v10, v0, Lbgn;->j:I

    .line 48
    .line 49
    iget v11, v0, Lbgn;->k:I

    .line 50
    .line 51
    iget v12, v0, Lbgn;->l:I

    .line 52
    .line 53
    invoke-static {v12}, Lmic;->N(I)I

    .line 54
    .line 55
    .line 56
    move-result v12

    .line 57
    if-nez v12, :cond_3

    .line 58
    .line 59
    const/4 v12, 0x1

    .line 60
    :cond_3
    iget v13, v0, Lbgn;->m:I

    .line 61
    .line 62
    invoke-static {v13}, Lgbe;->b(I)Lgbe;

    .line 63
    .line 64
    .line 65
    move-result-object v13

    .line 66
    if-nez v13, :cond_4

    .line 67
    .line 68
    sget-object v13, Lgbe;->a:Lgbe;

    .line 69
    .line 70
    :cond_4
    add-int/lit8 v12, v12, -0x1

    .line 71
    .line 72
    iget v9, v9, Lmrv;->g:I

    .line 73
    .line 74
    iget v5, v5, Lmrt;->k:I

    .line 75
    .line 76
    iget v4, v4, Lmsi;->W:I

    .line 77
    .line 78
    iget-wide v14, v0, Lbgn;->n:J

    .line 79
    .line 80
    move-wide/from16 v16, v14

    .line 81
    .line 82
    iget-boolean v14, v0, Lbgn;->o:Z

    .line 83
    .line 84
    iget-boolean v15, v0, Lbgn;->p:Z

    .line 85
    .line 86
    move/from16 p0, v14

    .line 87
    .line 88
    move/from16 v18, v15

    .line 89
    .line 90
    iget-wide v14, v0, Lbgn;->q:J

    .line 91
    .line 92
    move-wide/from16 v19, v14

    .line 93
    .line 94
    iget-wide v14, v0, Lbgn;->r:J

    .line 95
    .line 96
    move-wide/from16 v21, v14

    .line 97
    .line 98
    iget-wide v14, v0, Lbgn;->s:J

    .line 99
    .line 100
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    move-wide/from16 v23, v14

    .line 105
    .line 106
    const v14, 0x30d44

    .line 107
    .line 108
    .line 109
    invoke-virtual {v0, v14}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0, v1, v2}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v0, v3}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v0, v4}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v5}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0, v6}, Landroid/util/StatsEvent$Builder;->writeBoolean(Z)Landroid/util/StatsEvent$Builder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, v7, v8}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0, v9}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0, v10}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0, v11}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v0, v12}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 140
    .line 141
    .line 142
    iget v1, v13, Lgbe;->B:I

    .line 143
    .line 144
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 145
    .line 146
    .line 147
    move-wide/from16 v1, v16

    .line 148
    .line 149
    invoke-virtual {v0, v1, v2}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 150
    .line 151
    .line 152
    move/from16 v1, p0

    .line 153
    .line 154
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeBoolean(Z)Landroid/util/StatsEvent$Builder;

    .line 155
    .line 156
    .line 157
    move/from16 v1, v18

    .line 158
    .line 159
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeBoolean(Z)Landroid/util/StatsEvent$Builder;

    .line 160
    .line 161
    .line 162
    move-wide/from16 v1, v19

    .line 163
    .line 164
    invoke-virtual {v0, v1, v2}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 165
    .line 166
    .line 167
    move-wide/from16 v1, v21

    .line 168
    .line 169
    invoke-virtual {v0, v1, v2}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 170
    .line 171
    .line 172
    move-wide/from16 v1, v23

    .line 173
    .line 174
    invoke-virtual {v0, v1, v2}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 175
    .line 176
    .line 177
    invoke-virtual {v0}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v0}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    invoke-static {v0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 185
    .line 186
    .line 187
    :cond_5
    return-void
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
.end method

.method public final n(Lbgo;)V
    .locals 29

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    invoke-direct/range {p0 .. p0}, Legs;->S()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_4

    .line 8
    .line 9
    iget v1, v0, Lbgo;->c:I

    .line 10
    .line 11
    iget-wide v2, v0, Lbgo;->d:J

    .line 12
    .line 13
    iget-object v4, v0, Lbgo;->e:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v5, v0, Lbgo;->f:Ljava/lang/String;

    .line 16
    .line 17
    iget v6, v0, Lbgo;->g:I

    .line 18
    .line 19
    invoke-static {v6}, Lmsh;->b(I)Lmsh;

    .line 20
    .line 21
    .line 22
    move-result-object v6

    .line 23
    if-nez v6, :cond_0

    .line 24
    .line 25
    sget-object v6, Lmsh;->a:Lmsh;

    .line 26
    .line 27
    :cond_0
    iget-wide v7, v0, Lbgo;->h:J

    .line 28
    .line 29
    iget-wide v9, v0, Lbgo;->i:J

    .line 30
    .line 31
    iget v11, v0, Lbgo;->j:I

    .line 32
    .line 33
    invoke-static {v11}, Lmsf;->b(I)Lmsf;

    .line 34
    .line 35
    .line 36
    move-result-object v11

    .line 37
    if-nez v11, :cond_1

    .line 38
    .line 39
    sget-object v11, Lmsf;->a:Lmsf;

    .line 40
    .line 41
    :cond_1
    iget v12, v0, Lbgo;->k:I

    .line 42
    .line 43
    invoke-static {v12}, Lmsf;->b(I)Lmsf;

    .line 44
    .line 45
    .line 46
    move-result-object v12

    .line 47
    if-nez v12, :cond_2

    .line 48
    .line 49
    sget-object v12, Lmsf;->a:Lmsf;

    .line 50
    .line 51
    :cond_2
    iget-wide v13, v0, Lbgo;->l:J

    .line 52
    .line 53
    move-wide v15, v13

    .line 54
    iget-wide v13, v0, Lbgo;->m:J

    .line 55
    .line 56
    move-wide/from16 v17, v13

    .line 57
    .line 58
    iget-wide v13, v0, Lbgo;->n:J

    .line 59
    .line 60
    move-wide/from16 v19, v13

    .line 61
    .line 62
    iget-wide v13, v0, Lbgo;->o:J

    .line 63
    .line 64
    move-wide/from16 v21, v13

    .line 65
    .line 66
    iget-wide v13, v0, Lbgo;->p:J

    .line 67
    .line 68
    move-wide/from16 v23, v13

    .line 69
    .line 70
    iget-wide v13, v0, Lbgo;->q:J

    .line 71
    .line 72
    move-wide/from16 v25, v13

    .line 73
    .line 74
    iget-wide v13, v0, Lbgo;->r:J

    .line 75
    .line 76
    iget v0, v0, Lbgo;->s:I

    .line 77
    .line 78
    invoke-static {v0}, Lmsf;->b(I)Lmsf;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    if-nez v0, :cond_3

    .line 83
    .line 84
    sget-object v0, Lmsf;->a:Lmsf;

    .line 85
    .line 86
    :cond_3
    iget v12, v12, Lmsf;->p:I

    .line 87
    .line 88
    iget v11, v11, Lmsf;->p:I

    .line 89
    .line 90
    iget v6, v6, Lmsh;->h:I

    .line 91
    .line 92
    move-wide/from16 v27, v15

    .line 93
    .line 94
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 95
    .line 96
    .line 97
    move-result-object v15

    .line 98
    move-object/from16 v16, v0

    .line 99
    .line 100
    const v0, 0x30d43

    .line 101
    .line 102
    .line 103
    invoke-virtual {v15, v0}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 104
    .line 105
    .line 106
    invoke-virtual {v15, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v15, v2, v3}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v15, v4}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {v15, v5}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {v15, v6}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 119
    .line 120
    .line 121
    invoke-virtual {v15, v7, v8}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v15, v9, v10}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 125
    .line 126
    .line 127
    invoke-virtual {v15, v11}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 128
    .line 129
    .line 130
    invoke-virtual {v15, v12}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 131
    .line 132
    .line 133
    move-wide/from16 v0, v27

    .line 134
    .line 135
    invoke-virtual {v15, v0, v1}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 136
    .line 137
    .line 138
    move-wide/from16 v0, v17

    .line 139
    .line 140
    invoke-virtual {v15, v0, v1}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 141
    .line 142
    .line 143
    move-wide/from16 v0, v19

    .line 144
    .line 145
    invoke-virtual {v15, v0, v1}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 146
    .line 147
    .line 148
    move-wide/from16 v0, v21

    .line 149
    .line 150
    invoke-virtual {v15, v0, v1}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 151
    .line 152
    .line 153
    move-wide/from16 v0, v23

    .line 154
    .line 155
    invoke-virtual {v15, v0, v1}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 156
    .line 157
    .line 158
    move-wide/from16 v0, v25

    .line 159
    .line 160
    invoke-virtual {v15, v0, v1}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v15, v13, v14}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 164
    .line 165
    .line 166
    move-object/from16 v0, v16

    .line 167
    .line 168
    iget v0, v0, Lmsf;->p:I

    .line 169
    .line 170
    invoke-virtual {v15, v0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v15}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 174
    .line 175
    .line 176
    invoke-virtual {v15}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-static {v0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 181
    .line 182
    .line 183
    :cond_4
    return-void
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
.end method

.method public final o(Lbib;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_4

    .line 6
    .line 7
    iget p0, p1, Lbib;->c:I

    .line 8
    .line 9
    invoke-static {p0}, Lmrw;->b(I)Lmrw;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    sget-object p0, Lmrw;->a:Lmrw;

    .line 16
    .line 17
    :cond_0
    iget v0, p1, Lbib;->d:I

    .line 18
    .line 19
    invoke-static {v0}, Ldor;->z(I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v1, 0x1

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    move v0, v1

    .line 27
    :cond_1
    iget-object v2, p1, Lbib;->e:Ljava/lang/String;

    .line 28
    .line 29
    iget v3, p1, Lbib;->f:I

    .line 30
    .line 31
    invoke-static {v3}, Ldor;->B(I)I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    if-nez v3, :cond_2

    .line 36
    .line 37
    move v3, v1

    .line 38
    :cond_2
    iget p1, p1, Lbib;->g:I

    .line 39
    .line 40
    invoke-static {p1}, Ldor;->J(I)I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    if-nez p1, :cond_3

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_3
    move v1, p1

    .line 48
    :goto_0
    add-int/lit8 v3, v3, -0x1

    .line 49
    .line 50
    add-int/lit8 v0, v0, -0x1

    .line 51
    .line 52
    iget p0, p0, Lmrw;->i:I

    .line 53
    .line 54
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    const v4, 0x30d46

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v4}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {p1, p0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v2}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, v3}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 74
    .line 75
    .line 76
    add-int/lit8 v1, v1, -0x1

    .line 77
    .line 78
    invoke-virtual {p1, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {p1}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    invoke-static {p0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 89
    .line 90
    .line 91
    :cond_4
    return-void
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

.method public final p(Lbic;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-object p0, p1, Lbic;->c:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const v0, 0x30d7f

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, v0}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, p0}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-static {p0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 31
    .line 32
    .line 33
    return-void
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
.end method

.method public final q(Lbih;)V
    .locals 42

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    invoke-direct/range {p0 .. p0}, Legs;->S()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_9

    .line 8
    .line 9
    iget v1, v0, Lbih;->d:I

    .line 10
    .line 11
    invoke-static {v1}, Lmic;->N(I)I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    :cond_0
    iget-object v3, v0, Lbih;->e:Ljava/lang/String;

    .line 19
    .line 20
    iget v4, v0, Lbih;->f:I

    .line 21
    .line 22
    invoke-static {v4}, Ldor;->z(I)I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-nez v4, :cond_1

    .line 27
    .line 28
    const/4 v4, 0x1

    .line 29
    :cond_1
    iget v5, v0, Lbih;->g:I

    .line 30
    .line 31
    iget v6, v0, Lbih;->h:I

    .line 32
    .line 33
    iget v7, v0, Lbih;->i:I

    .line 34
    .line 35
    iget v8, v0, Lbih;->j:I

    .line 36
    .line 37
    iget v9, v0, Lbih;->k:I

    .line 38
    .line 39
    iget v10, v0, Lbih;->l:I

    .line 40
    .line 41
    invoke-static {v10}, La;->C(I)I

    .line 42
    .line 43
    .line 44
    move-result v10

    .line 45
    if-nez v10, :cond_2

    .line 46
    .line 47
    const/4 v10, 0x1

    .line 48
    :cond_2
    iget v11, v0, Lbih;->m:I

    .line 49
    .line 50
    invoke-static {v11}, La;->C(I)I

    .line 51
    .line 52
    .line 53
    move-result v11

    .line 54
    if-nez v11, :cond_3

    .line 55
    .line 56
    const/4 v11, 0x1

    .line 57
    :cond_3
    iget v12, v0, Lbih;->n:I

    .line 58
    .line 59
    invoke-static {v12}, Ldor;->A(I)I

    .line 60
    .line 61
    .line 62
    move-result v12

    .line 63
    if-nez v12, :cond_4

    .line 64
    .line 65
    const/4 v12, 0x1

    .line 66
    :cond_4
    iget-wide v13, v0, Lbih;->o:J

    .line 67
    .line 68
    iget v15, v0, Lbih;->p:I

    .line 69
    .line 70
    iget-object v2, v0, Lbih;->q:Ljava/lang/String;

    .line 71
    .line 72
    move-object/from16 v16, v2

    .line 73
    .line 74
    iget-object v2, v0, Lbih;->r:Ljava/lang/String;

    .line 75
    .line 76
    move-object/from16 v17, v2

    .line 77
    .line 78
    iget v2, v0, Lbih;->s:I

    .line 79
    .line 80
    move/from16 v18, v2

    .line 81
    .line 82
    iget v2, v0, Lbih;->t:I

    .line 83
    .line 84
    move/from16 v19, v2

    .line 85
    .line 86
    iget-object v2, v0, Lbih;->u:Ljava/lang/String;

    .line 87
    .line 88
    move-object/from16 v20, v2

    .line 89
    .line 90
    iget-boolean v2, v0, Lbih;->v:Z

    .line 91
    .line 92
    move/from16 v21, v2

    .line 93
    .line 94
    iget-object v2, v0, Lbih;->w:Ljava/lang/String;

    .line 95
    .line 96
    move-object/from16 v22, v2

    .line 97
    .line 98
    iget-object v2, v0, Lbih;->x:Ljava/lang/String;

    .line 99
    .line 100
    move-object/from16 v23, v2

    .line 101
    .line 102
    iget-object v2, v0, Lbih;->y:Ljava/lang/String;

    .line 103
    .line 104
    move-object/from16 v24, v2

    .line 105
    .line 106
    iget-object v2, v0, Lbih;->z:Ljava/lang/String;

    .line 107
    .line 108
    move-object/from16 v25, v2

    .line 109
    .line 110
    iget-object v2, v0, Lbih;->A:Lbie;

    .line 111
    .line 112
    if-nez v2, :cond_5

    .line 113
    .line 114
    sget-object v2, Lbie;->a:Lbie;

    .line 115
    .line 116
    :cond_5
    invoke-virtual {v2}, Lmmh;->toByteArray()[B

    .line 117
    .line 118
    .line 119
    move-result-object v2

    .line 120
    move-object/from16 v26, v2

    .line 121
    .line 122
    iget-object v2, v0, Lbih;->B:Lbig;

    .line 123
    .line 124
    if-nez v2, :cond_6

    .line 125
    .line 126
    sget-object v2, Lbig;->a:Lbig;

    .line 127
    .line 128
    :cond_6
    invoke-virtual {v2}, Lmmh;->toByteArray()[B

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    move-object/from16 v27, v2

    .line 133
    .line 134
    iget v2, v0, Lbih;->C:I

    .line 135
    .line 136
    move/from16 v28, v2

    .line 137
    .line 138
    iget-boolean v2, v0, Lbih;->D:Z

    .line 139
    .line 140
    move/from16 v29, v2

    .line 141
    .line 142
    iget-boolean v2, v0, Lbih;->E:Z

    .line 143
    .line 144
    move/from16 v30, v2

    .line 145
    .line 146
    iget v2, v0, Lbih;->F:I

    .line 147
    .line 148
    invoke-static {v2}, Lmrx;->b(I)Lmrx;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    if-nez v2, :cond_7

    .line 153
    .line 154
    sget-object v2, Lmrx;->a:Lmrx;

    .line 155
    .line 156
    :cond_7
    move/from16 v31, v15

    .line 157
    .line 158
    iget v15, v0, Lbih;->G:I

    .line 159
    .line 160
    move/from16 v32, v15

    .line 161
    .line 162
    iget v15, v0, Lbih;->H:I

    .line 163
    .line 164
    move/from16 v33, v15

    .line 165
    .line 166
    iget v15, v0, Lbih;->I:I

    .line 167
    .line 168
    move/from16 v34, v15

    .line 169
    .line 170
    iget v15, v0, Lbih;->J:I

    .line 171
    .line 172
    move/from16 v35, v15

    .line 173
    .line 174
    iget-boolean v15, v0, Lbih;->K:Z

    .line 175
    .line 176
    move/from16 v36, v15

    .line 177
    .line 178
    iget v15, v0, Lbih;->L:I

    .line 179
    .line 180
    move/from16 v37, v15

    .line 181
    .line 182
    iget-boolean v15, v0, Lbih;->M:Z

    .line 183
    .line 184
    move/from16 v38, v15

    .line 185
    .line 186
    iget v15, v0, Lbih;->N:I

    .line 187
    .line 188
    move/from16 v39, v15

    .line 189
    .line 190
    iget v15, v0, Lbih;->O:I

    .line 191
    .line 192
    move/from16 v40, v15

    .line 193
    .line 194
    iget v15, v0, Lbih;->P:I

    .line 195
    .line 196
    invoke-static {v15}, La;->C(I)I

    .line 197
    .line 198
    .line 199
    move-result v15

    .line 200
    if-nez v15, :cond_8

    .line 201
    .line 202
    const/4 v15, 0x1

    .line 203
    :cond_8
    iget v2, v2, Lmrx;->i:I

    .line 204
    .line 205
    add-int/lit8 v12, v12, -0x1

    .line 206
    .line 207
    add-int/lit8 v11, v11, -0x1

    .line 208
    .line 209
    add-int/lit8 v10, v10, -0x1

    .line 210
    .line 211
    add-int/lit8 v4, v4, -0x1

    .line 212
    .line 213
    add-int/lit8 v1, v1, -0x1

    .line 214
    .line 215
    move/from16 p0, v15

    .line 216
    .line 217
    iget-boolean v15, v0, Lbih;->Q:Z

    .line 218
    .line 219
    iget-boolean v0, v0, Lbih;->R:Z

    .line 220
    .line 221
    move/from16 p1, v0

    .line 222
    .line 223
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    move/from16 v41, v15

    .line 228
    .line 229
    const v15, 0x30d47

    .line 230
    .line 231
    .line 232
    invoke-virtual {v0, v15}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 233
    .line 234
    .line 235
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 236
    .line 237
    .line 238
    invoke-virtual {v0, v3}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 239
    .line 240
    .line 241
    invoke-virtual {v0, v4}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 242
    .line 243
    .line 244
    invoke-virtual {v0, v5}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 245
    .line 246
    .line 247
    invoke-virtual {v0, v6}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 248
    .line 249
    .line 250
    invoke-virtual {v0, v7}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 251
    .line 252
    .line 253
    invoke-virtual {v0, v8}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 254
    .line 255
    .line 256
    invoke-virtual {v0, v9}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 257
    .line 258
    .line 259
    invoke-virtual {v0, v10}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 260
    .line 261
    .line 262
    invoke-virtual {v0, v11}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 263
    .line 264
    .line 265
    invoke-virtual {v0, v12}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 266
    .line 267
    .line 268
    invoke-virtual {v0, v13, v14}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 269
    .line 270
    .line 271
    move/from16 v1, v31

    .line 272
    .line 273
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 274
    .line 275
    .line 276
    move-object/from16 v1, v16

    .line 277
    .line 278
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 279
    .line 280
    .line 281
    move-object/from16 v1, v17

    .line 282
    .line 283
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 284
    .line 285
    .line 286
    move/from16 v1, v18

    .line 287
    .line 288
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 289
    .line 290
    .line 291
    move/from16 v1, v19

    .line 292
    .line 293
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 294
    .line 295
    .line 296
    move-object/from16 v1, v20

    .line 297
    .line 298
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 299
    .line 300
    .line 301
    move/from16 v1, v21

    .line 302
    .line 303
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeBoolean(Z)Landroid/util/StatsEvent$Builder;

    .line 304
    .line 305
    .line 306
    move-object/from16 v1, v22

    .line 307
    .line 308
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 309
    .line 310
    .line 311
    move-object/from16 v1, v23

    .line 312
    .line 313
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 314
    .line 315
    .line 316
    move-object/from16 v1, v24

    .line 317
    .line 318
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 319
    .line 320
    .line 321
    move-object/from16 v1, v25

    .line 322
    .line 323
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 324
    .line 325
    .line 326
    move-object/from16 v1, v26

    .line 327
    .line 328
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeByteArray([B)Landroid/util/StatsEvent$Builder;

    .line 329
    .line 330
    .line 331
    move-object/from16 v1, v27

    .line 332
    .line 333
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeByteArray([B)Landroid/util/StatsEvent$Builder;

    .line 334
    .line 335
    .line 336
    move/from16 v1, v28

    .line 337
    .line 338
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 339
    .line 340
    .line 341
    move/from16 v1, v29

    .line 342
    .line 343
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeBoolean(Z)Landroid/util/StatsEvent$Builder;

    .line 344
    .line 345
    .line 346
    move/from16 v1, v30

    .line 347
    .line 348
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeBoolean(Z)Landroid/util/StatsEvent$Builder;

    .line 349
    .line 350
    .line 351
    invoke-virtual {v0, v2}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 352
    .line 353
    .line 354
    move/from16 v1, v32

    .line 355
    .line 356
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 357
    .line 358
    .line 359
    move/from16 v1, v33

    .line 360
    .line 361
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 362
    .line 363
    .line 364
    move/from16 v1, v34

    .line 365
    .line 366
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 367
    .line 368
    .line 369
    move/from16 v1, v35

    .line 370
    .line 371
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 372
    .line 373
    .line 374
    move/from16 v1, v36

    .line 375
    .line 376
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeBoolean(Z)Landroid/util/StatsEvent$Builder;

    .line 377
    .line 378
    .line 379
    move/from16 v1, v37

    .line 380
    .line 381
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 382
    .line 383
    .line 384
    move/from16 v1, v38

    .line 385
    .line 386
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeBoolean(Z)Landroid/util/StatsEvent$Builder;

    .line 387
    .line 388
    .line 389
    move/from16 v1, v39

    .line 390
    .line 391
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 392
    .line 393
    .line 394
    move/from16 v1, v40

    .line 395
    .line 396
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 397
    .line 398
    .line 399
    add-int/lit8 v15, p0, -0x1

    .line 400
    .line 401
    invoke-virtual {v0, v15}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 402
    .line 403
    .line 404
    move/from16 v1, v41

    .line 405
    .line 406
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeBoolean(Z)Landroid/util/StatsEvent$Builder;

    .line 407
    .line 408
    .line 409
    move/from16 v1, p1

    .line 410
    .line 411
    invoke-virtual {v0, v1}, Landroid/util/StatsEvent$Builder;->writeBoolean(Z)Landroid/util/StatsEvent$Builder;

    .line 412
    .line 413
    .line 414
    invoke-virtual {v0}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 415
    .line 416
    .line 417
    invoke-virtual {v0}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    invoke-static {v0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 422
    .line 423
    .line 424
    :cond_9
    return-void
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
.end method

.method public final r(Lbii;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    iget p0, p1, Lbii;->c:I

    .line 8
    .line 9
    invoke-static {p0}, Lmic;->N(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    const/4 p0, 0x1

    .line 16
    :cond_0
    add-int/lit8 p0, p0, -0x1

    .line 17
    .line 18
    const p1, 0x30d48

    .line 19
    .line 20
    .line 21
    invoke-static {p1, p0}, Ldoz;->r(II)V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
    .line 25
.end method

.method public final s(Lbgp;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    iget p0, p1, Lbgp;->c:I

    .line 8
    .line 9
    invoke-static {p0}, Lmrz;->b(I)Lmrz;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    sget-object p0, Lmrz;->a:Lmrz;

    .line 16
    .line 17
    :cond_0
    const p1, 0x30d75

    .line 18
    .line 19
    .line 20
    iget p0, p0, Lmrz;->bu:I

    .line 21
    .line 22
    invoke-static {p1, p0}, Ldoz;->r(II)V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
.end method

.method public final t(Lbgq;)V
    .locals 13

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-nez p0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    iget-wide v0, p1, Lbgq;->c:J

    .line 9
    .line 10
    iget-boolean p0, p1, Lbgq;->d:Z

    .line 11
    .line 12
    iget-boolean v2, p1, Lbgq;->e:Z

    .line 13
    .line 14
    iget-boolean v3, p1, Lbgq;->f:Z

    .line 15
    .line 16
    iget-boolean v4, p1, Lbgq;->g:Z

    .line 17
    .line 18
    iget v5, p1, Lbgq;->h:I

    .line 19
    .line 20
    iget-wide v6, p1, Lbgq;->i:J

    .line 21
    .line 22
    iget v8, p1, Lbgq;->j:I

    .line 23
    .line 24
    iget-object v9, p1, Lbgq;->k:Ljava/lang/String;

    .line 25
    .line 26
    iget-object v10, p1, Lbgq;->l:Ljava/lang/String;

    .line 27
    .line 28
    iget-object p1, p1, Lbgq;->m:Ljava/lang/String;

    .line 29
    .line 30
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 31
    .line 32
    .line 33
    move-result-object v11

    .line 34
    const v12, 0x30d67

    .line 35
    .line 36
    .line 37
    invoke-virtual {v11, v12}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v11, v0, v1}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v11, p0}, Landroid/util/StatsEvent$Builder;->writeBoolean(Z)Landroid/util/StatsEvent$Builder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v11, v2}, Landroid/util/StatsEvent$Builder;->writeBoolean(Z)Landroid/util/StatsEvent$Builder;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v11, v3}, Landroid/util/StatsEvent$Builder;->writeBoolean(Z)Landroid/util/StatsEvent$Builder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v11, v4}, Landroid/util/StatsEvent$Builder;->writeBoolean(Z)Landroid/util/StatsEvent$Builder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v11, v5}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v11, v6, v7}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v11, v8}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v11, v9}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v11, v10}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v11, p1}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {v11}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v11}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-static {p0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 81
    .line 82
    .line 83
    return-void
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

.method public final u(Lbgr;)V
    .locals 5

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_2

    .line 6
    .line 7
    iget p0, p1, Lbgr;->c:I

    .line 8
    .line 9
    invoke-static {p0}, Lmsg;->b(I)Lmsg;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    sget-object p0, Lmsg;->a:Lmsg;

    .line 16
    .line 17
    :cond_0
    iget v0, p1, Lbgr;->d:I

    .line 18
    .line 19
    invoke-static {v0}, Ldor;->D(I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    :cond_1
    iget p0, p0, Lmsg;->X:I

    .line 27
    .line 28
    iget v1, p1, Lbgr;->e:I

    .line 29
    .line 30
    iget-wide v2, p1, Lbgr;->f:J

    .line 31
    .line 32
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    const v4, 0x30d40

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v4}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, p0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 43
    .line 44
    .line 45
    add-int/lit8 v0, v0, -0x1

    .line 46
    .line 47
    invoke-virtual {p1, v0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v2, v3}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    invoke-static {p0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 64
    .line 65
    .line 66
    :cond_2
    return-void
    .line 67
    .line 68
    .line 69
.end method

.method public final v(Lbgs;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    iget-object p0, p1, Lbgs;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget v0, p1, Lbgs;->d:I

    .line 10
    .line 11
    invoke-static {v0}, La;->C(I)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    :cond_0
    iget-object p1, p1, Lbgs;->e:Ljava/lang/String;

    .line 19
    .line 20
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const v2, 0x30d63

    .line 25
    .line 26
    .line 27
    invoke-virtual {v1, v2}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1, p0}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 31
    .line 32
    .line 33
    add-int/lit8 v0, v0, -0x1

    .line 34
    .line 35
    invoke-virtual {v1, v0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, p1}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {v1}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v1}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-static {p0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    return-void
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

.method public final w(Lbgt;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_2

    .line 6
    .line 7
    iget-object p0, p1, Lbgt;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget v0, p1, Lbgt;->d:I

    .line 10
    .line 11
    invoke-static {v0}, Ldor;->J(I)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x1

    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    move v0, v1

    .line 19
    :cond_0
    iget p1, p1, Lbgt;->e:I

    .line 20
    .line 21
    invoke-static {p1}, Ldor;->J(I)I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move v1, p1

    .line 29
    :goto_0
    add-int/lit8 v0, v0, -0x1

    .line 30
    .line 31
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const v2, 0x30d61

    .line 36
    .line 37
    .line 38
    invoke-virtual {p1, v2}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, p0}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 45
    .line 46
    .line 47
    add-int/lit8 v1, v1, -0x1

    .line 48
    .line 49
    invoke-virtual {p1, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    invoke-static {p0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 60
    .line 61
    .line 62
    :cond_2
    return-void
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final x(Lbgu;)V
    .locals 11

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_4

    .line 6
    .line 7
    iget p0, p1, Lbgu;->c:I

    .line 8
    .line 9
    invoke-static {p0}, Lmsj;->b(I)Lmsj;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    sget-object p0, Lmsj;->a:Lmsj;

    .line 16
    .line 17
    :cond_0
    iget-object v0, p1, Lbgu;->d:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v1, p1, Lbgu;->e:Ljava/lang/String;

    .line 20
    .line 21
    iget v2, p1, Lbgu;->f:I

    .line 22
    .line 23
    iget-wide v3, p1, Lbgu;->g:J

    .line 24
    .line 25
    iget v5, p1, Lbgu;->h:I

    .line 26
    .line 27
    invoke-static {v5}, Lmse;->b(I)Lmse;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    if-nez v5, :cond_1

    .line 32
    .line 33
    sget-object v5, Lmse;->a:Lmse;

    .line 34
    .line 35
    :cond_1
    iget v6, p1, Lbgu;->i:I

    .line 36
    .line 37
    invoke-static {v6}, Lmsa;->b(I)Lmsa;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    if-nez v6, :cond_2

    .line 42
    .line 43
    sget-object v6, Lmsa;->a:Lmsa;

    .line 44
    .line 45
    :cond_2
    iget v7, p1, Lbgu;->j:I

    .line 46
    .line 47
    invoke-static {v7}, Lmsc;->b(I)Lmsc;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    if-nez v7, :cond_3

    .line 52
    .line 53
    sget-object v7, Lmsc;->a:Lmsc;

    .line 54
    .line 55
    :cond_3
    iget v6, v6, Lmsa;->f:I

    .line 56
    .line 57
    iget v5, v5, Lmse;->m:I

    .line 58
    .line 59
    iget p0, p0, Lmsj;->s:I

    .line 60
    .line 61
    iget-wide v8, p1, Lbgu;->k:J

    .line 62
    .line 63
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    const v10, 0x30d78

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v10}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1, p0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v0}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {p1, v1}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, v2}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1, v3, v4}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v5}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 89
    .line 90
    .line 91
    invoke-virtual {p1, v6}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 92
    .line 93
    .line 94
    iget p0, v7, Lmsc;->A:I

    .line 95
    .line 96
    invoke-virtual {p1, p0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 97
    .line 98
    .line 99
    invoke-virtual {p1, v8, v9}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-static {p0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 110
    .line 111
    .line 112
    :cond_4
    return-void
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

.method public final y(Lbgv;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_3

    .line 6
    .line 7
    iget p0, p1, Lbgv;->c:I

    .line 8
    .line 9
    invoke-static {p0}, Lmsg;->b(I)Lmsg;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    sget-object p0, Lmsg;->a:Lmsg;

    .line 16
    .line 17
    :cond_0
    iget v0, p1, Lbgv;->d:I

    .line 18
    .line 19
    invoke-static {v0}, Ldor;->D(I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    const/4 v1, 0x1

    .line 24
    if-nez v0, :cond_1

    .line 25
    .line 26
    move v0, v1

    .line 27
    :cond_1
    iget-object v2, p1, Lbgv;->e:Ljava/lang/String;

    .line 28
    .line 29
    iget p1, p1, Lbgv;->f:I

    .line 30
    .line 31
    invoke-static {p1}, Ldor;->A(I)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    if-nez p1, :cond_2

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    move v1, p1

    .line 39
    :goto_0
    add-int/lit8 v0, v0, -0x1

    .line 40
    .line 41
    iget p0, p0, Lmsg;->X:I

    .line 42
    .line 43
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    const v3, 0x30d7b

    .line 48
    .line 49
    .line 50
    invoke-virtual {p1, v3}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, p0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1, v0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v2}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 60
    .line 61
    .line 62
    add-int/lit8 v1, v1, -0x1

    .line 63
    .line 64
    invoke-virtual {p1, v1}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 71
    .line 72
    .line 73
    move-result-object p0

    .line 74
    invoke-static {p0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 75
    .line 76
    .line 77
    :cond_3
    return-void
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

.method public final z(Lbgw;)V
    .locals 11

    .line 1
    invoke-direct {p0}, Legs;->S()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_2

    .line 6
    .line 7
    iget-object p0, p1, Lbgw;->c:Ljava/lang/String;

    .line 8
    .line 9
    iget v0, p1, Lbgw;->d:I

    .line 10
    .line 11
    invoke-static {v0}, Lmsb;->b(I)Lmsb;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    sget-object v0, Lmsb;->a:Lmsb;

    .line 18
    .line 19
    :cond_0
    iget v1, p1, Lbgw;->e:I

    .line 20
    .line 21
    invoke-static {v1}, Lmsi;->b(I)Lmsi;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    sget-object v1, Lmsi;->a:Lmsi;

    .line 28
    .line 29
    :cond_1
    iget v0, v0, Lmsb;->r:I

    .line 30
    .line 31
    iget-wide v2, p1, Lbgw;->f:J

    .line 32
    .line 33
    iget v4, p1, Lbgw;->g:I

    .line 34
    .line 35
    iget v5, p1, Lbgw;->h:I

    .line 36
    .line 37
    iget v6, p1, Lbgw;->i:I

    .line 38
    .line 39
    iget v7, p1, Lbgw;->j:I

    .line 40
    .line 41
    iget-object v8, p1, Lbgw;->k:Ljava/lang/String;

    .line 42
    .line 43
    iget-object p1, p1, Lbgw;->l:Ljava/lang/String;

    .line 44
    .line 45
    invoke-static {}, Landroid/util/StatsEvent;->newBuilder()Landroid/util/StatsEvent$Builder;

    .line 46
    .line 47
    .line 48
    move-result-object v9

    .line 49
    const v10, 0x30d50

    .line 50
    .line 51
    .line 52
    invoke-virtual {v9, v10}, Landroid/util/StatsEvent$Builder;->setAtomId(I)Landroid/util/StatsEvent$Builder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v9, p0}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v9, v0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 59
    .line 60
    .line 61
    iget p0, v1, Lmsi;->W:I

    .line 62
    .line 63
    invoke-virtual {v9, p0}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 64
    .line 65
    .line 66
    invoke-virtual {v9, v2, v3}, Landroid/util/StatsEvent$Builder;->writeLong(J)Landroid/util/StatsEvent$Builder;

    .line 67
    .line 68
    .line 69
    invoke-virtual {v9, v4}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v9, v5}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 73
    .line 74
    .line 75
    invoke-virtual {v9, v6}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v9, v7}, Landroid/util/StatsEvent$Builder;->writeInt(I)Landroid/util/StatsEvent$Builder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v9, v8}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v9, p1}, Landroid/util/StatsEvent$Builder;->writeString(Ljava/lang/String;)Landroid/util/StatsEvent$Builder;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v9}, Landroid/util/StatsEvent$Builder;->usePooledBuffer()Landroid/util/StatsEvent$Builder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v9}, Landroid/util/StatsEvent$Builder;->build()Landroid/util/StatsEvent;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    invoke-static {p0}, Landroid/util/StatsLog;->write(Landroid/util/StatsEvent;)V

    .line 95
    .line 96
    .line 97
    :cond_2
    return-void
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
