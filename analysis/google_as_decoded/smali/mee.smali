.class final Lmee;
.super Lmdo;
.source "PG"


# instance fields
.field private final a:Liht;

.field private final b:Lmgu;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Liht;Lmgu;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lmdo;-><init>()V

    iput-object p1, p0, Lmee;->a:Liht;

    if-eqz p2, :cond_0

    iput-object p2, p0, Lmee;->b:Lmgu;

    return-void

    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    const-string p1, "Null message"

    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final synthetic a(Lmdl;)Lmdl;
    .locals 3

    .line 1
    iget-object v0, p0, Lmee;->b:Lmgu;

    .line 2
    .line 3
    iget v0, v0, Lmgu;->b:I

    .line 4
    .line 5
    invoke-static {v0}, Lmgl;->a(I)Lmgl;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast p1, Lmdp;

    .line 10
    .line 11
    invoke-virtual {p1}, Lmdp;->c()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lmee;->a:Liht;

    .line 20
    .line 21
    const-string v2, "Dispatching message %s to %s"

    .line 22
    .line 23
    invoke-virtual {v1, v2, v0}, Liht;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lmee;->b:Lmgu;

    .line 27
    .line 28
    iget v0, v0, Lmgu;->b:I

    .line 29
    .line 30
    invoke-static {v0}, Lmgl;->a(I)Lmgl;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Lmgl;->ordinal()I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    const/4 v1, 0x1

    .line 39
    if-eqz v0, :cond_4

    .line 40
    .line 41
    const/4 v2, 0x2

    .line 42
    if-eq v0, v1, :cond_2

    .line 43
    .line 44
    if-ne v0, v2, :cond_1

    .line 45
    .line 46
    iget-object p0, p0, Lmee;->b:Lmgu;

    .line 47
    .line 48
    iget v0, p0, Lmgu;->b:I

    .line 49
    .line 50
    const/4 v1, 0x3

    .line 51
    if-ne v0, v1, :cond_0

    .line 52
    .line 53
    iget-object p0, p0, Lmgu;->c:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast p0, Lmgk;

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    sget-object p0, Lmgk;->a:Lmgk;

    .line 59
    .line 60
    :goto_0
    invoke-virtual {p1, p0}, Lmdp;->g(Lmgk;)Lmdp;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    goto :goto_3

    .line 65
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 66
    .line 67
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 68
    .line 69
    iget-object p0, p0, Lmee;->b:Lmgu;

    .line 70
    .line 71
    iget p0, p0, Lmgu;->b:I

    .line 72
    .line 73
    invoke-static {p0}, Lmgl;->a(I)Lmgl;

    .line 74
    .line 75
    .line 76
    move-result-object p0

    .line 77
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p0

    .line 81
    const-string v1, "Unrecognized message type: %s"

    .line 82
    .line 83
    invoke-static {v0, v1, p0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw p1

    .line 91
    :cond_2
    iget-object p0, p0, Lmee;->b:Lmgu;

    .line 92
    .line 93
    iget v0, p0, Lmgu;->b:I

    .line 94
    .line 95
    if-ne v0, v2, :cond_3

    .line 96
    .line 97
    iget-object p0, p0, Lmgu;->c:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast p0, Lmgt;

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_3
    sget-object p0, Lmgt;->a:Lmgt;

    .line 103
    .line 104
    :goto_1
    invoke-virtual {p1, p0}, Lmdp;->i(Lmgt;)Lmdp;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    goto :goto_3

    .line 109
    :cond_4
    iget-object p0, p0, Lmee;->b:Lmgu;

    .line 110
    .line 111
    iget v0, p0, Lmgu;->b:I

    .line 112
    .line 113
    if-ne v0, v1, :cond_5

    .line 114
    .line 115
    iget-object p0, p0, Lmgu;->c:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast p0, Lmgq;

    .line 118
    .line 119
    goto :goto_2

    .line 120
    :cond_5
    sget-object p0, Lmgq;->a:Lmgq;

    .line 121
    .line 122
    :goto_2
    invoke-virtual {p1, p0}, Lmdp;->h(Lmgq;)Lmdp;

    .line 123
    .line 124
    .line 125
    move-result-object p0

    .line 126
    :goto_3
    return-object p0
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
    instance-of v1, p1, Lmee;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    check-cast p1, Lmee;

    .line 11
    .line 12
    iget-object v1, p0, Lmee;->a:Liht;

    .line 13
    .line 14
    iget-object v3, p1, Lmee;->a:Liht;

    .line 15
    .line 16
    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    iget-object p0, p0, Lmee;->b:Lmgu;

    .line 23
    .line 24
    iget-object p1, p1, Lmee;->b:Lmgu;

    .line 25
    .line 26
    invoke-virtual {p0, p1}, Lmnz;->equals(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_1

    .line 31
    .line 32
    return v0

    .line 33
    :cond_1
    return v2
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

.method public final hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lmee;->a:Liht;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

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
    iget-object p0, p0, Lmee;->b:Lmgu;

    .line 12
    .line 13
    mul-int/2addr v0, v1

    .line 14
    invoke-virtual {p0}, Lmnz;->hashCode()I

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    xor-int/2addr p0, v0

    .line 19
    return p0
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
    .locals 3

    .line 1
    iget-object v0, p0, Lmee;->b:Lmgu;

    .line 2
    .line 3
    iget-object p0, p0, Lmee;->a:Liht;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v2, "ServerToClientMessageEvent{logger="

    .line 16
    .line 17
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string p0, ", message="

    .line 24
    .line 25
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string p0, "}"

    .line 32
    .line 33
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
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
