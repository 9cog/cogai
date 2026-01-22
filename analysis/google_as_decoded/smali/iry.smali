.class public final Liry;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Landroid/content/Context;

.field public b:Ljava/util/concurrent/Executor;

.field public c:Liyh;

.field public d:Liyi;

.field private final e:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, "superpacks"

    .line 5
    .line 6
    iput-object v0, p0, Liry;->e:Ljava/lang/String;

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
.end method


# virtual methods
.method public final a()Lisc;
    .locals 7

    .line 1
    new-instance v0, Ljju;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ljju;-><init>([B)V

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x3

    .line 8
    iput v1, v0, Ljju;->a:I

    .line 9
    .line 10
    iget-object v1, p0, Liry;->e:Ljava/lang/String;

    .line 11
    .line 12
    iput-object v1, v0, Ljju;->b:Ljava/lang/Object;

    .line 13
    .line 14
    iget-object v1, p0, Liry;->c:Liyh;

    .line 15
    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    iget-object v1, p0, Liry;->d:Liyi;

    .line 19
    .line 20
    if-nez v1, :cond_0

    .line 21
    .line 22
    new-instance v1, Liyj;

    .line 23
    .line 24
    sget-wide v2, Lise;->a:J

    .line 25
    .line 26
    new-instance v2, Lotl;

    .line 27
    .line 28
    invoke-direct {v2}, Lotl;-><init>()V

    .line 29
    .line 30
    .line 31
    sget-object v3, Lisd;->a:Lisd;

    .line 32
    .line 33
    sget-object v4, Loty;->a:[B

    .line 34
    .line 35
    new-instance v4, Lpac;

    .line 36
    .line 37
    invoke-direct {v4, v3}, Lpac;-><init>(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    iput-object v4, v2, Lotl;->w:Lpac;

    .line 41
    .line 42
    sget-wide v3, Lise;->a:J

    .line 43
    .line 44
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 45
    .line 46
    invoke-virtual {v2, v3, v4, v5}, Lotl;->a(JLjava/util/concurrent/TimeUnit;)V

    .line 47
    .line 48
    .line 49
    sget-wide v3, Lise;->b:J

    .line 50
    .line 51
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 52
    .line 53
    invoke-virtual {v2, v3, v4, v5}, Lotl;->b(JLjava/util/concurrent/TimeUnit;)V

    .line 54
    .line 55
    .line 56
    sget-wide v3, Lise;->c:J

    .line 57
    .line 58
    sget-object v5, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 59
    .line 60
    const-string v6, "unit"

    .line 61
    .line 62
    invoke-static {v5, v6}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    invoke-static {v3, v4, v5}, Loty;->A(JLjava/util/concurrent/TimeUnit;)I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    iput v3, v2, Lotl;->v:I

    .line 70
    .line 71
    const/4 v3, 0x1

    .line 72
    iput-boolean v3, v2, Lotl;->d:Z

    .line 73
    .line 74
    new-instance v3, Lotm;

    .line 75
    .line 76
    invoke-direct {v3, v2}, Lotm;-><init>(Lotl;)V

    .line 77
    .line 78
    .line 79
    invoke-direct {v1, v3}, Liyj;-><init>(Lotm;)V

    .line 80
    .line 81
    .line 82
    :cond_0
    new-instance v2, Liyh;

    .line 83
    .line 84
    iget-object v3, p0, Liry;->a:Landroid/content/Context;

    .line 85
    .line 86
    invoke-static {v3}, Lhgz;->at(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    iget-object v4, p0, Liry;->b:Ljava/util/concurrent/Executor;

    .line 90
    .line 91
    invoke-static {v4}, Lhgz;->at(Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    invoke-direct {v2, v1, v3, v4, v0}, Liyh;-><init>(Liyi;Landroid/content/Context;Ljava/util/concurrent/Executor;Ljju;)V

    .line 95
    .line 96
    .line 97
    iput-object v2, p0, Liry;->c:Liyh;

    .line 98
    .line 99
    :cond_1
    new-instance v0, Lisc;

    .line 100
    .line 101
    invoke-direct {v0, p0}, Lisc;-><init>(Liry;)V

    .line 102
    .line 103
    .line 104
    return-object v0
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
