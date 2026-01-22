.class public final Lndj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lndx;


# instance fields
.field private volatile a:Ljava/lang/Object;

.field private final b:Ljava/lang/Object;

.field private final c:Lac;

.field private final d:Lndo;


# direct methods
.method public constructor <init>(Lac;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/Object;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lndj;->b:Ljava/lang/Object;

    .line 10
    .line 11
    iput-object p1, p0, Lndj;->c:Lac;

    .line 12
    .line 13
    new-instance v0, Lndo;

    .line 14
    .line 15
    invoke-direct {v0, p1}, Lndo;-><init>(Lac;)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lndj;->d:Lndo;

    .line 19
    .line 20
    return-void
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public static final a(Landroid/content/Context;)Landroid/content/Context;
    .locals 1

    .line 1
    :goto_0
    instance-of v0, p0, Landroid/content/ContextWrapper;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    instance-of v0, p0, Landroid/app/Activity;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    check-cast p0, Landroid/content/ContextWrapper;

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-object p0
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
.method public final bh()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lndj;->a:Ljava/lang/Object;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lndj;->b:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lndj;->a:Ljava/lang/Object;

    .line 9
    .line 10
    if-nez v1, :cond_1

    .line 11
    .line 12
    iget-object v1, p0, Lndj;->c:Lac;

    .line 13
    .line 14
    invoke-virtual {v1}, Lac;->M()Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const-string v3, "Hilt Fragments must be attached before creating the component."

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-virtual {v1}, Lac;->M()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    instance-of v2, v2, Lndx;

    .line 27
    .line 28
    const-string v3, "Hilt Fragments must be attached to an @AndroidEntryPoint Activity. Found: %s"

    .line 29
    .line 30
    invoke-virtual {v1}, Lac;->M()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-static {v2, v3, v1}, Logl;->W(ZLjava/lang/String;[Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, Lndj;->c:Lac;

    .line 46
    .line 47
    invoke-virtual {v1}, Lac;->M()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    const-class v2, Lndi;

    .line 52
    .line 53
    invoke-static {v1, v2}, Lmic;->H(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    check-cast v1, Lndi;

    .line 58
    .line 59
    invoke-interface {v1}, Lndi;->e()Lbkg;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    iget-object v2, p0, Lndj;->d:Lndo;

    .line 64
    .line 65
    invoke-virtual {v2}, Lndo;->a()Lncq;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    iput-object v2, v1, Lbkg;->b:Lncq;

    .line 70
    .line 71
    iget-object v2, p0, Lndj;->c:Lac;

    .line 72
    .line 73
    iput-object v2, v1, Lbkg;->a:Lac;

    .line 74
    .line 75
    iget-object v2, v1, Lbkg;->a:Lac;

    .line 76
    .line 77
    const-class v3, Lac;

    .line 78
    .line 79
    invoke-static {v2, v3}, Logl;->T(Ljava/lang/Object;Ljava/lang/Class;)V

    .line 80
    .line 81
    .line 82
    iget-object v2, v1, Lbkg;->b:Lncq;

    .line 83
    .line 84
    const-class v3, Lncq;

    .line 85
    .line 86
    invoke-static {v2, v3}, Logl;->T(Ljava/lang/Object;Ljava/lang/Class;)V

    .line 87
    .line 88
    .line 89
    new-instance v2, Lbjz;

    .line 90
    .line 91
    iget-object v3, v1, Lbkg;->c:Lbkc;

    .line 92
    .line 93
    iget-object v1, v1, Lbkg;->d:Lbjx;

    .line 94
    .line 95
    invoke-direct {v2, v3, v1}, Lbjz;-><init>(Lbkc;Lbjx;)V

    .line 96
    .line 97
    .line 98
    iput-object v2, p0, Lndj;->a:Ljava/lang/Object;

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 102
    .line 103
    invoke-direct {p0, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    throw p0

    .line 107
    :cond_1
    :goto_0
    monitor-exit v0

    .line 108
    goto :goto_1

    .line 109
    :catchall_0
    move-exception p0

    .line 110
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 111
    throw p0

    .line 112
    :cond_2
    :goto_1
    iget-object p0, p0, Lndj;->a:Ljava/lang/Object;

    .line 113
    .line 114
    return-object p0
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
