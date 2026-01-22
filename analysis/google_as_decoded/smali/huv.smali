.class public final Lhuv;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Lkzi;

.field public b:Lkzi;

.field public c:Lkzi;

.field public d:Lkzi;

.field public e:Z

.field public f:B

.field public g:I

.field private h:Ljava/lang/String;

.field private i:Lkzi;

.field private j:Lkzi;

.field private k:Lkzi;

.field private l:J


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

    iput-object p1, p0, Lhuv;->i:Lkzi;

    iput-object p1, p0, Lhuv;->j:Lkzi;

    iput-object p1, p0, Lhuv;->a:Lkzi;

    iput-object p1, p0, Lhuv;->b:Lkzi;

    iput-object p1, p0, Lhuv;->k:Lkzi;

    iput-object p1, p0, Lhuv;->c:Lkzi;

    iput-object p1, p0, Lhuv;->d:Lkzi;

    return-void
.end method


# virtual methods
.method public final a()Lhuw;
    .locals 15

    .line 1
    iget-byte v0, p0, Lhuv;->f:B

    .line 2
    .line 3
    const/16 v1, 0xf

    .line 4
    .line 5
    if-ne v0, v1, :cond_1

    .line 6
    .line 7
    iget-object v3, p0, Lhuv;->h:Ljava/lang/String;

    .line 8
    .line 9
    if-eqz v3, :cond_1

    .line 10
    .line 11
    iget v13, p0, Lhuv;->g:I

    .line 12
    .line 13
    if-nez v13, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance v0, Lhuw;

    .line 17
    .line 18
    iget-object v4, p0, Lhuv;->i:Lkzi;

    .line 19
    .line 20
    iget-object v5, p0, Lhuv;->j:Lkzi;

    .line 21
    .line 22
    iget-object v6, p0, Lhuv;->a:Lkzi;

    .line 23
    .line 24
    iget-object v7, p0, Lhuv;->b:Lkzi;

    .line 25
    .line 26
    iget-object v8, p0, Lhuv;->k:Lkzi;

    .line 27
    .line 28
    iget-object v9, p0, Lhuv;->c:Lkzi;

    .line 29
    .line 30
    iget-object v10, p0, Lhuv;->d:Lkzi;

    .line 31
    .line 32
    iget-wide v11, p0, Lhuv;->l:J

    .line 33
    .line 34
    iget-boolean v14, p0, Lhuv;->e:Z

    .line 35
    .line 36
    move-object v2, v0

    .line 37
    invoke-direct/range {v2 .. v14}, Lhuw;-><init>(Ljava/lang/String;Lkzi;Lkzi;Lkzi;Lkzi;Lkzi;Lkzi;Lkzi;JIZ)V

    .line 38
    .line 39
    .line 40
    return-object v0

    .line 41
    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    .line 45
    .line 46
    iget-object v1, p0, Lhuv;->h:Ljava/lang/String;

    .line 47
    .line 48
    if-nez v1, :cond_2

    .line 49
    .line 50
    const-string v1, " groupName"

    .line 51
    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    :cond_2
    iget-byte v1, p0, Lhuv;->f:B

    .line 56
    .line 57
    and-int/lit8 v1, v1, 0x1

    .line 58
    .line 59
    if-nez v1, :cond_3

    .line 60
    .line 61
    const-string v1, " groupSizeBytes"

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    .line 65
    .line 66
    :cond_3
    iget-byte v1, p0, Lhuv;->f:B

    .line 67
    .line 68
    and-int/lit8 v1, v1, 0x2

    .line 69
    .line 70
    if-nez v1, :cond_4

    .line 71
    .line 72
    const-string v1, " groupSizeBytesLong"

    .line 73
    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    :cond_4
    iget v1, p0, Lhuv;->g:I

    .line 78
    .line 79
    if-nez v1, :cond_5

    .line 80
    .line 81
    const-string v1, " showNotifications"

    .line 82
    .line 83
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    :cond_5
    iget-byte v1, p0, Lhuv;->f:B

    .line 87
    .line 88
    and-int/lit8 v1, v1, 0x4

    .line 89
    .line 90
    if-nez v1, :cond_6

    .line 91
    .line 92
    const-string v1, " preserveZipDirectories"

    .line 93
    .line 94
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    :cond_6
    iget-byte p0, p0, Lhuv;->f:B

    .line 98
    .line 99
    and-int/lit8 p0, p0, 0x8

    .line 100
    .line 101
    if-nez p0, :cond_7

    .line 102
    .line 103
    const-string p0, " verifyIsolatedStructure"

    .line 104
    .line 105
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    .line 107
    .line 108
    :cond_7
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 109
    .line 110
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    const-string v1, "Missing required properties:"

    .line 115
    .line 116
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    throw p0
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

.method public final b(Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lhuv;->h:Ljava/lang/String;

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 7
    .line 8
    const-string p1, "Null groupName"

    .line 9
    .line 10
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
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

.method public final c(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lhuv;->l:J

    .line 2
    .line 3
    iget-byte p1, p0, Lhuv;->f:B

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x2

    .line 6
    .line 7
    int-to-byte p1, p1

    .line 8
    iput-byte p1, p0, Lhuv;->f:B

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
