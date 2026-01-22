.class public final Lewk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lewl;


# static fields
.field public static final a:Lewj;


# instance fields
.field public final b:I

.field public final c:Lewi;

.field public final d:Ljava/lang/String;

.field public final e:Lj$/time/Instant;

.field public final f:Leww;

.field public final g:Lews;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lewj;

    .line 2
    .line 3
    invoke-direct {v0}, Lewj;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lewk;->a:Lewj;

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
.end method

.method public synthetic constructor <init>(ILewi;Ljava/lang/String;Lj$/time/Instant;)V
    .locals 6

    .line 2
    sget-object v5, Leww;->a:Leww;

    move-object v0, p0

    move v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    invoke-direct/range {v0 .. v5}, Lewk;-><init>(ILewi;Ljava/lang/String;Lj$/time/Instant;Leww;)V

    return-void
.end method

.method public constructor <init>(ILewi;Ljava/lang/String;Lj$/time/Instant;Leww;)V
    .locals 1

    const-string v0, "echoAppTarget"

    invoke-static {p2, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "launchLocation"

    invoke-static {p3, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "triggerTime"

    invoke-static {p4, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "posture"

    invoke-static {p5, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lewk;->b:I

    iput-object p2, p0, Lewk;->c:Lewi;

    iput-object p3, p0, Lewk;->d:Ljava/lang/String;

    iput-object p4, p0, Lewk;->e:Lj$/time/Instant;

    iput-object p5, p0, Lewk;->f:Leww;

    sget-object p1, Lews;->a:Lews;

    iput-object p1, p0, Lewk;->g:Lews;

    return-void
.end method

.method public static synthetic e(Lewk;)Lewk;
    .locals 6

    .line 1
    iget v1, p0, Lewk;->b:I

    .line 2
    .line 3
    iget-object v2, p0, Lewk;->c:Lewi;

    .line 4
    .line 5
    iget-object v3, p0, Lewk;->d:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v4, p0, Lewk;->e:Lj$/time/Instant;

    .line 8
    .line 9
    iget-object v5, p0, Lewk;->f:Leww;

    .line 10
    .line 11
    const-string p0, "echoAppTarget"

    .line 12
    .line 13
    invoke-static {v2, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "launchLocation"

    .line 17
    .line 18
    invoke-static {v3, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p0, "triggerTime"

    .line 22
    .line 23
    invoke-static {v4, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p0, "posture"

    .line 27
    .line 28
    invoke-static {v5, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    new-instance p0, Lewk;

    .line 32
    .line 33
    move-object v0, p0

    .line 34
    invoke-direct/range {v0 .. v5}, Lewk;-><init>(ILewi;Ljava/lang/String;Lj$/time/Instant;Leww;)V

    .line 35
    .line 36
    .line 37
    return-object p0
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


# virtual methods
.method public final a()Lews;
    .locals 0

    .line 1
    iget-object p0, p0, Lewk;->g:Lews;

    .line 2
    .line 3
    return-object p0
    .line 4
    .line 5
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

.method public final b()Lj$/time/Instant;
    .locals 0

    .line 1
    iget-object p0, p0, Lewk;->e:Lj$/time/Instant;

    .line 2
    .line 3
    return-object p0
    .line 4
    .line 5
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

.method public final c(Ljava/lang/String;I)Z
    .locals 1

    .line 1
    const-string v0, "packageName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lewk;->c:Lewi;

    .line 7
    .line 8
    iget-object v0, v0, Lewi;->b:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {p1, v0}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    iget-object p0, p0, Lewk;->c:Lewi;

    .line 17
    .line 18
    iget p0, p0, Lewi;->d:I

    .line 19
    .line 20
    if-ne p2, p0, :cond_0

    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    return p0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return p0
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

.method public final d()[B
    .locals 5

    .line 1
    sget-object v0, Lfgk;->a:Lfgk;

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
    iget v1, p0, Lewk;->b:I

    .line 19
    .line 20
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 21
    .line 22
    move-object v3, v2

    .line 23
    check-cast v3, Lfgk;

    .line 24
    .line 25
    iget v4, v3, Lfgk;->b:I

    .line 26
    .line 27
    or-int/lit8 v4, v4, 0x1

    .line 28
    .line 29
    iput v4, v3, Lfgk;->b:I

    .line 30
    .line 31
    iput v1, v3, Lfgk;->c:I

    .line 32
    .line 33
    iget-object v1, p0, Lewk;->d:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-nez v2, :cond_1

    .line 40
    .line 41
    invoke-virtual {v0}, Lmns;->o()V

    .line 42
    .line 43
    .line 44
    :cond_1
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 45
    .line 46
    check-cast v2, Lfgk;

    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    iget v3, v2, Lfgk;->b:I

    .line 52
    .line 53
    or-int/lit8 v3, v3, 0x4

    .line 54
    .line 55
    iput v3, v2, Lfgk;->b:I

    .line 56
    .line 57
    iput-object v1, v2, Lfgk;->e:Ljava/lang/String;

    .line 58
    .line 59
    iget-object v1, p0, Lewk;->e:Lj$/time/Instant;

    .line 60
    .line 61
    invoke-virtual {v1}, Lj$/time/Instant;->toEpochMilli()J

    .line 62
    .line 63
    .line 64
    move-result-wide v1

    .line 65
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 66
    .line 67
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    if-nez v3, :cond_2

    .line 72
    .line 73
    invoke-virtual {v0}, Lmns;->o()V

    .line 74
    .line 75
    .line 76
    :cond_2
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 77
    .line 78
    check-cast v3, Lfgk;

    .line 79
    .line 80
    iget v4, v3, Lfgk;->b:I

    .line 81
    .line 82
    or-int/lit8 v4, v4, 0x8

    .line 83
    .line 84
    iput v4, v3, Lfgk;->b:I

    .line 85
    .line 86
    iput-wide v1, v3, Lfgk;->f:J

    .line 87
    .line 88
    iget-object v1, p0, Lewk;->c:Lewi;

    .line 89
    .line 90
    invoke-virtual {v1}, Lewi;->c()Lfgl;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 95
    .line 96
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    if-nez v2, :cond_3

    .line 101
    .line 102
    invoke-virtual {v0}, Lmns;->o()V

    .line 103
    .line 104
    .line 105
    :cond_3
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 106
    .line 107
    move-object v3, v2

    .line 108
    check-cast v3, Lfgk;

    .line 109
    .line 110
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    .line 112
    .line 113
    iput-object v1, v3, Lfgk;->d:Lfgl;

    .line 114
    .line 115
    iget v1, v3, Lfgk;->b:I

    .line 116
    .line 117
    or-int/lit8 v1, v1, 0x2

    .line 118
    .line 119
    iput v1, v3, Lfgk;->b:I

    .line 120
    .line 121
    iget-object p0, p0, Lewk;->f:Leww;

    .line 122
    .line 123
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 124
    .line 125
    .line 126
    move-result v1

    .line 127
    if-nez v1, :cond_4

    .line 128
    .line 129
    invoke-virtual {v0}, Lmns;->o()V

    .line 130
    .line 131
    .line 132
    :cond_4
    iget p0, p0, Leww;->d:I

    .line 133
    .line 134
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 135
    .line 136
    check-cast v1, Lfgk;

    .line 137
    .line 138
    iget v2, v1, Lfgk;->b:I

    .line 139
    .line 140
    or-int/lit8 v2, v2, 0x10

    .line 141
    .line 142
    iput v2, v1, Lfgk;->b:I

    .line 143
    .line 144
    iput p0, v1, Lfgk;->g:I

    .line 145
    .line 146
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 147
    .line 148
    .line 149
    move-result-object p0

    .line 150
    const-string v0, "build(...)"

    .line 151
    .line 152
    invoke-static {p0, v0}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    check-cast p0, Lfgk;

    .line 156
    .line 157
    invoke-virtual {p0}, Lmmh;->toByteArray()[B

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    return-object p0
    .line 162
    .line 163
    .line 164
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lewk;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lewk;

    .line 12
    .line 13
    iget v1, p0, Lewk;->b:I

    .line 14
    .line 15
    iget v3, p1, Lewk;->b:I

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-object v1, p0, Lewk;->c:Lewi;

    .line 21
    .line 22
    iget-object v3, p1, Lewk;->c:Lewi;

    .line 23
    .line 24
    invoke-static {v1, v3}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    iget-object v1, p0, Lewk;->d:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v3, p1, Lewk;->d:Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {v1, v3}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_4

    .line 40
    .line 41
    return v2

    .line 42
    :cond_4
    iget-object v1, p0, Lewk;->e:Lj$/time/Instant;

    .line 43
    .line 44
    iget-object v3, p1, Lewk;->e:Lj$/time/Instant;

    .line 45
    .line 46
    invoke-static {v1, v3}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_5

    .line 51
    .line 52
    return v2

    .line 53
    :cond_5
    iget-object p0, p0, Lewk;->f:Leww;

    .line 54
    .line 55
    iget-object p1, p1, Lewk;->f:Leww;

    .line 56
    .line 57
    if-eq p0, p1, :cond_6

    .line 58
    .line 59
    return v2

    .line 60
    :cond_6
    return v0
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

.method public final hashCode()I
    .locals 2

    .line 1
    iget v0, p0, Lewk;->b:I

    .line 2
    .line 3
    iget-object v1, p0, Lewk;->c:Lewi;

    .line 4
    .line 5
    mul-int/lit8 v0, v0, 0x1f

    .line 6
    .line 7
    invoke-virtual {v1}, Lewi;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    add-int/2addr v0, v1

    .line 12
    iget-object v1, p0, Lewk;->d:Ljava/lang/String;

    .line 13
    .line 14
    mul-int/lit8 v0, v0, 0x1f

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    add-int/2addr v0, v1

    .line 21
    iget-object v1, p0, Lewk;->e:Lj$/time/Instant;

    .line 22
    .line 23
    mul-int/lit8 v0, v0, 0x1f

    .line 24
    .line 25
    invoke-virtual {v1}, Lj$/time/Instant;->hashCode()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    add-int/2addr v0, v1

    .line 30
    iget-object p0, p0, Lewk;->f:Leww;

    .line 31
    .line 32
    mul-int/lit8 v0, v0, 0x1f

    .line 33
    .line 34
    invoke-virtual {p0}, Leww;->hashCode()I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    add-int/2addr v0, p0

    .line 39
    return v0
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
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "EchoAppTargetEvent(actionType="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, Lewk;->b:I

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", echoAppTarget="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lewk;->c:Lewi;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", launchLocation="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lewk;->d:Ljava/lang/String;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", triggerTime="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lewk;->e:Lj$/time/Instant;

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", posture="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object p0, p0, Lewk;->f:Leww;

    .line 49
    .line 50
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string p0, ")"

    .line 54
    .line 55
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0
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
