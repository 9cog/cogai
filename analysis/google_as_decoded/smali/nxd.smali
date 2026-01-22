.class public final Lnxd;
.super Logl;
.source "PG"


# static fields
.field public static final a:Ljava/util/logging/Logger;

.field public static final b:Lnud;

.field public static final c:Lnhf;

.field private static final u:Lngx;

.field private static final v:Lngg;

.field private static final w:J


# instance fields
.field final d:Ljava/util/List;

.field public final e:Ljava/util/List;

.field public final f:Ljava/util/List;

.field public final g:Lnxb;

.field public h:Lnhf;

.field public i:Lnud;

.field public j:Lngx;

.field public k:Lngg;

.field public l:J

.field public m:Z

.field public n:Z

.field public o:Z

.field public p:Z

.field q:Lnhl;

.field public final r:Lnzl;

.field s:Logl;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const-class v0, Lnxd;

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
    move-result-object v0

    .line 11
    sput-object v0, Lnxd;->a:Ljava/util/logging/Logger;

    .line 12
    .line 13
    sget-object v0, Lnrh;->n:Lnxo;

    .line 14
    .line 15
    new-instance v1, Lnxq;

    .line 16
    .line 17
    invoke-direct {v1, v0}, Lnxq;-><init>(Lnxo;)V

    .line 18
    .line 19
    .line 20
    sput-object v1, Lnxd;->b:Lnud;

    .line 21
    .line 22
    new-instance v0, Lnxc;

    .line 23
    .line 24
    invoke-direct {v0}, Lnxc;-><init>()V

    .line 25
    .line 26
    .line 27
    sput-object v0, Lnxd;->c:Lnhf;

    .line 28
    .line 29
    sget-object v0, Lngx;->b:Lngx;

    .line 30
    .line 31
    sput-object v0, Lnxd;->u:Lngx;

    .line 32
    .line 33
    sget-object v0, Lngg;->a:Lngg;

    .line 34
    .line 35
    sput-object v0, Lnxd;->v:Lngg;

    .line 36
    .line 37
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 38
    .line 39
    const-wide/16 v1, 0x78

    .line 40
    .line 41
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    .line 42
    .line 43
    .line 44
    move-result-wide v0

    .line 45
    sput-wide v0, Lnxd;->w:J

    .line 46
    .line 47
    return-void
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

.method public constructor <init>(Lnxb;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Logl;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lnzl;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lnzl;-><init>([C)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lnxd;->r:Lnzl;

    .line 11
    .line 12
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Lnxd;->d:Ljava/util/List;

    .line 18
    .line 19
    new-instance v0, Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object v0, p0, Lnxd;->e:Ljava/util/List;

    .line 25
    .line 26
    new-instance v0, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 29
    .line 30
    .line 31
    iput-object v0, p0, Lnxd;->f:Ljava/util/List;

    .line 32
    .line 33
    sget-object v0, Lnxd;->c:Lnhf;

    .line 34
    .line 35
    iput-object v0, p0, Lnxd;->h:Lnhf;

    .line 36
    .line 37
    sget-object v0, Lnxd;->b:Lnud;

    .line 38
    .line 39
    iput-object v0, p0, Lnxd;->i:Lnud;

    .line 40
    .line 41
    sget-object v0, Lnxd;->u:Lngx;

    .line 42
    .line 43
    iput-object v0, p0, Lnxd;->j:Lngx;

    .line 44
    .line 45
    sget-object v0, Lnxd;->v:Lngg;

    .line 46
    .line 47
    iput-object v0, p0, Lnxd;->k:Lngg;

    .line 48
    .line 49
    sget-wide v0, Lnxd;->w:J

    .line 50
    .line 51
    iput-wide v0, p0, Lnxd;->l:J

    .line 52
    .line 53
    sget-object v0, Lngu;->c:Logl;

    .line 54
    .line 55
    iput-object v0, p0, Lnxd;->s:Logl;

    .line 56
    .line 57
    const/4 v0, 0x1

    .line 58
    iput-boolean v0, p0, Lnxd;->m:Z

    .line 59
    .line 60
    iput-boolean v0, p0, Lnxd;->n:Z

    .line 61
    .line 62
    iput-boolean v0, p0, Lnxd;->o:Z

    .line 63
    .line 64
    iput-boolean v0, p0, Lnxd;->p:Z

    .line 65
    .line 66
    sget-object v0, Lnhl;->b:Lnhl;

    .line 67
    .line 68
    iput-object v0, p0, Lnxd;->q:Lnhl;

    .line 69
    .line 70
    iput-object p1, p0, Lnxd;->g:Lnxb;

    .line 71
    .line 72
    invoke-static {}, Lnzl;->f()Lnzl;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    invoke-virtual {p0}, Lnzl;->b()Ljava/util/List;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-eqz p1, :cond_0

    .line 89
    .line 90
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p1

    .line 94
    check-cast p1, Lngh;

    .line 95
    .line 96
    invoke-interface {p1}, Lngh;->b()V

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_0
    return-void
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
