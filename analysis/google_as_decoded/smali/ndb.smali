.class public final Lndb;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lndx;


# instance fields
.field protected final a:Landroid/app/Activity;

.field public final b:Lndx;

.field private volatile c:Ljava/lang/Object;

.field private final d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/app/Activity;)V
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
    iput-object v0, p0, Lndb;->d:Ljava/lang/Object;

    .line 10
    .line 11
    iput-object p1, p0, Lndb;->a:Landroid/app/Activity;

    .line 12
    .line 13
    new-instance v0, Lndg;

    .line 14
    .line 15
    check-cast p1, Lni;

    .line 16
    .line 17
    invoke-direct {v0, p1}, Lndg;-><init>(Lni;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lndb;->b:Lndx;

    .line 21
    .line 22
    return-void
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final a()Lndp;
    .locals 1

    .line 1
    iget-object p0, p0, Lndb;->b:Lndx;

    .line 2
    .line 3
    check-cast p0, Lndg;

    .line 4
    .line 5
    iget-object v0, p0, Lndg;->b:Landroid/content/Context;

    .line 6
    .line 7
    iget-object p0, p0, Lndg;->a:Lack;

    .line 8
    .line 9
    invoke-static {p0, v0}, Lndg;->a(Lack;Landroid/content/Context;)Lacj;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    const-class v0, Lnde;

    .line 14
    .line 15
    invoke-virtual {p0, v0}, Lacj;->a(Ljava/lang/Class;)Lace;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Lnde;

    .line 20
    .line 21
    iget-object p0, p0, Lnde;->a:Lndp;

    .line 22
    .line 23
    return-object p0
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

.method public final bh()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lndb;->c:Ljava/lang/Object;

    .line 2
    .line 3
    if-nez v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lndb;->d:Ljava/lang/Object;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    iget-object v1, p0, Lndb;->c:Ljava/lang/Object;

    .line 9
    .line 10
    if-nez v1, :cond_2

    .line 11
    .line 12
    iget-object v1, p0, Lndb;->a:Landroid/app/Activity;

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    instance-of v1, v1, Lndx;

    .line 19
    .line 20
    if-nez v1, :cond_1

    .line 21
    .line 22
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-class v2, Landroid/app/Application;

    .line 25
    .line 26
    iget-object v3, p0, Lndb;->a:Landroid/app/Activity;

    .line 27
    .line 28
    invoke-virtual {v3}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_0

    .line 41
    .line 42
    const-string p0, "Did you forget to specify your Application\'s class name in your manifest\'s <application />\'s android:name attribute?"

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    iget-object p0, p0, Lndb;->a:Landroid/app/Activity;

    .line 46
    .line 47
    invoke-virtual {p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    const-string v2, "Found: "

    .line 60
    .line 61
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    :goto_0
    const-string v2, "Hilt Activity must be attached to an @HiltAndroidApp Application. "

    .line 70
    .line 71
    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-direct {v1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    throw v1

    .line 79
    :cond_1
    iget-object v1, p0, Lndb;->b:Lndx;

    .line 80
    .line 81
    const-class v2, Lnda;

    .line 82
    .line 83
    invoke-static {v1, v2}, Lmic;->H(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    check-cast v1, Lnda;

    .line 88
    .line 89
    invoke-interface {v1}, Lnda;->c()Liru;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    iget-object v2, p0, Lndb;->a:Landroid/app/Activity;

    .line 94
    .line 95
    iput-object v2, v1, Liru;->b:Ljava/lang/Object;

    .line 96
    .line 97
    new-instance v2, Lbjx;

    .line 98
    .line 99
    iget-object v3, v1, Liru;->a:Ljava/lang/Object;

    .line 100
    .line 101
    iget-object v4, v1, Liru;->c:Ljava/lang/Object;

    .line 102
    .line 103
    iget-object v1, v1, Liru;->b:Ljava/lang/Object;

    .line 104
    .line 105
    check-cast v1, Landroid/app/Activity;

    .line 106
    .line 107
    check-cast v4, Lbjy;

    .line 108
    .line 109
    check-cast v3, Lbkc;

    .line 110
    .line 111
    invoke-direct {v2, v3, v4, v1}, Lbjx;-><init>(Lbkc;Lbjy;Landroid/app/Activity;)V

    .line 112
    .line 113
    .line 114
    iput-object v2, p0, Lndb;->c:Ljava/lang/Object;

    .line 115
    .line 116
    :cond_2
    monitor-exit v0

    .line 117
    goto :goto_1

    .line 118
    :catchall_0
    move-exception p0

    .line 119
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 120
    throw p0

    .line 121
    :cond_3
    :goto_1
    iget-object p0, p0, Lndb;->c:Ljava/lang/Object;

    .line 122
    .line 123
    return-object p0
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
