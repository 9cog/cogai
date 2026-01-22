.class public final Lnym;
.super Lngz;
.source "PG"


# static fields
.field static final a:Lnzj;

.field public static final b:J

.field static final c:Lnud;

.field private static final k:Lnxo;


# instance fields
.field public final d:Lnud;

.field public final e:Lnud;

.field public final f:Lnzj;

.field public g:J

.field public final h:J

.field public i:I

.field public final j:Lnzl;

.field private final l:Lntm;

.field private m:Ljavax/net/ssl/SSLSocketFactory;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const-class v0, Lnym;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    new-instance v0, Lnzi;

    .line 11
    .line 12
    sget-object v1, Lnzj;->a:Lnzj;

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lnzi;-><init>(Lnzj;)V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x6

    .line 18
    new-array v1, v1, [Lnzh;

    .line 19
    .line 20
    sget-object v2, Lnzh;->aK:Lnzh;

    .line 21
    .line 22
    const/4 v3, 0x0

    .line 23
    aput-object v2, v1, v3

    .line 24
    .line 25
    sget-object v2, Lnzh;->aO:Lnzh;

    .line 26
    .line 27
    const/4 v4, 0x1

    .line 28
    aput-object v2, v1, v4

    .line 29
    .line 30
    const/4 v2, 0x2

    .line 31
    sget-object v5, Lnzh;->aL:Lnzh;

    .line 32
    .line 33
    aput-object v5, v1, v2

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    sget-object v5, Lnzh;->aP:Lnzh;

    .line 37
    .line 38
    aput-object v5, v1, v2

    .line 39
    .line 40
    const/4 v2, 0x4

    .line 41
    sget-object v5, Lnzh;->aT:Lnzh;

    .line 42
    .line 43
    aput-object v5, v1, v2

    .line 44
    .line 45
    const/4 v2, 0x5

    .line 46
    sget-object v5, Lnzh;->aS:Lnzh;

    .line 47
    .line 48
    aput-object v5, v1, v2

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Lnzi;->a([Lnzh;)V

    .line 51
    .line 52
    .line 53
    new-array v1, v4, [Lnzu;

    .line 54
    .line 55
    sget-object v2, Lnzu;->b:Lnzu;

    .line 56
    .line 57
    aput-object v2, v1, v3

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Lnzi;->c([Lnzu;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v0}, Lnzi;->b()V

    .line 63
    .line 64
    .line 65
    new-instance v1, Lnzj;

    .line 66
    .line 67
    invoke-direct {v1, v0}, Lnzj;-><init>(Lnzi;)V

    .line 68
    .line 69
    .line 70
    sput-object v1, Lnym;->a:Lnzj;

    .line 71
    .line 72
    sget-object v0, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    .line 73
    .line 74
    const-wide/16 v1, 0x3e8

    .line 75
    .line 76
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    .line 77
    .line 78
    .line 79
    move-result-wide v0

    .line 80
    sput-wide v0, Lnym;->b:J

    .line 81
    .line 82
    new-instance v0, Lnyh;

    .line 83
    .line 84
    invoke-direct {v0}, Lnyh;-><init>()V

    .line 85
    .line 86
    .line 87
    sput-object v0, Lnym;->k:Lnxo;

    .line 88
    .line 89
    new-instance v1, Lnxq;

    .line 90
    .line 91
    invoke-direct {v1, v0}, Lnxq;-><init>(Lnxo;)V

    .line 92
    .line 93
    .line 94
    sput-object v1, Lnym;->c:Lnud;

    .line 95
    .line 96
    sget-object v0, Lnkn;->b:Lnkn;

    .line 97
    .line 98
    sget-object v1, Lnkn;->c:Lnkn;

    .line 99
    .line 100
    invoke-static {v0, v1}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;Ljava/lang/Enum;)Ljava/util/EnumSet;

    .line 101
    .line 102
    .line 103
    return-void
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

.method public constructor <init>(Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Lngz;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lnxx;->i:Lnzl;

    .line 5
    .line 6
    iput-object v0, p0, Lnym;->j:Lnzl;

    .line 7
    .line 8
    sget-object v0, Lnym;->c:Lnud;

    .line 9
    .line 10
    iput-object v0, p0, Lnym;->d:Lnud;

    .line 11
    .line 12
    sget-object v0, Lnrh;->o:Lnxo;

    .line 13
    .line 14
    new-instance v1, Lnxq;

    .line 15
    .line 16
    invoke-direct {v1, v0}, Lnxq;-><init>(Lnxo;)V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, Lnym;->e:Lnud;

    .line 20
    .line 21
    sget-object v0, Lnym;->a:Lnzj;

    .line 22
    .line 23
    iput-object v0, p0, Lnym;->f:Lnzj;

    .line 24
    .line 25
    const-wide v0, 0x7fffffffffffffffL

    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    iput-wide v0, p0, Lnym;->g:J

    .line 31
    .line 32
    sget-wide v0, Lnrh;->k:J

    .line 33
    .line 34
    iput-wide v0, p0, Lnym;->h:J

    .line 35
    .line 36
    const/high16 v0, 0x400000

    .line 37
    .line 38
    iput v0, p0, Lnym;->i:I

    .line 39
    .line 40
    new-instance v0, Lntm;

    .line 41
    .line 42
    new-instance v1, Lnyj;

    .line 43
    .line 44
    invoke-direct {v1, p0}, Lnyj;-><init>(Lnym;)V

    .line 45
    .line 46
    .line 47
    new-instance v2, Lnyi;

    .line 48
    .line 49
    invoke-direct {v2}, Lnyi;-><init>()V

    .line 50
    .line 51
    .line 52
    invoke-direct {v0, p1, v1, v2}, Lntm;-><init>(Ljava/lang/String;Lnti;Lnth;)V

    .line 53
    .line 54
    .line 55
    iput-object v0, p0, Lnym;->l:Lntm;

    .line 56
    .line 57
    return-void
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


# virtual methods
.method public final b()Lnio;
    .locals 0

    .line 1
    iget-object p0, p0, Lnym;->l:Lntm;

    .line 2
    .line 3
    return-object p0
    .line 4
    .line 5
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

.method final c()Ljavax/net/ssl/SSLSocketFactory;
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lnym;->m:Ljavax/net/ssl/SSLSocketFactory;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "Default"

    .line 6
    .line 7
    sget-object v1, Lnzs;->b:Lnzs;

    .line 8
    .line 9
    iget-object v1, v1, Lnzs;->c:Ljava/security/Provider;

    .line 10
    .line 11
    invoke-static {v0, v1}, Ljavax/net/ssl/SSLContext;->getInstance(Ljava/lang/String;Ljava/security/Provider;)Ljavax/net/ssl/SSLContext;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ljavax/net/ssl/SSLContext;->getSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Lnym;->m:Ljavax/net/ssl/SSLSocketFactory;

    .line 20
    .line 21
    :cond_0
    iget-object p0, p0, Lnym;->m:Ljavax/net/ssl/SSLSocketFactory;
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    .line 23
    return-object p0

    .line 24
    :catch_0
    move-exception p0

    .line 25
    new-instance v0, Ljava/lang/RuntimeException;

    .line 26
    .line 27
    const-string v1, "TLS Provider failure"

    .line 28
    .line 29
    invoke-direct {v0, v1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    throw v0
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
