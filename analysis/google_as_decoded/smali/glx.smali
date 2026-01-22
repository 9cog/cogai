.class public final Lglx;
.super Lace;
.source "PG"


# instance fields
.field public final a:Llph;

.field public final b:Lmar;

.field public c:Lj$/util/Optional;

.field public d:Lj$/util/Optional;

.field public final e:Loan;


# direct methods
.method public constructor <init>(Loan;Lmar;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lace;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lfmb;->a:Llph;

    .line 5
    .line 6
    iput-object v0, p0, Lglx;->a:Llph;

    .line 7
    .line 8
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lglx;->c:Lj$/util/Optional;

    .line 13
    .line 14
    invoke-static {}, Lj$/util/Optional;->empty()Lj$/util/Optional;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lglx;->d:Lj$/util/Optional;

    .line 19
    .line 20
    iput-object p1, p0, Lglx;->e:Loan;

    .line 21
    .line 22
    iput-object p2, p0, Lglx;->b:Lmar;

    .line 23
    .line 24
    return-void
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

.method public static e(Lgkk;Lgkk;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lgkk;->c:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p1, Lgkk;->c:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget p0, p0, Lgkk;->d:I

    .line 12
    .line 13
    iget p1, p1, Lgkk;->d:I

    .line 14
    .line 15
    if-ne p0, p1, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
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
.method public final a()Labk;
    .locals 1

    .line 1
    iget-object v0, p0, Lglx;->d:Lj$/util/Optional;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj$/util/Optional;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Lglw;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lglw;-><init>(Lglx;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lglx;->d:Lj$/util/Optional;

    .line 19
    .line 20
    :cond_0
    iget-object p0, p0, Lglx;->d:Lj$/util/Optional;

    .line 21
    .line 22
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p0, Labk;

    .line 27
    .line 28
    return-object p0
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

.method public final b(Lgkk;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lglx;->d:Lj$/util/Optional;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj$/util/Optional;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Lglw;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lglw;-><init>(Lglx;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lglx;->d:Lj$/util/Optional;

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lglx;->e:Loan;

    .line 21
    .line 22
    sget-object v1, Lgjs;->a:Lgjs;

    .line 23
    .line 24
    invoke-virtual {v1}, Lmnz;->createBuilder()Lmns;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v2, v1, Lmns;->b:Lmnz;

    .line 29
    .line 30
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_1

    .line 35
    .line 36
    invoke-virtual {v1}, Lmns;->o()V

    .line 37
    .line 38
    .line 39
    :cond_1
    iget-object v2, v1, Lmns;->b:Lmnz;

    .line 40
    .line 41
    check-cast v2, Lgjs;

    .line 42
    .line 43
    iput-object p1, v2, Lgjs;->c:Lgkk;

    .line 44
    .line 45
    iget p1, v2, Lgjs;->b:I

    .line 46
    .line 47
    const/4 v3, 0x1

    .line 48
    or-int/2addr p1, v3

    .line 49
    iput p1, v2, Lgjs;->b:I

    .line 50
    .line 51
    invoke-virtual {v1}, Lmns;->j()Lmnz;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Lgjs;

    .line 56
    .line 57
    iget-object v1, v0, Loap;->a:Lnfx;

    .line 58
    .line 59
    iget-object v0, v0, Loap;->b:Lnfw;

    .line 60
    .line 61
    invoke-static {}, Lgkb;->a()Lnjc;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v1, v2, v0}, Lnfx;->a(Lnjc;Lnfw;)Lnfz;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {v0, p1}, Loax;->a(Lnfz;Ljava/lang/Object;)Lman;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    new-instance v0, Lgls;

    .line 74
    .line 75
    invoke-direct {v0, p0, v3}, Lgls;-><init>(Ljava/lang/Object;I)V

    .line 76
    .line 77
    .line 78
    iget-object p0, p0, Lglx;->b:Lmar;

    .line 79
    .line 80
    invoke-static {p1, v0, p0}, Lknj;->E(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 81
    .line 82
    .line 83
    return-void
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

.method public final d(Lgkk;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lglx;->d:Lj$/util/Optional;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj$/util/Optional;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Lglw;

    .line 10
    .line 11
    invoke-direct {v0, p0}, Lglw;-><init>(Lglx;)V

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lglx;->d:Lj$/util/Optional;

    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lglx;->e:Loan;

    .line 21
    .line 22
    sget-object v1, Lgkp;->a:Lgkp;

    .line 23
    .line 24
    invoke-virtual {v1}, Lmnz;->createBuilder()Lmns;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    iget-object v2, v1, Lmns;->b:Lmnz;

    .line 29
    .line 30
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-nez v2, :cond_1

    .line 35
    .line 36
    invoke-virtual {v1}, Lmns;->o()V

    .line 37
    .line 38
    .line 39
    :cond_1
    iget-object v2, v1, Lmns;->b:Lmnz;

    .line 40
    .line 41
    check-cast v2, Lgkp;

    .line 42
    .line 43
    iput-object p1, v2, Lgkp;->c:Lgkk;

    .line 44
    .line 45
    iget p1, v2, Lgkp;->b:I

    .line 46
    .line 47
    or-int/lit8 p1, p1, 0x1

    .line 48
    .line 49
    iput p1, v2, Lgkp;->b:I

    .line 50
    .line 51
    invoke-virtual {v1}, Lmns;->j()Lmnz;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Lgkp;

    .line 56
    .line 57
    iget-object v1, v0, Loap;->a:Lnfx;

    .line 58
    .line 59
    iget-object v0, v0, Loap;->b:Lnfw;

    .line 60
    .line 61
    invoke-static {}, Lgkb;->e()Lnjc;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-virtual {v1, v2, v0}, Lnfx;->a(Lnjc;Lnfw;)Lnfz;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {v0, p1}, Loax;->a(Lnfz;Ljava/lang/Object;)Lman;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    new-instance v0, Lgls;

    .line 74
    .line 75
    const/4 v1, 0x0

    .line 76
    invoke-direct {v0, p0, v1}, Lgls;-><init>(Ljava/lang/Object;I)V

    .line 77
    .line 78
    .line 79
    iget-object p0, p0, Lglx;->b:Lmar;

    .line 80
    .line 81
    invoke-static {p1, v0, p0}, Lknj;->E(Lman;Lmaa;Ljava/util/concurrent/Executor;)V

    .line 82
    .line 83
    .line 84
    return-void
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
