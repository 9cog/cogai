.class public final Lhuw;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lkzi;

.field public final c:Lkzi;

.field public final d:Lkzi;

.field public final e:Lkzi;

.field public final f:Lkzi;

.field public final g:Lkzi;

.field public final h:Lkzi;

.field public final i:J

.field public final j:Z

.field public final k:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Ljava/lang/String;Lkzi;Lkzi;Lkzi;Lkzi;Lkzi;Lkzi;Lkzi;JIZ)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhuw;->a:Ljava/lang/String;

    iput-object p2, p0, Lhuw;->b:Lkzi;

    iput-object p3, p0, Lhuw;->c:Lkzi;

    iput-object p4, p0, Lhuw;->d:Lkzi;

    iput-object p5, p0, Lhuw;->e:Lkzi;

    iput-object p6, p0, Lhuw;->f:Lkzi;

    iput-object p7, p0, Lhuw;->g:Lkzi;

    iput-object p8, p0, Lhuw;->h:Lkzi;

    iput-wide p9, p0, Lhuw;->i:J

    iput p11, p0, Lhuw;->k:I

    iput-boolean p12, p0, Lhuw;->j:Z

    return-void
.end method

.method public static a()Lhuv;
    .locals 5

    .line 1
    new-instance v0, Lhuv;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lhuv;-><init>([B)V

    .line 5
    .line 6
    .line 7
    iget-byte v1, v0, Lhuv;->f:B

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    or-int/2addr v1, v2

    .line 11
    int-to-byte v1, v1

    .line 12
    iput-byte v1, v0, Lhuv;->f:B

    .line 13
    .line 14
    const-wide/16 v3, 0x0

    .line 15
    .line 16
    invoke-virtual {v0, v3, v4}, Lhuv;->c(J)V

    .line 17
    .line 18
    .line 19
    const/4 v1, 0x2

    .line 20
    iput v1, v0, Lhuv;->g:I

    .line 21
    .line 22
    iget-byte v1, v0, Lhuv;->f:B

    .line 23
    .line 24
    iput-boolean v2, v0, Lhuv;->e:Z

    .line 25
    .line 26
    or-int/lit8 v1, v1, 0xc

    .line 27
    .line 28
    int-to-byte v1, v1

    .line 29
    iput-byte v1, v0, Lhuv;->f:B

    .line 30
    .line 31
    return-object v0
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
    instance-of v1, p1, Lhuw;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_2

    .line 9
    .line 10
    check-cast p1, Lhuw;

    .line 11
    .line 12
    iget-object v1, p0, Lhuw;->a:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v3, p1, Lhuw;->a:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    iget-object v1, p0, Lhuw;->b:Lkzi;

    .line 23
    .line 24
    iget-object v3, p1, Lhuw;->b:Lkzi;

    .line 25
    .line 26
    invoke-virtual {v1, v3}, Lkzi;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_2

    .line 31
    .line 32
    iget-object v1, p0, Lhuw;->c:Lkzi;

    .line 33
    .line 34
    iget-object v3, p1, Lhuw;->c:Lkzi;

    .line 35
    .line 36
    invoke-virtual {v1, v3}, Lkzi;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-eqz v1, :cond_2

    .line 41
    .line 42
    iget-object v1, p0, Lhuw;->d:Lkzi;

    .line 43
    .line 44
    iget-object v3, p1, Lhuw;->d:Lkzi;

    .line 45
    .line 46
    invoke-virtual {v1, v3}, Lkzi;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v1

    .line 50
    if-eqz v1, :cond_2

    .line 51
    .line 52
    iget-object v1, p0, Lhuw;->e:Lkzi;

    .line 53
    .line 54
    iget-object v3, p1, Lhuw;->e:Lkzi;

    .line 55
    .line 56
    invoke-virtual {v1, v3}, Lkzi;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_2

    .line 61
    .line 62
    iget-object v1, p0, Lhuw;->f:Lkzi;

    .line 63
    .line 64
    iget-object v3, p1, Lhuw;->f:Lkzi;

    .line 65
    .line 66
    invoke-virtual {v1, v3}, Lkzi;->equals(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-eqz v1, :cond_2

    .line 71
    .line 72
    iget-object v1, p0, Lhuw;->g:Lkzi;

    .line 73
    .line 74
    iget-object v3, p1, Lhuw;->g:Lkzi;

    .line 75
    .line 76
    invoke-virtual {v1, v3}, Lkzi;->equals(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    if-eqz v1, :cond_2

    .line 81
    .line 82
    iget-object v1, p0, Lhuw;->h:Lkzi;

    .line 83
    .line 84
    iget-object v3, p1, Lhuw;->h:Lkzi;

    .line 85
    .line 86
    invoke-virtual {v1, v3}, Lkzi;->equals(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_2

    .line 91
    .line 92
    iget-wide v3, p0, Lhuw;->i:J

    .line 93
    .line 94
    iget-wide v5, p1, Lhuw;->i:J

    .line 95
    .line 96
    cmp-long v1, v3, v5

    .line 97
    .line 98
    if-nez v1, :cond_2

    .line 99
    .line 100
    iget v1, p0, Lhuw;->k:I

    .line 101
    .line 102
    iget v3, p1, Lhuw;->k:I

    .line 103
    .line 104
    if-eqz v1, :cond_1

    .line 105
    .line 106
    if-ne v1, v3, :cond_2

    .line 107
    .line 108
    iget-boolean p0, p0, Lhuw;->j:Z

    .line 109
    .line 110
    iget-boolean p1, p1, Lhuw;->j:Z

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
    .locals 10

    .line 1
    iget-object v0, p0, Lhuw;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const v1, 0xf4243

    .line 8
    .line 9
    .line 10
    xor-int/2addr v0, v1

    .line 11
    mul-int/2addr v0, v1

    .line 12
    const v2, 0x79a31aac

    .line 13
    .line 14
    .line 15
    xor-int/2addr v0, v2

    .line 16
    mul-int/2addr v0, v1

    .line 17
    iget-object v3, p0, Lhuw;->d:Lkzi;

    .line 18
    .line 19
    xor-int/2addr v0, v2

    .line 20
    mul-int/2addr v0, v1

    .line 21
    invoke-virtual {v3}, Lkzi;->hashCode()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    xor-int/2addr v0, v3

    .line 26
    iget-object v3, p0, Lhuw;->e:Lkzi;

    .line 27
    .line 28
    mul-int/2addr v0, v1

    .line 29
    invoke-virtual {v3}, Lkzi;->hashCode()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    xor-int/2addr v0, v3

    .line 34
    mul-int/2addr v0, v1

    .line 35
    iget-object v3, p0, Lhuw;->g:Lkzi;

    .line 36
    .line 37
    xor-int/2addr v0, v2

    .line 38
    mul-int/2addr v0, v1

    .line 39
    invoke-virtual {v3}, Lkzi;->hashCode()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    xor-int/2addr v0, v2

    .line 44
    iget-object v2, p0, Lhuw;->h:Lkzi;

    .line 45
    .line 46
    mul-int/2addr v0, v1

    .line 47
    invoke-virtual {v2}, Lkzi;->hashCode()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    xor-int/2addr v0, v2

    .line 52
    iget v2, p0, Lhuw;->k:I

    .line 53
    .line 54
    invoke-static {v2}, La;->J(I)V

    .line 55
    .line 56
    .line 57
    const/4 v3, 0x1

    .line 58
    iget-boolean v4, p0, Lhuw;->j:Z

    .line 59
    .line 60
    const/16 v5, 0x4d5

    .line 61
    .line 62
    if-eq v3, v4, :cond_0

    .line 63
    .line 64
    move v3, v5

    .line 65
    goto :goto_0

    .line 66
    :cond_0
    const/16 v3, 0x4cf

    .line 67
    .line 68
    :goto_0
    iget-wide v6, p0, Lhuw;->i:J

    .line 69
    .line 70
    const p0, -0x2aff6277

    .line 71
    .line 72
    .line 73
    mul-int/2addr v0, p0

    .line 74
    const/16 p0, 0x20

    .line 75
    .line 76
    ushr-long v8, v6, p0

    .line 77
    .line 78
    xor-long/2addr v6, v8

    .line 79
    long-to-int p0, v6

    .line 80
    xor-int/2addr p0, v0

    .line 81
    mul-int/2addr p0, v1

    .line 82
    xor-int/2addr p0, v2

    .line 83
    mul-int/2addr p0, v1

    .line 84
    xor-int/2addr p0, v5

    .line 85
    mul-int/2addr p0, v1

    .line 86
    xor-int/2addr p0, v3

    .line 87
    return p0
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

.method public final toString()Ljava/lang/String;
    .locals 13

    .line 1
    iget v0, p0, Lhuw;->k:I

    .line 2
    .line 3
    iget-object v1, p0, Lhuw;->h:Lkzi;

    .line 4
    .line 5
    iget-object v2, p0, Lhuw;->g:Lkzi;

    .line 6
    .line 7
    iget-object v3, p0, Lhuw;->f:Lkzi;

    .line 8
    .line 9
    iget-object v4, p0, Lhuw;->e:Lkzi;

    .line 10
    .line 11
    iget-object v5, p0, Lhuw;->d:Lkzi;

    .line 12
    .line 13
    iget-object v6, p0, Lhuw;->c:Lkzi;

    .line 14
    .line 15
    iget-object v7, p0, Lhuw;->b:Lkzi;

    .line 16
    .line 17
    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v7

    .line 21
    invoke-static {v6}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    const/4 v8, 0x1

    .line 46
    if-eq v0, v8, :cond_1

    .line 47
    .line 48
    const/4 v8, 0x2

    .line 49
    if-eq v0, v8, :cond_0

    .line 50
    .line 51
    const-string v0, "null"

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_0
    const-string v0, "ALL"

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    const-string v0, "NONE"

    .line 58
    .line 59
    :goto_0
    iget-wide v8, p0, Lhuw;->i:J

    .line 60
    .line 61
    iget-object v10, p0, Lhuw;->a:Ljava/lang/String;

    .line 62
    .line 63
    iget-boolean p0, p0, Lhuw;->j:Z

    .line 64
    .line 65
    new-instance v11, Ljava/lang/StringBuilder;

    .line 66
    .line 67
    const-string v12, "DownloadFileGroupRequest{groupName="

    .line 68
    .line 69
    invoke-direct {v11, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const-string v10, ", accountOptional="

    .line 76
    .line 77
    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    const-string v7, ", variantIdOptional="

    .line 84
    .line 85
    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 89
    .line 90
    .line 91
    const-string v6, ", contentTitleOptional="

    .line 92
    .line 93
    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    .line 95
    .line 96
    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    const-string v5, ", contentTextOptional="

    .line 100
    .line 101
    invoke-virtual {v11, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    .line 103
    .line 104
    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    .line 106
    .line 107
    const-string v4, ", contentIntentOptional="

    .line 108
    .line 109
    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    const-string v3, ", downloadConditionsOptional="

    .line 116
    .line 117
    invoke-virtual {v11, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string v2, ", listenerOptional="

    .line 124
    .line 125
    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    const-string v1, ", groupSizeBytes=0, groupSizeBytesLong="

    .line 132
    .line 133
    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {v11, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    const-string v1, ", showNotifications="

    .line 140
    .line 141
    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    .line 146
    .line 147
    const-string v0, ", preserveZipDirectories=false, verifyIsolatedStructure="

    .line 148
    .line 149
    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    invoke-virtual {v11, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    const-string p0, "}"

    .line 156
    .line 157
    invoke-virtual {v11, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object p0

    .line 164
    return-object p0
.end method
