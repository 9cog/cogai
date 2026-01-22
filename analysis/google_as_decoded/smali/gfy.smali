.class abstract Lgfy;
.super Lgfv;
.source "PG"


# instance fields
.field private ai:Z

.field private aj:Z

.field private c:Landroid/content/ContextWrapper;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lgfv;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lgfy;->aj:Z

    .line 6
    .line 7
    return-void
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

.method private final aF()V
    .locals 2

    .line 1
    iget-object v0, p0, Lgfy;->c:Landroid/content/ContextWrapper;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Lgfv;->u()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lndt;

    .line 10
    .line 11
    invoke-direct {v1, v0, p0}, Lndt;-><init>(Landroid/content/Context;Lac;)V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Lgfy;->c:Landroid/content/ContextWrapper;

    .line 15
    .line 16
    invoke-super {p0}, Lgfv;->u()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-static {v0}, Lmic;->F(Landroid/content/Context;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iput-boolean v0, p0, Lgfy;->ai:Z

    .line 25
    .line 26
    :cond_0
    return-void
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
.method public final R(Landroid/app/Activity;)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Lgfv;->R(Landroid/app/Activity;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lgfy;->c:Landroid/content/ContextWrapper;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    invoke-static {v0}, Lndj;->a(Landroid/content/Context;)Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-ne v0, p1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move v2, v1

    .line 18
    :cond_1
    :goto_0
    new-array p1, v1, [Ljava/lang/Object;

    .line 19
    .line 20
    const-string v0, "onAttach called multiple times with different Context! Hilt Fragments should not be retained."

    .line 21
    .line 22
    invoke-static {v2, v0, p1}, Logl;->W(ZLjava/lang/String;[Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {p0}, Lgfy;->aF()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Lggb;->aD()V

    .line 29
    .line 30
    .line 31
    return-void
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

.method protected final aD()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lgfy;->aj:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lgfy;->aj:Z

    .line 7
    .line 8
    invoke-virtual {p0}, Lggb;->bh()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast p0, Lgfl;

    .line 13
    .line 14
    check-cast v0, Lbjz;

    .line 15
    .line 16
    iget-object v1, v0, Lbjz;->b:Lbkc;

    .line 17
    .line 18
    iget-object v1, v1, Lbkc;->q:Lneh;

    .line 19
    .line 20
    invoke-interface {v1}, Lneh;->a()Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Lebm;

    .line 25
    .line 26
    iput-object v1, p0, Lgfv;->d:Lebm;

    .line 27
    .line 28
    iget-object v1, v0, Lbjz;->b:Lbkc;

    .line 29
    .line 30
    iget-object v1, v1, Lbkc;->F:Lneh;

    .line 31
    .line 32
    invoke-interface {v1}, Lneh;->a()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Lhnd;

    .line 37
    .line 38
    iput-object v1, p0, Lgfv;->ah:Lhnd;

    .line 39
    .line 40
    iget-object v1, v0, Lbjz;->c:Lbjx;

    .line 41
    .line 42
    invoke-virtual {v1}, Lbjx;->d()Ljava/util/Set;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    iput-object v1, p0, Lgfv;->ae:Ljava/util/Set;

    .line 47
    .line 48
    iget-object v1, v0, Lbjz;->b:Lbkc;

    .line 49
    .line 50
    invoke-virtual {v1}, Lbkc;->cp()V

    .line 51
    .line 52
    .line 53
    iget-object v1, v0, Lbjz;->b:Lbkc;

    .line 54
    .line 55
    iget-object v1, v1, Lbkc;->el:Lneh;

    .line 56
    .line 57
    invoke-interface {v1}, Lneh;->a()Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    check-cast v1, Lgfb;

    .line 62
    .line 63
    iget-object v0, v0, Lbjz;->b:Lbkc;

    .line 64
    .line 65
    iget-object v2, v0, Lbkc;->a:Lneh;

    .line 66
    .line 67
    invoke-interface {v2}, Lneh;->a()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    check-cast v2, Landroid/content/Context;

    .line 72
    .line 73
    iget-object v0, v0, Lbkc;->E:Lneh;

    .line 74
    .line 75
    invoke-interface {v0}, Lneh;->a()Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Lhdy;

    .line 80
    .line 81
    new-instance v3, Lgln;

    .line 82
    .line 83
    invoke-direct {v3, v2, v0}, Lgln;-><init>(Landroid/content/Context;Lhdy;)V

    .line 84
    .line 85
    .line 86
    invoke-static {v1, v3}, Llhz;->J(Ljava/lang/Object;Ljava/lang/Object;)Llhz;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    iput-object v0, p0, Lgfl;->c:Ljava/util/Set;

    .line 91
    .line 92
    :cond_0
    return-void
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

.method public final d(Landroid/os/Bundle;)Landroid/view/LayoutInflater;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lac;->am()Landroid/view/LayoutInflater;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance v0, Lndt;

    .line 6
    .line 7
    invoke-direct {v0, p1, p0}, Lndt;-><init>(Landroid/view/LayoutInflater;Lac;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, v0}, Landroid/view/LayoutInflater;->cloneInContext(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    new-instance v0, Lndt;

    .line 15
    .line 16
    invoke-direct {v0, p1, p0}, Lndt;-><init>(Landroid/view/LayoutInflater;Lac;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, v0}, Landroid/view/LayoutInflater;->cloneInContext(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    return-object p0
    .line 24
    .line 25
.end method

.method public final f(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lgfv;->f(Landroid/content/Context;)V

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Lgfy;->aF()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lggb;->aD()V

    .line 8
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

.method public final u()Landroid/content/Context;
    .locals 1

    .line 1
    invoke-super {p0}, Lgfv;->u()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, p0, Lgfy;->ai:Z

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-direct {p0}, Lgfy;->aF()V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lgfy;->c:Landroid/content/ContextWrapper;

    .line 17
    .line 18
    return-object p0
.end method
