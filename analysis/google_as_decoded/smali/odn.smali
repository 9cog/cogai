.class final Lodn;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/ListIterator;
.implements Logz;


# instance fields
.field private a:I

.field private b:I

.field private c:I

.field private final synthetic d:I

.field private final e:Locw;


# direct methods
.method public constructor <init>(Lodm;II)V
    .locals 0

    iput p3, p0, Lodn;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lodn;->e:Locw;

    iput p2, p0, Lodn;->a:I

    const/4 p2, -0x1

    iput p2, p0, Lodn;->b:I

    move-object p2, p1

    check-cast p2, Lodm;

    .line 1
    invoke-static {p1}, Lodm;->c(Lodm;)I

    move-result p1

    iput p1, p0, Lodn;->c:I

    return-void
.end method

.method public constructor <init>(Lodo;II)V
    .locals 0

    iput p3, p0, Lodn;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lodn;->e:Locw;

    iput p2, p0, Lodn;->a:I

    const/4 p2, -0x1

    iput p2, p0, Lodn;->b:I

    move-object p2, p1

    check-cast p2, Lodo;

    .line 2
    invoke-static {p1}, Lodo;->c(Lodo;)I

    move-result p1

    iput p1, p0, Lodn;->c:I

    return-void
.end method

.method private final a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lodn;->e:Locw;

    .line 2
    .line 3
    check-cast v0, Lodo;

    .line 4
    .line 5
    invoke-static {v0}, Lodo;->c(Lodo;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget p0, p0, Lodn;->c:I

    .line 10
    .line 11
    if-ne v0, p0, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    new-instance p0, Ljava/util/ConcurrentModificationException;

    .line 15
    .line 16
    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 17
    .line 18
    .line 19
    throw p0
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

.method private final b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lodn;->e:Locw;

    .line 2
    .line 3
    check-cast v0, Lodm;

    .line 4
    .line 5
    iget-object v0, v0, Lodm;->d:Lodo;

    .line 6
    .line 7
    invoke-static {v0}, Lodo;->c(Lodo;)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iget p0, p0, Lodn;->c:I

    .line 12
    .line 13
    if-ne v0, p0, :cond_0

    .line 14
    .line 15
    return-void

    .line 16
    :cond_0
    new-instance p0, Ljava/util/ConcurrentModificationException;

    .line 17
    .line 18
    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 19
    .line 20
    .line 21
    throw p0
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


# virtual methods
.method public final add(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget v0, p0, Lodn;->d:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-direct {p0}, Lodn;->b()V

    .line 7
    .line 8
    .line 9
    iget v0, p0, Lodn;->a:I

    .line 10
    .line 11
    add-int/lit8 v2, v0, 0x1

    .line 12
    .line 13
    iput v2, p0, Lodn;->a:I

    .line 14
    .line 15
    iget-object v2, p0, Lodn;->e:Locw;

    .line 16
    .line 17
    check-cast v2, Lodm;

    .line 18
    .line 19
    invoke-virtual {v2, v0, p1}, Lodm;->add(ILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    iput v1, p0, Lodn;->b:I

    .line 23
    .line 24
    iget-object p1, p0, Lodn;->e:Locw;

    .line 25
    .line 26
    check-cast p1, Lodm;

    .line 27
    .line 28
    invoke-static {p1}, Lodm;->c(Lodm;)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iput p1, p0, Lodn;->c:I

    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    invoke-direct {p0}, Lodn;->a()V

    .line 36
    .line 37
    .line 38
    iget v0, p0, Lodn;->a:I

    .line 39
    .line 40
    add-int/lit8 v2, v0, 0x1

    .line 41
    .line 42
    iput v2, p0, Lodn;->a:I

    .line 43
    .line 44
    iget-object v2, p0, Lodn;->e:Locw;

    .line 45
    .line 46
    check-cast v2, Lodo;

    .line 47
    .line 48
    invoke-virtual {v2, v0, p1}, Lodo;->add(ILjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iput v1, p0, Lodn;->b:I

    .line 52
    .line 53
    iget-object p1, p0, Lodn;->e:Locw;

    .line 54
    .line 55
    check-cast p1, Lodo;

    .line 56
    .line 57
    invoke-static {p1}, Lodo;->c(Lodo;)I

    .line 58
    .line 59
    .line 60
    move-result p1

    .line 61
    iput p1, p0, Lodn;->c:I

    .line 62
    .line 63
    return-void
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method

.method public final hasNext()Z
    .locals 3

    .line 1
    iget v0, p0, Lodn;->d:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lodn;->e:Locw;

    .line 8
    .line 9
    iget p0, p0, Lodn;->a:I

    .line 10
    .line 11
    check-cast v0, Lodm;

    .line 12
    .line 13
    iget v0, v0, Lodm;->c:I

    .line 14
    .line 15
    if-ge p0, v0, :cond_0

    .line 16
    .line 17
    return v1

    .line 18
    :cond_0
    return v2

    .line 19
    :cond_1
    iget-object v0, p0, Lodn;->e:Locw;

    .line 20
    .line 21
    iget p0, p0, Lodn;->a:I

    .line 22
    .line 23
    check-cast v0, Lodo;

    .line 24
    .line 25
    iget v0, v0, Lodo;->c:I

    .line 26
    .line 27
    if-ge p0, v0, :cond_2

    .line 28
    .line 29
    return v1

    .line 30
    :cond_2
    return v2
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

.method public final hasPrevious()Z
    .locals 3

    .line 1
    iget v0, p0, Lodn;->d:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    iget p0, p0, Lodn;->a:I

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    if-lez p0, :cond_0

    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    return v2

    .line 13
    :cond_1
    if-lez p0, :cond_2

    .line 14
    .line 15
    return v1

    .line 16
    :cond_2
    return v2
    .line 17
    .line 18
.end method

.method public final next()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lodn;->d:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-direct {p0}, Lodn;->b()V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lodn;->e:Locw;

    .line 9
    .line 10
    iget v1, p0, Lodn;->a:I

    .line 11
    .line 12
    check-cast v0, Lodm;

    .line 13
    .line 14
    iget v2, v0, Lodm;->c:I

    .line 15
    .line 16
    if-ge v1, v2, :cond_0

    .line 17
    .line 18
    add-int/lit8 v2, v1, 0x1

    .line 19
    .line 20
    iput v2, p0, Lodn;->a:I

    .line 21
    .line 22
    iput v1, p0, Lodn;->b:I

    .line 23
    .line 24
    iget-object p0, v0, Lodm;->a:[Ljava/lang/Object;

    .line 25
    .line 26
    iget v0, v0, Lodm;->b:I

    .line 27
    .line 28
    add-int/2addr v0, v1

    .line 29
    aget-object p0, p0, v0

    .line 30
    .line 31
    return-object p0

    .line 32
    :cond_0
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 33
    .line 34
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 35
    .line 36
    .line 37
    throw p0

    .line 38
    :cond_1
    invoke-direct {p0}, Lodn;->a()V

    .line 39
    .line 40
    .line 41
    iget-object v0, p0, Lodn;->e:Locw;

    .line 42
    .line 43
    iget v1, p0, Lodn;->a:I

    .line 44
    .line 45
    check-cast v0, Lodo;

    .line 46
    .line 47
    iget v2, v0, Lodo;->c:I

    .line 48
    .line 49
    if-ge v1, v2, :cond_2

    .line 50
    .line 51
    add-int/lit8 v2, v1, 0x1

    .line 52
    .line 53
    iput v2, p0, Lodn;->a:I

    .line 54
    .line 55
    iput v1, p0, Lodn;->b:I

    .line 56
    .line 57
    iget-object p0, v0, Lodo;->b:[Ljava/lang/Object;

    .line 58
    .line 59
    aget-object p0, p0, v1

    .line 60
    .line 61
    return-object p0

    .line 62
    :cond_2
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 63
    .line 64
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 65
    .line 66
    .line 67
    throw p0
    .line 68
    .line 69
    .line 70
    .line 71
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

.method public final nextIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lodn;->d:I

    .line 2
    .line 3
    iget p0, p0, Lodn;->a:I

    .line 4
    .line 5
    return p0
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

.method public final previous()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lodn;->d:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-direct {p0}, Lodn;->b()V

    .line 6
    .line 7
    .line 8
    iget v0, p0, Lodn;->a:I

    .line 9
    .line 10
    if-lez v0, :cond_0

    .line 11
    .line 12
    add-int/lit8 v0, v0, -0x1

    .line 13
    .line 14
    iput v0, p0, Lodn;->a:I

    .line 15
    .line 16
    iput v0, p0, Lodn;->b:I

    .line 17
    .line 18
    iget-object p0, p0, Lodn;->e:Locw;

    .line 19
    .line 20
    check-cast p0, Lodm;

    .line 21
    .line 22
    iget v1, p0, Lodm;->b:I

    .line 23
    .line 24
    iget-object p0, p0, Lodm;->a:[Ljava/lang/Object;

    .line 25
    .line 26
    add-int/2addr v1, v0

    .line 27
    aget-object p0, p0, v1

    .line 28
    .line 29
    return-object p0

    .line 30
    :cond_0
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 31
    .line 32
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 33
    .line 34
    .line 35
    throw p0

    .line 36
    :cond_1
    invoke-direct {p0}, Lodn;->a()V

    .line 37
    .line 38
    .line 39
    iget v0, p0, Lodn;->a:I

    .line 40
    .line 41
    if-lez v0, :cond_2

    .line 42
    .line 43
    add-int/lit8 v0, v0, -0x1

    .line 44
    .line 45
    iput v0, p0, Lodn;->a:I

    .line 46
    .line 47
    iput v0, p0, Lodn;->b:I

    .line 48
    .line 49
    iget-object p0, p0, Lodn;->e:Locw;

    .line 50
    .line 51
    check-cast p0, Lodo;

    .line 52
    .line 53
    iget-object p0, p0, Lodo;->b:[Ljava/lang/Object;

    .line 54
    .line 55
    aget-object p0, p0, v0

    .line 56
    .line 57
    return-object p0

    .line 58
    :cond_2
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 59
    .line 60
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 61
    .line 62
    .line 63
    throw p0
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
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

.method public final previousIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lodn;->d:I

    .line 2
    .line 3
    iget p0, p0, Lodn;->a:I

    .line 4
    .line 5
    add-int/lit8 p0, p0, -0x1

    .line 6
    .line 7
    return p0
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
    iget v0, p0, Lodn;->d:I

    .line 2
    .line 3
    const-string v1, "Call next() or previous() before removing element from the iterator."

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-direct {p0}, Lodn;->b()V

    .line 9
    .line 10
    .line 11
    iget v0, p0, Lodn;->b:I

    .line 12
    .line 13
    if-eq v0, v2, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lodn;->e:Locw;

    .line 16
    .line 17
    invoke-virtual {v1, v0}, Locw;->b(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    iget v0, p0, Lodn;->b:I

    .line 21
    .line 22
    iput v0, p0, Lodn;->a:I

    .line 23
    .line 24
    iput v2, p0, Lodn;->b:I

    .line 25
    .line 26
    iget-object v0, p0, Lodn;->e:Locw;

    .line 27
    .line 28
    check-cast v0, Lodm;

    .line 29
    .line 30
    invoke-static {v0}, Lodm;->c(Lodm;)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    iput v0, p0, Lodn;->c:I

    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 38
    .line 39
    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    throw p0

    .line 43
    :cond_1
    invoke-direct {p0}, Lodn;->a()V

    .line 44
    .line 45
    .line 46
    iget v0, p0, Lodn;->b:I

    .line 47
    .line 48
    if-eq v0, v2, :cond_2

    .line 49
    .line 50
    iget-object v1, p0, Lodn;->e:Locw;

    .line 51
    .line 52
    invoke-virtual {v1, v0}, Locw;->b(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    iget v0, p0, Lodn;->b:I

    .line 56
    .line 57
    iput v0, p0, Lodn;->a:I

    .line 58
    .line 59
    iput v2, p0, Lodn;->b:I

    .line 60
    .line 61
    iget-object v0, p0, Lodn;->e:Locw;

    .line 62
    .line 63
    check-cast v0, Lodo;

    .line 64
    .line 65
    invoke-static {v0}, Lodo;->c(Lodo;)I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    iput v0, p0, Lodn;->c:I

    .line 70
    .line 71
    return-void

    .line 72
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 73
    .line 74
    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    throw p0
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

.method public final set(Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget v0, p0, Lodn;->d:I

    .line 2
    .line 3
    const-string v1, "Call next() or previous() before replacing element from the iterator."

    .line 4
    .line 5
    const/4 v2, -0x1

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-direct {p0}, Lodn;->b()V

    .line 9
    .line 10
    .line 11
    iget v0, p0, Lodn;->b:I

    .line 12
    .line 13
    if-eq v0, v2, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lodn;->e:Locw;

    .line 16
    .line 17
    check-cast p0, Lodm;

    .line 18
    .line 19
    invoke-virtual {p0, v0, p1}, Lodm;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw p0

    .line 29
    :cond_1
    invoke-direct {p0}, Lodn;->a()V

    .line 30
    .line 31
    .line 32
    iget v0, p0, Lodn;->b:I

    .line 33
    .line 34
    if-eq v0, v2, :cond_2

    .line 35
    .line 36
    iget-object p0, p0, Lodn;->e:Locw;

    .line 37
    .line 38
    check-cast p0, Lodo;

    .line 39
    .line 40
    invoke-virtual {p0, v0, p1}, Lodo;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 45
    .line 46
    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0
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
