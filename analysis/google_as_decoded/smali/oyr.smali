.class public final Loyr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lozi;


# instance fields
.field private final a:Loyl;

.field private final b:Ljava/util/zip/Inflater;

.field private c:I

.field private d:Z


# direct methods
.method public constructor <init>(Loyl;Ljava/util/zip/Inflater;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Loyr;->a:Loyl;

    .line 5
    .line 6
    iput-object p2, p0, Loyr;->b:Ljava/util/zip/Inflater;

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
    .line 19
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
.end method


# virtual methods
.method public final a()Lozk;
    .locals 0

    .line 1
    iget-object p0, p0, Loyr;->a:Loyl;

    .line 2
    .line 3
    invoke-interface {p0}, Loyl;->a()Lozk;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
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

.method public final b(Loyj;J)J
    .locals 2

    .line 1
    :goto_0
    invoke-virtual {p0, p1}, Loyr;->c(Loyj;)J

    .line 2
    .line 3
    .line 4
    move-result-wide p2

    .line 5
    const-wide/16 v0, 0x0

    .line 6
    .line 7
    cmp-long v0, p2, v0

    .line 8
    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    return-wide p2

    .line 12
    :cond_0
    iget-object p2, p0, Loyr;->b:Ljava/util/zip/Inflater;

    .line 13
    .line 14
    invoke-virtual {p2}, Ljava/util/zip/Inflater;->finished()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_3

    .line 19
    .line 20
    iget-object p2, p0, Loyr;->b:Ljava/util/zip/Inflater;

    .line 21
    .line 22
    invoke-virtual {p2}, Ljava/util/zip/Inflater;->needsDictionary()Z

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    if-eqz p2, :cond_1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_1
    iget-object p2, p0, Loyr;->a:Loyl;

    .line 30
    .line 31
    invoke-interface {p2}, Loyl;->z()Z

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    if-nez p2, :cond_2

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    new-instance p0, Ljava/io/EOFException;

    .line 39
    .line 40
    const-string p1, "source exhausted prematurely"

    .line 41
    .line 42
    invoke-direct {p0, p1}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p0

    .line 46
    :cond_3
    :goto_1
    const-wide/16 p0, -0x1

    .line 47
    .line 48
    return-wide p0
    .line 49
    .line 50
.end method

.method public final c(Loyj;)J
    .locals 6

    .line 1
    iget-boolean v0, p0, Loyr;->d:Z

    .line 2
    .line 3
    if-nez v0, :cond_5

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    :try_start_0
    invoke-virtual {p1, v0}, Loyj;->t(I)Lozd;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget v1, v0, Lozd;->c:I

    .line 11
    .line 12
    rsub-int v1, v1, 0x2000

    .line 13
    .line 14
    int-to-long v1, v1

    .line 15
    const-wide/16 v3, 0x2000

    .line 16
    .line 17
    invoke-static {v3, v4, v1, v2}, Ljava/lang/Math;->min(JJ)J

    .line 18
    .line 19
    .line 20
    move-result-wide v1

    .line 21
    long-to-int v1, v1

    .line 22
    iget-object v2, p0, Loyr;->b:Ljava/util/zip/Inflater;

    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/util/zip/Inflater;->needsInput()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object v2, p0, Loyr;->a:Loyl;

    .line 32
    .line 33
    invoke-interface {v2}, Loyl;->z()Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_1

    .line 38
    .line 39
    iget-object v2, p0, Loyr;->a:Loyl;

    .line 40
    .line 41
    check-cast v2, Lozc;

    .line 42
    .line 43
    iget-object v2, v2, Lozc;->b:Loyj;

    .line 44
    .line 45
    iget-object v2, v2, Loyj;->a:Lozd;

    .line 46
    .line 47
    invoke-static {v2}, Logo;->b(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    iget v3, v2, Lozd;->c:I

    .line 51
    .line 52
    iget v4, v2, Lozd;->b:I

    .line 53
    .line 54
    sub-int/2addr v3, v4

    .line 55
    iput v3, p0, Loyr;->c:I

    .line 56
    .line 57
    iget-object v5, p0, Loyr;->b:Ljava/util/zip/Inflater;

    .line 58
    .line 59
    iget-object v2, v2, Lozd;->a:[B

    .line 60
    .line 61
    invoke-virtual {v5, v2, v4, v3}, Ljava/util/zip/Inflater;->setInput([BII)V

    .line 62
    .line 63
    .line 64
    :cond_1
    :goto_0
    iget-object v2, p0, Loyr;->b:Ljava/util/zip/Inflater;

    .line 65
    .line 66
    iget-object v3, v0, Lozd;->a:[B

    .line 67
    .line 68
    iget v4, v0, Lozd;->c:I

    .line 69
    .line 70
    invoke-virtual {v2, v3, v4, v1}, Ljava/util/zip/Inflater;->inflate([BII)I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    iget v2, p0, Loyr;->c:I

    .line 75
    .line 76
    if-eqz v2, :cond_2

    .line 77
    .line 78
    iget-object v3, p0, Loyr;->b:Ljava/util/zip/Inflater;

    .line 79
    .line 80
    invoke-virtual {v3}, Ljava/util/zip/Inflater;->getRemaining()I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    sub-int/2addr v2, v3

    .line 85
    iget v3, p0, Loyr;->c:I

    .line 86
    .line 87
    sub-int/2addr v3, v2

    .line 88
    iput v3, p0, Loyr;->c:I

    .line 89
    .line 90
    iget-object p0, p0, Loyr;->a:Loyl;

    .line 91
    .line 92
    int-to-long v2, v2

    .line 93
    invoke-interface {p0, v2, v3}, Loyl;->y(J)V

    .line 94
    .line 95
    .line 96
    :cond_2
    if-lez v1, :cond_3

    .line 97
    .line 98
    iget p0, v0, Lozd;->c:I

    .line 99
    .line 100
    add-int/2addr p0, v1

    .line 101
    iput p0, v0, Lozd;->c:I

    .line 102
    .line 103
    iget-wide v2, p1, Loyj;->b:J

    .line 104
    .line 105
    int-to-long v0, v1

    .line 106
    add-long/2addr v2, v0

    .line 107
    iput-wide v2, p1, Loyj;->b:J

    .line 108
    .line 109
    return-wide v0

    .line 110
    :cond_3
    iget p0, v0, Lozd;->b:I

    .line 111
    .line 112
    iget v1, v0, Lozd;->c:I

    .line 113
    .line 114
    if-ne p0, v1, :cond_4

    .line 115
    .line 116
    invoke-virtual {v0}, Lozd;->a()Lozd;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    iput-object p0, p1, Loyj;->a:Lozd;

    .line 121
    .line 122
    invoke-static {v0}, Loze;->b(Lozd;)V
    :try_end_0
    .catch Ljava/util/zip/DataFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 123
    .line 124
    .line 125
    :cond_4
    const-wide/16 p0, 0x0

    .line 126
    .line 127
    return-wide p0

    .line 128
    :catch_0
    move-exception p0

    .line 129
    new-instance p1, Ljava/io/IOException;

    .line 130
    .line 131
    invoke-direct {p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    .line 132
    .line 133
    .line 134
    throw p1

    .line 135
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 136
    .line 137
    const-string p1, "closed"

    .line 138
    .line 139
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    throw p0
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

.method public final close()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Loyr;->d:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Loyr;->b:Ljava/util/zip/Inflater;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/zip/Inflater;->end()V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Loyr;->d:Z

    .line 13
    .line 14
    iget-object p0, p0, Loyr;->a:Loyl;

    .line 15
    .line 16
    invoke-interface {p0}, Loyl;->close()V

    .line 17
    .line 18
    .line 19
    return-void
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
