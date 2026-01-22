.class public final Lhtm;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:J

.field public final b:J

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:Lkzi;

.field public final g:Lkzi;

.field public final h:Lhtj;

.field public final i:I

.field public final j:I

.field private final k:Lpj;

.field private final l:F


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(JJIIILkzi;Lkzi;Lhtj;Lpj;FI)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lhtm;->a:J

    iput-wide p3, p0, Lhtm;->b:J

    iput p5, p0, Lhtm;->c:I

    iput p6, p0, Lhtm;->d:I

    iput p7, p0, Lhtm;->e:I

    iput-object p8, p0, Lhtm;->f:Lkzi;

    iput-object p9, p0, Lhtm;->g:Lkzi;

    iput-object p10, p0, Lhtm;->h:Lhtj;

    iput-object p11, p0, Lhtm;->k:Lpj;

    iput p12, p0, Lhtm;->l:F

    const/4 p1, 0x1

    iput p1, p0, Lhtm;->j:I

    iput p13, p0, Lhtm;->i:I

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
    instance-of v1, p1, Lhtm;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    check-cast p1, Lhtm;

    .line 11
    .line 12
    iget-wide v3, p0, Lhtm;->a:J

    .line 13
    .line 14
    iget-wide v5, p1, Lhtm;->a:J

    .line 15
    .line 16
    cmp-long v1, v3, v5

    .line 17
    .line 18
    if-nez v1, :cond_2

    .line 19
    .line 20
    iget-wide v3, p0, Lhtm;->b:J

    .line 21
    .line 22
    iget-wide v5, p1, Lhtm;->b:J

    .line 23
    .line 24
    cmp-long v1, v3, v5

    .line 25
    .line 26
    if-nez v1, :cond_2

    .line 27
    .line 28
    iget v1, p0, Lhtm;->c:I

    .line 29
    .line 30
    iget v3, p1, Lhtm;->c:I

    .line 31
    .line 32
    if-ne v1, v3, :cond_2

    .line 33
    .line 34
    iget v1, p0, Lhtm;->d:I

    .line 35
    .line 36
    iget v3, p1, Lhtm;->d:I

    .line 37
    .line 38
    if-ne v1, v3, :cond_2

    .line 39
    .line 40
    iget v1, p0, Lhtm;->e:I

    .line 41
    .line 42
    iget v3, p1, Lhtm;->e:I

    .line 43
    .line 44
    if-ne v1, v3, :cond_2

    .line 45
    .line 46
    iget-object v1, p0, Lhtm;->f:Lkzi;

    .line 47
    .line 48
    iget-object v3, p1, Lhtm;->f:Lkzi;

    .line 49
    .line 50
    invoke-virtual {v1, v3}, Lkzi;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_2

    .line 55
    .line 56
    iget-object v1, p0, Lhtm;->g:Lkzi;

    .line 57
    .line 58
    iget-object v3, p1, Lhtm;->g:Lkzi;

    .line 59
    .line 60
    invoke-virtual {v1, v3}, Lkzi;->equals(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    if-eqz v1, :cond_2

    .line 65
    .line 66
    iget-object v1, p0, Lhtm;->h:Lhtj;

    .line 67
    .line 68
    iget-object v3, p1, Lhtm;->h:Lhtj;

    .line 69
    .line 70
    invoke-virtual {v1, v3}, Lhtj;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-eqz v1, :cond_2

    .line 75
    .line 76
    iget-object v1, p0, Lhtm;->k:Lpj;

    .line 77
    .line 78
    iget-object v3, p1, Lhtm;->k:Lpj;

    .line 79
    .line 80
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-eqz v1, :cond_2

    .line 85
    .line 86
    iget v1, p0, Lhtm;->l:F

    .line 87
    .line 88
    iget v3, p1, Lhtm;->l:F

    .line 89
    .line 90
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    invoke-static {v3}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    if-ne v1, v3, :cond_2

    .line 99
    .line 100
    iget v1, p0, Lhtm;->j:I

    .line 101
    .line 102
    iget v3, p1, Lhtm;->j:I

    .line 103
    .line 104
    if-eqz v1, :cond_1

    .line 105
    .line 106
    if-ne v3, v0, :cond_2

    .line 107
    .line 108
    iget p0, p0, Lhtm;->i:I

    .line 109
    .line 110
    iget p1, p1, Lhtm;->i:I

    .line 111
    .line 112
    if-ne p0, p1, :cond_2

    .line 113
    .line 114
    return v0

    .line 115
    :cond_1
    const/4 p0, 0x0

    .line 116
    throw p0

    .line 117
    :cond_2
    return v2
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
    .locals 7

    .line 1
    iget-wide v0, p0, Lhtm;->b:J

    .line 2
    .line 3
    iget-wide v2, p0, Lhtm;->a:J

    .line 4
    .line 5
    const/16 v4, 0x20

    .line 6
    .line 7
    ushr-long v5, v2, v4

    .line 8
    .line 9
    xor-long/2addr v2, v5

    .line 10
    long-to-int v2, v2

    .line 11
    const v3, 0xf4243

    .line 12
    .line 13
    .line 14
    xor-int/2addr v2, v3

    .line 15
    mul-int/2addr v2, v3

    .line 16
    ushr-long v4, v0, v4

    .line 17
    .line 18
    xor-long/2addr v0, v4

    .line 19
    xor-int/lit16 v2, v2, 0x4d5

    .line 20
    .line 21
    mul-int/2addr v2, v3

    .line 22
    long-to-int v0, v0

    .line 23
    xor-int/2addr v0, v2

    .line 24
    mul-int/2addr v0, v3

    .line 25
    iget v1, p0, Lhtm;->c:I

    .line 26
    .line 27
    xor-int/2addr v0, v1

    .line 28
    mul-int/2addr v0, v3

    .line 29
    iget v1, p0, Lhtm;->d:I

    .line 30
    .line 31
    xor-int/2addr v0, v1

    .line 32
    mul-int/2addr v0, v3

    .line 33
    iget v1, p0, Lhtm;->e:I

    .line 34
    .line 35
    xor-int/2addr v0, v1

    .line 36
    mul-int/2addr v0, v3

    .line 37
    iget-object v1, p0, Lhtm;->g:Lkzi;

    .line 38
    .line 39
    const v2, 0x79a31aac

    .line 40
    .line 41
    .line 42
    xor-int/2addr v0, v2

    .line 43
    mul-int/2addr v0, v3

    .line 44
    invoke-virtual {v1}, Lkzi;->hashCode()I

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    xor-int/2addr v0, v1

    .line 49
    iget-object v1, p0, Lhtm;->h:Lhtj;

    .line 50
    .line 51
    mul-int/2addr v0, v3

    .line 52
    invoke-virtual {v1}, Lhtj;->hashCode()I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    xor-int/2addr v0, v1

    .line 57
    iget-object v1, p0, Lhtm;->k:Lpj;

    .line 58
    .line 59
    mul-int/2addr v0, v3

    .line 60
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 61
    .line 62
    .line 63
    move-result v1

    .line 64
    xor-int/2addr v0, v1

    .line 65
    iget v1, p0, Lhtm;->l:F

    .line 66
    .line 67
    mul-int/2addr v0, v3

    .line 68
    invoke-static {v1}, Ljava/lang/Float;->floatToIntBits(F)I

    .line 69
    .line 70
    .line 71
    move-result v1

    .line 72
    xor-int/2addr v0, v1

    .line 73
    iget v1, p0, Lhtm;->j:I

    .line 74
    .line 75
    invoke-static {v1}, La;->J(I)V

    .line 76
    .line 77
    .line 78
    mul-int/2addr v0, v3

    .line 79
    xor-int/lit16 v0, v0, 0x4d5

    .line 80
    .line 81
    mul-int/2addr v0, v3

    .line 82
    xor-int/lit8 v0, v0, 0x1

    .line 83
    .line 84
    mul-int/2addr v0, v3

    .line 85
    iget p0, p0, Lhtm;->i:I

    .line 86
    .line 87
    xor-int/2addr p0, v0

    .line 88
    return p0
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

.method public final toString()Ljava/lang/String;
    .locals 15

    .line 1
    iget v0, p0, Lhtm;->j:I

    .line 2
    .line 3
    iget-object v1, p0, Lhtm;->k:Lpj;

    .line 4
    .line 5
    iget-object v2, p0, Lhtm;->h:Lhtj;

    .line 6
    .line 7
    iget-object v3, p0, Lhtm;->g:Lkzi;

    .line 8
    .line 9
    iget-object v4, p0, Lhtm;->f:Lkzi;

    .line 10
    .line 11
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    const/4 v5, 0x1

    .line 28
    if-eq v0, v5, :cond_0

    .line 29
    .line 30
    const-string v0, "null"

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const-string v0, "RGB_BITMAP"

    .line 34
    .line 35
    :goto_0
    iget v5, p0, Lhtm;->l:F

    .line 36
    .line 37
    iget v6, p0, Lhtm;->e:I

    .line 38
    .line 39
    iget v7, p0, Lhtm;->d:I

    .line 40
    .line 41
    iget v8, p0, Lhtm;->c:I

    .line 42
    .line 43
    iget-wide v9, p0, Lhtm;->b:J

    .line 44
    .line 45
    iget-wide v11, p0, Lhtm;->a:J

    .line 46
    .line 47
    iget p0, p0, Lhtm;->i:I

    .line 48
    .line 49
    new-instance v13, Ljava/lang/StringBuilder;

    .line 50
    .line 51
    const-string v14, "Options{intervalMillis="

    .line 52
    .line 53
    invoke-direct {v13, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v13, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string v11, ", faceDetectionEnabled=false, exposureNanoSec="

    .line 60
    .line 61
    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v13, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v9, ", sensorISO="

    .line 68
    .line 69
    invoke-virtual {v13, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string v8, ", imageWidth="

    .line 76
    .line 77
    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v13, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v7, ", imageHeight="

    .line 84
    .line 85
    invoke-virtual {v13, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v13, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    const-string v6, ", autoExposureFpsRange="

    .line 92
    .line 93
    invoke-virtual {v13, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v13, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    const-string v4, ", streamUseCase="

    .line 100
    .line 101
    invoke-virtual {v13, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v13, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    const-string v3, ", cameraType="

    .line 108
    .line 109
    invoke-virtual {v13, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v13, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    const-string v2, ", cameraSelector="

    .line 116
    .line 117
    invoke-virtual {v13, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string v1, ", zoomLevel="

    .line 124
    .line 125
    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    const-string v1, ", videoStabilization=false, outputFormat="

    .line 132
    .line 133
    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    const-string v0, ", oomOffset="

    .line 140
    .line 141
    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v13, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    const-string p0, "}"

    .line 148
    .line 149
    invoke-virtual {v13, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    return-object p0
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method
