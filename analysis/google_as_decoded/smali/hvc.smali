.class public final Lhvc;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Z

.field public b:B

.field private c:Z

.field private d:Lkzi;

.field private e:Lkzi;

.field private f:Lkzi;

.field private g:Lkzi;

.field private h:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>([B)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object p1, Lkyi;->a:Lkyi;

    iput-object p1, p0, Lhvc;->d:Lkzi;

    iput-object p1, p0, Lhvc;->e:Lkzi;

    iput-object p1, p0, Lhvc;->f:Lkzi;

    iput-object p1, p0, Lhvc;->g:Lkzi;

    return-void
.end method


# virtual methods
.method public final a()Lhvd;
    .locals 11

    .line 1
    iget-byte v0, p0, Lhvc;->b:B

    .line 2
    .line 3
    const/16 v1, 0xf

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eq v0, v1, :cond_4

    .line 7
    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    iget-byte v1, p0, Lhvc;->b:B

    .line 14
    .line 15
    and-int/2addr v1, v2

    .line 16
    if-nez v1, :cond_0

    .line 17
    .line 18
    const-string v1, " includeAllGroups"

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    :cond_0
    iget-byte v1, p0, Lhvc;->b:B

    .line 24
    .line 25
    and-int/lit8 v1, v1, 0x2

    .line 26
    .line 27
    if-nez v1, :cond_1

    .line 28
    .line 29
    const-string v1, " groupWithNoAccountOnly"

    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    :cond_1
    iget-byte v1, p0, Lhvc;->b:B

    .line 35
    .line 36
    and-int/lit8 v1, v1, 0x4

    .line 37
    .line 38
    if-nez v1, :cond_2

    .line 39
    .line 40
    const-string v1, " preserveZipDirectories"

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    :cond_2
    iget-byte p0, p0, Lhvc;->b:B

    .line 46
    .line 47
    and-int/lit8 p0, p0, 0x8

    .line 48
    .line 49
    if-nez p0, :cond_3

    .line 50
    .line 51
    const-string p0, " verifyIsolatedStructure"

    .line 52
    .line 53
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    const-string v1, "Missing required properties:"

    .line 63
    .line 64
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    throw p0

    .line 72
    :cond_4
    new-instance v0, Lhvd;

    .line 73
    .line 74
    iget-boolean v4, p0, Lhvc;->c:Z

    .line 75
    .line 76
    iget-object v5, p0, Lhvc;->d:Lkzi;

    .line 77
    .line 78
    iget-object v6, p0, Lhvc;->e:Lkzi;

    .line 79
    .line 80
    iget-object v7, p0, Lhvc;->f:Lkzi;

    .line 81
    .line 82
    iget-object v8, p0, Lhvc;->g:Lkzi;

    .line 83
    .line 84
    iget-boolean v9, p0, Lhvc;->h:Z

    .line 85
    .line 86
    iget-boolean v10, p0, Lhvc;->a:Z

    .line 87
    .line 88
    move-object v3, v0

    .line 89
    invoke-direct/range {v3 .. v10}, Lhvd;-><init>(ZLkzi;Lkzi;Lkzi;Lkzi;ZZ)V

    .line 90
    .line 91
    .line 92
    iget-boolean p0, v0, Lhvd;->a:Z

    .line 93
    .line 94
    if-eqz p0, :cond_5

    .line 95
    .line 96
    invoke-static {v2}, Lhgz;->aa(Z)V

    .line 97
    .line 98
    .line 99
    invoke-static {v2}, Lhgz;->aa(Z)V

    .line 100
    .line 101
    .line 102
    invoke-static {v2}, Lhgz;->aa(Z)V

    .line 103
    .line 104
    .line 105
    invoke-static {v2}, Lhgz;->aa(Z)V

    .line 106
    .line 107
    .line 108
    invoke-static {v2}, Lhgz;->aa(Z)V

    .line 109
    .line 110
    .line 111
    goto :goto_0

    .line 112
    :cond_5
    const/4 p0, 0x0

    .line 113
    const-string v1, "Request must provide a group name prefix or a source to filter by"

    .line 114
    .line 115
    invoke-static {p0, v1}, Lhgz;->ab(ZLjava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    :goto_0
    return-object v0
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

.method public final b(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lhvc;->c:Z

    .line 2
    .line 3
    iget-byte p1, p0, Lhvc;->b:B

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    int-to-byte p1, p1

    .line 8
    iput-byte p1, p0, Lhvc;->b:B

    .line 9
    .line 10
    return-void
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

.method public final c(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lhvc;->h:Z

    .line 2
    .line 3
    iget-byte p1, p0, Lhvc;->b:B

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x4

    .line 6
    .line 7
    int-to-byte p1, p1

    .line 8
    iput-byte p1, p0, Lhvc;->b:B

    .line 9
    .line 10
    return-void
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
