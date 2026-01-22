.class public final Lbpz;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Landroid/os/LocaleList;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/Boolean;

.field public d:Ljava/lang/Object;

.field public e:Landroid/os/Bundle;

.field public f:Landroid/view/textclassifier/TextClassificationContext;

.field private g:Ljava/lang/CharSequence;

.field private h:I

.field private i:I

.field private j:Z

.field private k:B


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lbqa;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object v0, p1, Lbqa;->a:Ljava/lang/CharSequence;

    iput-object v0, p0, Lbpz;->g:Ljava/lang/CharSequence;

    iget v0, p1, Lbqa;->b:I

    iput v0, p0, Lbpz;->h:I

    iget v0, p1, Lbqa;->c:I

    iput v0, p0, Lbpz;->i:I

    iget-object v0, p1, Lbqa;->d:Landroid/os/LocaleList;

    iput-object v0, p0, Lbpz;->a:Landroid/os/LocaleList;

    iget-object v0, p1, Lbqa;->e:Ljava/lang/String;

    iput-object v0, p0, Lbpz;->b:Ljava/lang/String;

    iget-object v0, p1, Lbqa;->f:Ljava/lang/Boolean;

    iput-object v0, p0, Lbpz;->c:Ljava/lang/Boolean;

    iget-object v0, p1, Lbqa;->g:Ljava/lang/Object;

    iput-object v0, p0, Lbpz;->d:Ljava/lang/Object;

    iget-object v0, p1, Lbqa;->h:Landroid/os/Bundle;

    iput-object v0, p0, Lbpz;->e:Landroid/os/Bundle;

    iget-boolean v0, p1, Lbqa;->i:Z

    iput-boolean v0, p0, Lbpz;->j:Z

    iget-object p1, p1, Lbqa;->j:Landroid/view/textclassifier/TextClassificationContext;

    iput-object p1, p0, Lbpz;->f:Landroid/view/textclassifier/TextClassificationContext;

    const/4 p1, 0x7

    iput-byte p1, p0, Lbpz;->k:B

    return-void
.end method


# virtual methods
.method public final a()Lbqa;
    .locals 13

    .line 1
    iget-byte v0, p0, Lbpz;->k:B

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    if-ne v0, v1, :cond_1

    .line 5
    .line 6
    iget-object v3, p0, Lbpz;->g:Ljava/lang/CharSequence;

    .line 7
    .line 8
    if-eqz v3, :cond_1

    .line 9
    .line 10
    iget-object v10, p0, Lbpz;->e:Landroid/os/Bundle;

    .line 11
    .line 12
    if-nez v10, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance v0, Lbqa;

    .line 16
    .line 17
    iget v4, p0, Lbpz;->h:I

    .line 18
    .line 19
    iget v5, p0, Lbpz;->i:I

    .line 20
    .line 21
    iget-object v6, p0, Lbpz;->a:Landroid/os/LocaleList;

    .line 22
    .line 23
    iget-object v7, p0, Lbpz;->b:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v8, p0, Lbpz;->c:Ljava/lang/Boolean;

    .line 26
    .line 27
    iget-object v9, p0, Lbpz;->d:Ljava/lang/Object;

    .line 28
    .line 29
    iget-boolean v11, p0, Lbpz;->j:Z

    .line 30
    .line 31
    iget-object v12, p0, Lbpz;->f:Landroid/view/textclassifier/TextClassificationContext;

    .line 32
    .line 33
    move-object v2, v0

    .line 34
    invoke-direct/range {v2 .. v12}, Lbqa;-><init>(Ljava/lang/CharSequence;IILandroid/os/LocaleList;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Object;Landroid/os/Bundle;ZLandroid/view/textclassifier/TextClassificationContext;)V

    .line 35
    .line 36
    .line 37
    return-object v0

    .line 38
    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 39
    .line 40
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 41
    .line 42
    .line 43
    iget-object v1, p0, Lbpz;->g:Ljava/lang/CharSequence;

    .line 44
    .line 45
    if-nez v1, :cond_2

    .line 46
    .line 47
    const-string v1, " text"

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    :cond_2
    iget-byte v1, p0, Lbpz;->k:B

    .line 53
    .line 54
    and-int/lit8 v1, v1, 0x1

    .line 55
    .line 56
    if-nez v1, :cond_3

    .line 57
    .line 58
    const-string v1, " startIndex"

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    :cond_3
    iget-byte v1, p0, Lbpz;->k:B

    .line 64
    .line 65
    and-int/lit8 v1, v1, 0x2

    .line 66
    .line 67
    if-nez v1, :cond_4

    .line 68
    .line 69
    const-string v1, " endIndex"

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    :cond_4
    iget-object v1, p0, Lbpz;->e:Landroid/os/Bundle;

    .line 75
    .line 76
    if-nez v1, :cond_5

    .line 77
    .line 78
    const-string v1, " extras"

    .line 79
    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    :cond_5
    iget-byte p0, p0, Lbpz;->k:B

    .line 84
    .line 85
    and-int/lit8 p0, p0, 0x4

    .line 86
    .line 87
    if-nez p0, :cond_6

    .line 88
    .line 89
    const-string p0, " returnHiddenEntities"

    .line 90
    .line 91
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    :cond_6
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 95
    .line 96
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    const-string v1, "Missing required properties:"

    .line 101
    .line 102
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 107
    .line 108
    .line 109
    throw p0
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

.method public final b(I)V
    .locals 0

    .line 1
    iput p1, p0, Lbpz;->i:I

    .line 2
    .line 3
    iget-byte p1, p0, Lbpz;->k:B

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x2

    .line 6
    .line 7
    int-to-byte p1, p1

    .line 8
    iput-byte p1, p0, Lbpz;->k:B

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
    iput-boolean p1, p0, Lbpz;->j:Z

    .line 2
    .line 3
    iget-byte p1, p0, Lbpz;->k:B

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x4

    .line 6
    .line 7
    int-to-byte p1, p1

    .line 8
    iput-byte p1, p0, Lbpz;->k:B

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

.method public final d(I)V
    .locals 0

    .line 1
    iput p1, p0, Lbpz;->h:I

    .line 2
    .line 3
    iget-byte p1, p0, Lbpz;->k:B

    .line 4
    .line 5
    or-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    int-to-byte p1, p1

    .line 8
    iput-byte p1, p0, Lbpz;->k:B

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

.method public final e(Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lbpz;->g:Ljava/lang/CharSequence;

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 7
    .line 8
    const-string p1, "Null text"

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
