.class final Lehx;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ledl;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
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


# virtual methods
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, Lnes;

    .line 2
    .line 3
    new-instance p0, Lehu;

    .line 4
    .line 5
    invoke-direct {p0}, Lehu;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-virtual {p0, v0}, Lehu;->e(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, v0}, Lehu;->b(Z)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lehu;->c(Z)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Lehu;->d(Z)V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x0

    .line 22
    invoke-virtual {p0, v1}, Lehu;->a(Z)V

    .line 23
    .line 24
    .line 25
    iget-wide v2, p1, Lnes;->c:J

    .line 26
    .line 27
    long-to-int v2, v2

    .line 28
    invoke-virtual {p0, v2}, Lehu;->e(I)V

    .line 29
    .line 30
    .line 31
    iget-boolean v2, p1, Lnes;->b:Z

    .line 32
    .line 33
    invoke-virtual {p0, v2}, Lehu;->d(Z)V

    .line 34
    .line 35
    .line 36
    iget-boolean p1, p1, Lnes;->a:Z

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Lehu;->a(Z)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0, v1}, Lehu;->b(Z)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0, v1}, Lehu;->c(Z)V

    .line 45
    .line 46
    .line 47
    iget-byte p1, p0, Lehu;->f:B

    .line 48
    .line 49
    const/16 v1, 0x1f

    .line 50
    .line 51
    if-eq p1, v1, :cond_5

    .line 52
    .line 53
    new-instance p1, Ljava/lang/StringBuilder;

    .line 54
    .line 55
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 56
    .line 57
    .line 58
    iget-byte v1, p0, Lehu;->f:B

    .line 59
    .line 60
    and-int/2addr v0, v1

    .line 61
    if-nez v0, :cond_0

    .line 62
    .line 63
    const-string v0, " silentFeedbackCrashRate"

    .line 64
    .line 65
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    :cond_0
    iget-byte v0, p0, Lehu;->f:B

    .line 69
    .line 70
    and-int/lit8 v0, v0, 0x2

    .line 71
    .line 72
    if-nez v0, :cond_1

    .line 73
    .line 74
    const-string v0, " enableUncaughtExceptionCounter"

    .line 75
    .line 76
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    :cond_1
    iget-byte v0, p0, Lehu;->f:B

    .line 80
    .line 81
    and-int/lit8 v0, v0, 0x4

    .line 82
    .line 83
    if-nez v0, :cond_2

    .line 84
    .line 85
    const-string v0, " enableGmsSilentFeedback"

    .line 86
    .line 87
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    :cond_2
    iget-byte v0, p0, Lehu;->f:B

    .line 91
    .line 92
    and-int/lit8 v0, v0, 0x8

    .line 93
    .line 94
    if-nez v0, :cond_3

    .line 95
    .line 96
    const-string v0, " enableGmsSilentFeedbackAsDefaultExceptionHandler"

    .line 97
    .line 98
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    :cond_3
    iget-byte p0, p0, Lehu;->f:B

    .line 102
    .line 103
    and-int/lit8 p0, p0, 0x10

    .line 104
    .line 105
    if-nez p0, :cond_4

    .line 106
    .line 107
    const-string p0, " enableDebugHprofDumps"

    .line 108
    .line 109
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 113
    .line 114
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    const-string v0, "Missing required properties:"

    .line 119
    .line 120
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object p1

    .line 124
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 125
    .line 126
    .line 127
    throw p0

    .line 128
    :cond_5
    new-instance p1, Lehv;

    .line 129
    .line 130
    iget v1, p0, Lehu;->a:I

    .line 131
    .line 132
    iget-boolean v2, p0, Lehu;->b:Z

    .line 133
    .line 134
    iget-boolean v3, p0, Lehu;->c:Z

    .line 135
    .line 136
    iget-boolean v4, p0, Lehu;->d:Z

    .line 137
    .line 138
    iget-boolean v5, p0, Lehu;->e:Z

    .line 139
    .line 140
    move-object v0, p1

    .line 141
    invoke-direct/range {v0 .. v5}, Lehv;-><init>(IZZZZ)V

    .line 142
    .line 143
    .line 144
    return-object p1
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
