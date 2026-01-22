.class public final Leik;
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
    .locals 3

    .line 1
    check-cast p1, Lnev;

    .line 2
    .line 3
    new-instance p0, Leii;

    .line 4
    .line 5
    invoke-direct {p0}, Leii;-><init>()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    invoke-virtual {p0, v0}, Leii;->b(Z)V

    .line 10
    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {p0, v1}, Leii;->a(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v1}, Leii;->c(I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, v1}, Leii;->d(I)V

    .line 20
    .line 21
    .line 22
    iget-boolean v1, p1, Lnev;->b:Z

    .line 23
    .line 24
    invoke-virtual {p0, v1}, Leii;->b(Z)V

    .line 25
    .line 26
    .line 27
    iget-wide v1, p1, Lnev;->a:J

    .line 28
    .line 29
    long-to-int v1, v1

    .line 30
    invoke-virtual {p0, v1}, Leii;->a(I)V

    .line 31
    .line 32
    .line 33
    iget-wide v1, p1, Lnev;->c:J

    .line 34
    .line 35
    long-to-int v1, v1

    .line 36
    invoke-virtual {p0, v1}, Leii;->c(I)V

    .line 37
    .line 38
    .line 39
    iget-wide v1, p1, Lnev;->d:J

    .line 40
    .line 41
    long-to-int p1, v1

    .line 42
    invoke-virtual {p0, p1}, Leii;->d(I)V

    .line 43
    .line 44
    .line 45
    iget-byte p1, p0, Leii;->e:B

    .line 46
    .line 47
    const/16 v1, 0xf

    .line 48
    .line 49
    if-eq p1, v1, :cond_4

    .line 50
    .line 51
    new-instance p1, Ljava/lang/StringBuilder;

    .line 52
    .line 53
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 54
    .line 55
    .line 56
    iget-byte v1, p0, Leii;->e:B

    .line 57
    .line 58
    and-int/2addr v0, v1

    .line 59
    if-nez v0, :cond_0

    .line 60
    .line 61
    const-string v0, " enableScheduledTasks"

    .line 62
    .line 63
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    :cond_0
    iget-byte v0, p0, Leii;->e:B

    .line 67
    .line 68
    and-int/lit8 v0, v0, 0x2

    .line 69
    .line 70
    if-nez v0, :cond_1

    .line 71
    .line 72
    const-string v0, " defaultLogSampleInterval"

    .line 73
    .line 74
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    :cond_1
    iget-byte v0, p0, Leii;->e:B

    .line 78
    .line 79
    and-int/lit8 v0, v0, 0x4

    .line 80
    .line 81
    if-nez v0, :cond_2

    .line 82
    .line 83
    const-string v0, " groupStatsLogSampleInterval"

    .line 84
    .line 85
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    :cond_2
    iget-byte p0, p0, Leii;->e:B

    .line 89
    .line 90
    and-int/lit8 p0, p0, 0x8

    .line 91
    .line 92
    if-nez p0, :cond_3

    .line 93
    .line 94
    const-string p0, " storageStatsLogSampleInterval"

    .line 95
    .line 96
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    .line 98
    .line 99
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 100
    .line 101
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object p1

    .line 105
    const-string v0, "Missing required properties:"

    .line 106
    .line 107
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    throw p0

    .line 115
    :cond_4
    new-instance p1, Leij;

    .line 116
    .line 117
    iget-boolean v0, p0, Leii;->a:Z

    .line 118
    .line 119
    iget v1, p0, Leii;->b:I

    .line 120
    .line 121
    iget v2, p0, Leii;->c:I

    .line 122
    .line 123
    iget p0, p0, Leii;->d:I

    .line 124
    .line 125
    invoke-direct {p1, v0, v1, v2, p0}, Leij;-><init>(ZIII)V

    .line 126
    .line 127
    .line 128
    return-object p1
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
