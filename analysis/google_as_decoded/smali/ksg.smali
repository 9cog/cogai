.class final Lksg;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/Iterator;


# instance fields
.field final synthetic a:Lksi;

.field private b:I

.field private c:Lksk;

.field private d:Ljava/lang/Object;

.field private e:Z

.field private f:Z

.field private g:Lksk;


# direct methods
.method public constructor <init>(Lksi;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lksg;->a:Lksi;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, -0x1

    .line 7
    iput p1, p0, Lksg;->b:I

    .line 8
    .line 9
    return-void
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
.end method


# virtual methods
.method public final a()Ljava/util/Map$Entry;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lksg;->hasNext()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lksg;->c:Lksk;

    .line 8
    .line 9
    iput-object v0, p0, Lksg;->g:Lksk;

    .line 10
    .line 11
    iget-object v0, p0, Lksg;->d:Ljava/lang/Object;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    iput-boolean v1, p0, Lksg;->f:Z

    .line 15
    .line 16
    iput-boolean v1, p0, Lksg;->e:Z

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    iput-object v1, p0, Lksg;->c:Lksk;

    .line 20
    .line 21
    iput-object v1, p0, Lksg;->d:Ljava/lang/Object;

    .line 22
    .line 23
    iget-object v1, p0, Lksg;->a:Lksi;

    .line 24
    .line 25
    new-instance v2, Lksf;

    .line 26
    .line 27
    iget-object p0, p0, Lksg;->g:Lksk;

    .line 28
    .line 29
    invoke-direct {v2, v1, p0, v0}, Lksf;-><init>(Lksi;Lksk;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-object v2

    .line 33
    :cond_0
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 34
    .line 35
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 36
    .line 37
    .line 38
    throw p0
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

.method public final hasNext()Z
    .locals 4

    .line 1
    iget-boolean v0, p0, Lksg;->f:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iput-boolean v1, p0, Lksg;->f:Z

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lksg;->d:Ljava/lang/Object;

    .line 10
    .line 11
    :goto_0
    iget-object v0, p0, Lksg;->d:Ljava/lang/Object;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    iget v0, p0, Lksg;->b:I

    .line 16
    .line 17
    add-int/2addr v0, v1

    .line 18
    iput v0, p0, Lksg;->b:I

    .line 19
    .line 20
    iget-object v2, p0, Lksg;->a:Lksi;

    .line 21
    .line 22
    iget-object v2, v2, Lksi;->b:Lksd;

    .line 23
    .line 24
    iget-object v2, v2, Lksd;->b:Ljava/util/List;

    .line 25
    .line 26
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-ge v0, v2, :cond_0

    .line 31
    .line 32
    iget-object v0, p0, Lksg;->a:Lksi;

    .line 33
    .line 34
    iget-object v2, v0, Lksi;->b:Lksd;

    .line 35
    .line 36
    iget-object v2, v2, Lksd;->b:Ljava/util/List;

    .line 37
    .line 38
    iget v3, p0, Lksg;->b:I

    .line 39
    .line 40
    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    check-cast v2, Ljava/lang/String;

    .line 45
    .line 46
    iget-object v0, v0, Lksi;->b:Lksd;

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Lksd;->c(Ljava/lang/String;)Lksk;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p0, Lksg;->c:Lksk;

    .line 53
    .line 54
    iget-object v2, p0, Lksg;->a:Lksi;

    .line 55
    .line 56
    iget-object v2, v2, Lksi;->a:Ljava/lang/Object;

    .line 57
    .line 58
    invoke-virtual {v0, v2}, Lksk;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    iput-object v0, p0, Lksg;->d:Ljava/lang/Object;

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_0
    iget-object p0, p0, Lksg;->d:Ljava/lang/Object;

    .line 66
    .line 67
    if-eqz p0, :cond_1

    .line 68
    .line 69
    return v1

    .line 70
    :cond_1
    const/4 p0, 0x0

    .line 71
    return p0
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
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

.method public final bridge synthetic next()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lksg;->a()Ljava/util/Map$Entry;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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

.method public final remove()V
    .locals 3

    .line 1
    iget-object v0, p0, Lksg;->g:Lksk;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p0, Lksg;->e:Z

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    move v2, v1

    .line 12
    :cond_0
    invoke-static {v2}, Lhgz;->am(Z)V

    .line 13
    .line 14
    .line 15
    iput-boolean v1, p0, Lksg;->e:Z

    .line 16
    .line 17
    iget-object v0, p0, Lksg;->g:Lksk;

    .line 18
    .line 19
    iget-object p0, p0, Lksg;->a:Lksi;

    .line 20
    .line 21
    iget-object p0, p0, Lksi;->a:Ljava/lang/Object;

    .line 22
    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-virtual {v0, p0, v1}, Lksk;->e(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    return-void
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
