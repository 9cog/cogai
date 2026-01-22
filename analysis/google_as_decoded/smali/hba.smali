.class public abstract Lhba;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ldyk;


# instance fields
.field public final a:Z

.field public final b:Z

.field public final c:Llgq;

.field public final d:Llhz;

.field public final e:Z

.field public final f:J

.field public final g:Z

.field private final h:Z

.field private final i:Z

.field private final j:Z

.field private final k:Llhz;

.field private final l:Llhz;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(ZZLlgq;Llhz;ZZJZZZLlhz;Llhz;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lhba;->a:Z

    iput-boolean p2, p0, Lhba;->b:Z

    iput-object p3, p0, Lhba;->c:Llgq;

    iput-object p4, p0, Lhba;->d:Llhz;

    iput-boolean p5, p0, Lhba;->e:Z

    iput-boolean p6, p0, Lhba;->h:Z

    iput-wide p7, p0, Lhba;->f:J

    iput-boolean p9, p0, Lhba;->i:Z

    iput-boolean p10, p0, Lhba;->g:Z

    iput-boolean p11, p0, Lhba;->j:Z

    iput-object p12, p0, Lhba;->k:Llhz;

    iput-object p13, p0, Lhba;->l:Llhz;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lhba;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    check-cast p1, Lhba;

    .line 11
    .line 12
    iget-boolean v1, p0, Lhba;->a:Z

    .line 13
    .line 14
    iget-boolean v3, p1, Lhba;->a:Z

    .line 15
    .line 16
    if-ne v1, v3, :cond_1

    .line 17
    .line 18
    iget-boolean v1, p0, Lhba;->b:Z

    .line 19
    .line 20
    iget-boolean v3, p1, Lhba;->b:Z

    .line 21
    .line 22
    if-ne v1, v3, :cond_1

    .line 23
    .line 24
    iget-object v1, p0, Lhba;->c:Llgq;

    .line 25
    .line 26
    iget-object v3, p1, Lhba;->c:Llgq;

    .line 27
    .line 28
    invoke-static {v1, v3}, Lhie;->T(Ljava/util/List;Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    iget-object v1, p0, Lhba;->d:Llhz;

    .line 35
    .line 36
    iget-object v3, p1, Lhba;->d:Llhz;

    .line 37
    .line 38
    invoke-virtual {v1, v3}, Llhz;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_1

    .line 43
    .line 44
    iget-boolean v1, p0, Lhba;->e:Z

    .line 45
    .line 46
    iget-boolean v3, p1, Lhba;->e:Z

    .line 47
    .line 48
    if-ne v1, v3, :cond_1

    .line 49
    .line 50
    iget-boolean v1, p0, Lhba;->h:Z

    .line 51
    .line 52
    iget-boolean v3, p1, Lhba;->h:Z

    .line 53
    .line 54
    if-ne v1, v3, :cond_1

    .line 55
    .line 56
    iget-wide v3, p0, Lhba;->f:J

    .line 57
    .line 58
    iget-wide v5, p1, Lhba;->f:J

    .line 59
    .line 60
    cmp-long v1, v3, v5

    .line 61
    .line 62
    if-nez v1, :cond_1

    .line 63
    .line 64
    iget-boolean v1, p0, Lhba;->i:Z

    .line 65
    .line 66
    iget-boolean v3, p1, Lhba;->i:Z

    .line 67
    .line 68
    if-ne v1, v3, :cond_1

    .line 69
    .line 70
    iget-boolean v1, p0, Lhba;->g:Z

    .line 71
    .line 72
    iget-boolean v3, p1, Lhba;->g:Z

    .line 73
    .line 74
    if-ne v1, v3, :cond_1

    .line 75
    .line 76
    iget-boolean v1, p0, Lhba;->j:Z

    .line 77
    .line 78
    iget-boolean v3, p1, Lhba;->j:Z

    .line 79
    .line 80
    if-ne v1, v3, :cond_1

    .line 81
    .line 82
    iget-object v1, p0, Lhba;->k:Llhz;

    .line 83
    .line 84
    iget-object v3, p1, Lhba;->k:Llhz;

    .line 85
    .line 86
    invoke-virtual {v1, v3}, Llhz;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_1

    .line 91
    .line 92
    iget-object p0, p0, Lhba;->l:Llhz;

    .line 93
    .line 94
    iget-object p1, p1, Lhba;->l:Llhz;

    .line 95
    .line 96
    invoke-virtual {p0, p1}, Llhz;->equals(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    move-result p0

    .line 100
    if-eqz p0, :cond_1

    .line 101
    .line 102
    return v0

    .line 103
    :cond_1
    return v2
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

.method public final hashCode()I
    .locals 10

    .line 1
    iget-boolean v0, p0, Lhba;->a:Z

    .line 2
    .line 3
    const/16 v1, 0x4d5

    .line 4
    .line 5
    const/16 v2, 0x4cf

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    if-eq v3, v0, :cond_0

    .line 9
    .line 10
    move v0, v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    move v0, v2

    .line 13
    :goto_0
    iget-boolean v4, p0, Lhba;->b:Z

    .line 14
    .line 15
    if-eq v3, v4, :cond_1

    .line 16
    .line 17
    move v4, v1

    .line 18
    goto :goto_1

    .line 19
    :cond_1
    move v4, v2

    .line 20
    :goto_1
    const v5, 0xf4243

    .line 21
    .line 22
    .line 23
    xor-int/2addr v0, v5

    .line 24
    iget-object v6, p0, Lhba;->c:Llgq;

    .line 25
    .line 26
    mul-int/2addr v0, v5

    .line 27
    xor-int/2addr v0, v4

    .line 28
    mul-int/2addr v0, v5

    .line 29
    invoke-virtual {v6}, Llgq;->hashCode()I

    .line 30
    .line 31
    .line 32
    move-result v4

    .line 33
    xor-int/2addr v0, v4

    .line 34
    iget-object v4, p0, Lhba;->d:Llhz;

    .line 35
    .line 36
    mul-int/2addr v0, v5

    .line 37
    invoke-virtual {v4}, Llhz;->hashCode()I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    xor-int/2addr v0, v4

    .line 42
    iget-boolean v4, p0, Lhba;->e:Z

    .line 43
    .line 44
    if-eq v3, v4, :cond_2

    .line 45
    .line 46
    move v4, v1

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    move v4, v2

    .line 49
    :goto_2
    mul-int/2addr v0, v5

    .line 50
    xor-int/2addr v0, v4

    .line 51
    mul-int/2addr v0, v5

    .line 52
    iget-boolean v4, p0, Lhba;->h:Z

    .line 53
    .line 54
    if-eq v3, v4, :cond_3

    .line 55
    .line 56
    move v4, v1

    .line 57
    goto :goto_3

    .line 58
    :cond_3
    move v4, v2

    .line 59
    :goto_3
    xor-int/2addr v0, v4

    .line 60
    mul-int/2addr v0, v5

    .line 61
    iget-wide v6, p0, Lhba;->f:J

    .line 62
    .line 63
    const/16 v4, 0x20

    .line 64
    .line 65
    ushr-long v8, v6, v4

    .line 66
    .line 67
    xor-long/2addr v6, v8

    .line 68
    long-to-int v4, v6

    .line 69
    xor-int/2addr v0, v4

    .line 70
    mul-int/2addr v0, v5

    .line 71
    iget-boolean v4, p0, Lhba;->i:Z

    .line 72
    .line 73
    if-eq v3, v4, :cond_4

    .line 74
    .line 75
    move v4, v1

    .line 76
    goto :goto_4

    .line 77
    :cond_4
    move v4, v2

    .line 78
    :goto_4
    xor-int/2addr v0, v4

    .line 79
    mul-int/2addr v0, v5

    .line 80
    iget-boolean v4, p0, Lhba;->g:Z

    .line 81
    .line 82
    if-eq v3, v4, :cond_5

    .line 83
    .line 84
    move v4, v1

    .line 85
    goto :goto_5

    .line 86
    :cond_5
    move v4, v2

    .line 87
    :goto_5
    xor-int/2addr v0, v4

    .line 88
    mul-int/2addr v0, v5

    .line 89
    iget-boolean v4, p0, Lhba;->j:Z

    .line 90
    .line 91
    if-eq v3, v4, :cond_6

    .line 92
    .line 93
    goto :goto_6

    .line 94
    :cond_6
    move v1, v2

    .line 95
    :goto_6
    xor-int/2addr v0, v1

    .line 96
    mul-int/2addr v0, v5

    .line 97
    iget-object v1, p0, Lhba;->k:Llhz;

    .line 98
    .line 99
    invoke-virtual {v1}, Llhz;->hashCode()I

    .line 100
    .line 101
    .line 102
    move-result v1

    .line 103
    xor-int/2addr v0, v1

    .line 104
    mul-int/2addr v0, v5

    .line 105
    iget-object p0, p0, Lhba;->l:Llhz;

    .line 106
    .line 107
    invoke-virtual {p0}, Llhz;->hashCode()I

    .line 108
    .line 109
    .line 110
    move-result p0

    .line 111
    xor-int/2addr p0, v0

    .line 112
    return p0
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

.method public final toString()Ljava/lang/String;
    .locals 6

    .line 1
    iget-object v0, p0, Lhba;->l:Llhz;

    .line 2
    .line 3
    iget-object v1, p0, Lhba;->k:Llhz;

    .line 4
    .line 5
    iget-object v2, p0, Lhba;->d:Llhz;

    .line 6
    .line 7
    iget-object v3, p0, Lhba;->c:Llgq;

    .line 8
    .line 9
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    new-instance v4, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string v5, "VisualCortexConfig{visualCortexEnabled="

    .line 28
    .line 29
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-boolean v5, p0, Lhba;->a:Z

    .line 33
    .line 34
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v5, ", shouldEnableForCommonPackages="

    .line 38
    .line 39
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    iget-boolean v5, p0, Lhba;->b:Z

    .line 43
    .line 44
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v5, ", disabledPackages="

    .line 48
    .line 49
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v3, ", disabledFeatures="

    .line 56
    .line 57
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string v2, ", controlSystemEnabled="

    .line 64
    .line 65
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    iget-boolean v2, p0, Lhba;->e:Z

    .line 69
    .line 70
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 71
    .line 72
    .line 73
    const-string v2, ", trimVisualPropertySet="

    .line 74
    .line 75
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    iget-boolean v2, p0, Lhba;->h:Z

    .line 79
    .line 80
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v2, ", viewTreeEventDelayInMills="

    .line 84
    .line 85
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    iget-wide v2, p0, Lhba;->f:J

    .line 89
    .line 90
    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    const-string v2, ", enableFastViewHierarchyParse="

    .line 94
    .line 95
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    iget-boolean v2, p0, Lhba;->i:Z

    .line 99
    .line 100
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    const-string v2, ", addChildListToVisualNodeInfo="

    .line 104
    .line 105
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    iget-boolean v2, p0, Lhba;->g:Z

    .line 109
    .line 110
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 111
    .line 112
    .line 113
    const-string v2, ", enableVcV2="

    .line 114
    .line 115
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    iget-boolean p0, p0, Lhba;->j:Z

    .line 119
    .line 120
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string p0, ", enabledPackagesForVcV2="

    .line 124
    .line 125
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    const-string p0, ", enabledPackagesForLatencyImprovement="

    .line 132
    .line 133
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    const-string p0, "}"

    .line 140
    .line 141
    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    return-object p0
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
