.class public abstract Lgem;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ldyk;


# instance fields
.field public final a:Z

.field public final b:Ljava/lang/String;

.field public final c:Z

.field public final d:Z

.field public final e:Z

.field public final f:Lgcw;

.field public final g:Z

.field public final h:Z

.field public final i:Z

.field public final j:Z

.field private final k:Z

.field private final l:Z

.field private final m:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(ZLjava/lang/String;ZZZLgcw;ZZZZZZZ)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lgem;->a:Z

    if-eqz p2, :cond_1

    iput-object p2, p0, Lgem;->b:Ljava/lang/String;

    iput-boolean p3, p0, Lgem;->c:Z

    iput-boolean p4, p0, Lgem;->d:Z

    iput-boolean p5, p0, Lgem;->e:Z

    if-eqz p6, :cond_0

    .line 3
    iput-object p6, p0, Lgem;->f:Lgcw;

    iput-boolean p7, p0, Lgem;->k:Z

    iput-boolean p8, p0, Lgem;->l:Z

    iput-boolean p9, p0, Lgem;->g:Z

    iput-boolean p10, p0, Lgem;->h:Z

    iput-boolean p11, p0, Lgem;->m:Z

    iput-boolean p12, p0, Lgem;->i:Z

    iput-boolean p13, p0, Lgem;->j:Z

    return-void

    .line 4
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    const-string p1, "Null lensScreenshotFeatures"

    .line 5
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 6
    :cond_1
    new-instance p0, Ljava/lang/NullPointerException;

    const-string p1, "Null screenshotBoardingPassTsaPrecheckUrl"

    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lgem;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    check-cast p1, Lgem;

    .line 11
    .line 12
    iget-boolean v1, p0, Lgem;->a:Z

    .line 13
    .line 14
    iget-boolean v3, p1, Lgem;->a:Z

    .line 15
    .line 16
    if-ne v1, v3, :cond_1

    .line 17
    .line 18
    iget-object v1, p0, Lgem;->b:Ljava/lang/String;

    .line 19
    .line 20
    iget-object v3, p1, Lgem;->b:Ljava/lang/String;

    .line 21
    .line 22
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_1

    .line 27
    .line 28
    iget-boolean v1, p0, Lgem;->c:Z

    .line 29
    .line 30
    iget-boolean v3, p1, Lgem;->c:Z

    .line 31
    .line 32
    if-ne v1, v3, :cond_1

    .line 33
    .line 34
    iget-boolean v1, p0, Lgem;->d:Z

    .line 35
    .line 36
    iget-boolean v3, p1, Lgem;->d:Z

    .line 37
    .line 38
    if-ne v1, v3, :cond_1

    .line 39
    .line 40
    iget-boolean v1, p0, Lgem;->e:Z

    .line 41
    .line 42
    iget-boolean v3, p1, Lgem;->e:Z

    .line 43
    .line 44
    if-ne v1, v3, :cond_1

    .line 45
    .line 46
    iget-object v1, p0, Lgem;->f:Lgcw;

    .line 47
    .line 48
    iget-object v3, p1, Lgem;->f:Lgcw;

    .line 49
    .line 50
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_1

    .line 55
    .line 56
    iget-boolean v1, p0, Lgem;->k:Z

    .line 57
    .line 58
    iget-boolean v3, p1, Lgem;->k:Z

    .line 59
    .line 60
    if-ne v1, v3, :cond_1

    .line 61
    .line 62
    iget-boolean v1, p0, Lgem;->l:Z

    .line 63
    .line 64
    iget-boolean v3, p1, Lgem;->l:Z

    .line 65
    .line 66
    if-ne v1, v3, :cond_1

    .line 67
    .line 68
    iget-boolean v1, p0, Lgem;->g:Z

    .line 69
    .line 70
    iget-boolean v3, p1, Lgem;->g:Z

    .line 71
    .line 72
    if-ne v1, v3, :cond_1

    .line 73
    .line 74
    iget-boolean v1, p0, Lgem;->h:Z

    .line 75
    .line 76
    iget-boolean v3, p1, Lgem;->h:Z

    .line 77
    .line 78
    if-ne v1, v3, :cond_1

    .line 79
    .line 80
    iget-boolean v1, p0, Lgem;->m:Z

    .line 81
    .line 82
    iget-boolean v3, p1, Lgem;->m:Z

    .line 83
    .line 84
    if-ne v1, v3, :cond_1

    .line 85
    .line 86
    iget-boolean v1, p0, Lgem;->i:Z

    .line 87
    .line 88
    iget-boolean v3, p1, Lgem;->i:Z

    .line 89
    .line 90
    if-ne v1, v3, :cond_1

    .line 91
    .line 92
    iget-boolean p0, p0, Lgem;->j:Z

    .line 93
    .line 94
    iget-boolean p1, p1, Lgem;->j:Z

    .line 95
    .line 96
    if-ne p0, p1, :cond_1

    .line 97
    .line 98
    return v0

    .line 99
    :cond_1
    return v2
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

.method public final hashCode()I
    .locals 6

    .line 1
    iget-boolean v0, p0, Lgem;->a:Z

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
    iget-object v4, p0, Lgem;->b:Ljava/lang/String;

    .line 14
    .line 15
    const v5, 0xf4243

    .line 16
    .line 17
    .line 18
    xor-int/2addr v0, v5

    .line 19
    mul-int/2addr v0, v5

    .line 20
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    xor-int/2addr v0, v4

    .line 25
    iget-boolean v4, p0, Lgem;->c:Z

    .line 26
    .line 27
    if-eq v3, v4, :cond_1

    .line 28
    .line 29
    move v4, v1

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v4, v2

    .line 32
    :goto_1
    mul-int/2addr v0, v5

    .line 33
    xor-int/2addr v0, v4

    .line 34
    mul-int/2addr v0, v5

    .line 35
    iget-boolean v4, p0, Lgem;->d:Z

    .line 36
    .line 37
    if-eq v3, v4, :cond_2

    .line 38
    .line 39
    move v4, v1

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    move v4, v2

    .line 42
    :goto_2
    xor-int/2addr v0, v4

    .line 43
    mul-int/2addr v0, v5

    .line 44
    iget-boolean v4, p0, Lgem;->e:Z

    .line 45
    .line 46
    if-eq v3, v4, :cond_3

    .line 47
    .line 48
    move v4, v1

    .line 49
    goto :goto_3

    .line 50
    :cond_3
    move v4, v2

    .line 51
    :goto_3
    xor-int/2addr v0, v4

    .line 52
    mul-int/2addr v0, v5

    .line 53
    iget-object v4, p0, Lgem;->f:Lgcw;

    .line 54
    .line 55
    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    xor-int/2addr v0, v4

    .line 60
    mul-int/2addr v0, v5

    .line 61
    iget-boolean v4, p0, Lgem;->k:Z

    .line 62
    .line 63
    if-eq v3, v4, :cond_4

    .line 64
    .line 65
    move v4, v1

    .line 66
    goto :goto_4

    .line 67
    :cond_4
    move v4, v2

    .line 68
    :goto_4
    xor-int/2addr v0, v4

    .line 69
    mul-int/2addr v0, v5

    .line 70
    iget-boolean v4, p0, Lgem;->l:Z

    .line 71
    .line 72
    if-eq v3, v4, :cond_5

    .line 73
    .line 74
    move v4, v1

    .line 75
    goto :goto_5

    .line 76
    :cond_5
    move v4, v2

    .line 77
    :goto_5
    xor-int/2addr v0, v4

    .line 78
    mul-int/2addr v0, v5

    .line 79
    iget-boolean v4, p0, Lgem;->g:Z

    .line 80
    .line 81
    if-eq v3, v4, :cond_6

    .line 82
    .line 83
    move v4, v1

    .line 84
    goto :goto_6

    .line 85
    :cond_6
    move v4, v2

    .line 86
    :goto_6
    xor-int/2addr v0, v4

    .line 87
    mul-int/2addr v0, v5

    .line 88
    iget-boolean v4, p0, Lgem;->h:Z

    .line 89
    .line 90
    if-eq v3, v4, :cond_7

    .line 91
    .line 92
    move v4, v1

    .line 93
    goto :goto_7

    .line 94
    :cond_7
    move v4, v2

    .line 95
    :goto_7
    xor-int/2addr v0, v4

    .line 96
    mul-int/2addr v0, v5

    .line 97
    iget-boolean v4, p0, Lgem;->m:Z

    .line 98
    .line 99
    if-eq v3, v4, :cond_8

    .line 100
    .line 101
    move v4, v1

    .line 102
    goto :goto_8

    .line 103
    :cond_8
    move v4, v2

    .line 104
    :goto_8
    xor-int/2addr v0, v4

    .line 105
    mul-int/2addr v0, v5

    .line 106
    iget-boolean v4, p0, Lgem;->i:Z

    .line 107
    .line 108
    if-eq v3, v4, :cond_9

    .line 109
    .line 110
    move v4, v1

    .line 111
    goto :goto_9

    .line 112
    :cond_9
    move v4, v2

    .line 113
    :goto_9
    xor-int/2addr v0, v4

    .line 114
    mul-int/2addr v0, v5

    .line 115
    iget-boolean p0, p0, Lgem;->j:Z

    .line 116
    .line 117
    if-eq v3, p0, :cond_a

    .line 118
    .line 119
    goto :goto_a

    .line 120
    :cond_a
    move v1, v2

    .line 121
    :goto_a
    xor-int p0, v0, v1

    .line 122
    .line 123
    return p0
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
    .locals 3

    .line 1
    iget-object v0, p0, Lgem;->f:Lgcw;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Ljava/lang/StringBuilder;

    .line 8
    .line 9
    const-string v2, "ScreenshotConfig{enableScreenshotNotificationSmartActions="

    .line 10
    .line 11
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-boolean v2, p0, Lgem;->a:Z

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v2, ", screenshotBoardingPassTsaPrecheckUrl="

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    iget-object v2, p0, Lgem;->b:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    const-string v2, ", canUseGPayToSaveBoardingPass="

    .line 30
    .line 31
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    iget-boolean v2, p0, Lgem;->c:Z

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v2, ", canUseGmsCoreToSaveBoardingPass="

    .line 40
    .line 41
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    iget-boolean v2, p0, Lgem;->d:Z

    .line 45
    .line 46
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    const-string v2, ", enableInWorkProfile="

    .line 50
    .line 51
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    iget-boolean v2, p0, Lgem;->e:Z

    .line 55
    .line 56
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string v2, ", lensScreenshotFeatures="

    .line 60
    .line 61
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v0, ", enableQuickShareSmartAction="

    .line 68
    .line 69
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    iget-boolean v0, p0, Lgem;->k:Z

    .line 73
    .line 74
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    const-string v0, ", enableCovidCardAction="

    .line 78
    .line 79
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    iget-boolean v0, p0, Lgem;->l:Z

    .line 83
    .line 84
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 85
    .line 86
    .line 87
    const-string v0, ", enableAddToWalletTitle="

    .line 88
    .line 89
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    iget-boolean v0, p0, Lgem;->g:Z

    .line 93
    .line 94
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const-string v0, ", enableBarhopperLateLoading="

    .line 98
    .line 99
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    iget-boolean v0, p0, Lgem;->h:Z

    .line 103
    .line 104
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    const-string v0, ", enableCovidCardInflateBuffer="

    .line 108
    .line 109
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    iget-boolean v0, p0, Lgem;->m:Z

    .line 113
    .line 114
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 115
    .line 116
    .line 117
    const-string v0, ", enableJwtPrivateKeyEarlyLoading="

    .line 118
    .line 119
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    .line 121
    .line 122
    iget-boolean v0, p0, Lgem;->i:Z

    .line 123
    .line 124
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 125
    .line 126
    .line 127
    const-string v0, ", enableWalletableResourceIntent="

    .line 128
    .line 129
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    .line 131
    .line 132
    iget-boolean p0, p0, Lgem;->j:Z

    .line 133
    .line 134
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    const-string p0, "}"

    .line 138
    .line 139
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object p0

    .line 146
    return-object p0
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
