.class public final synthetic Lcsi;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcsi;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcsi;->a:Ljava/lang/Object;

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
    .line 19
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
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 6

    .line 1
    const-string v0, "initialize"

    .line 2
    .line 3
    const-string v1, "com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl"

    .line 4
    .line 5
    const-string v2, "CaptionsResourceManagerImpl.java"

    .line 6
    .line 7
    iget v3, p0, Lcsi;->b:I

    .line 8
    .line 9
    if-eqz v3, :cond_2

    .line 10
    .line 11
    const/4 v4, 0x1

    .line 12
    if-eq v3, v4, :cond_1

    .line 13
    .line 14
    const/4 v4, 0x2

    .line 15
    if-eq v3, v4, :cond_0

    .line 16
    .line 17
    check-cast p1, Lcsx;

    .line 18
    .line 19
    iget-object v0, p1, Lcsx;->b:Ljava/lang/Object;

    .line 20
    .line 21
    iget-object p0, p0, Lcsi;->a:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p0, Lcsz;

    .line 24
    .line 25
    iget-object v1, p0, Lcsz;->c:Lcly;

    .line 26
    .line 27
    invoke-interface {v1}, Lcly;->a()Lman;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v1}, Lmaf;->q(Lman;)Lmaf;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    new-instance v2, Lcsk;

    .line 36
    .line 37
    invoke-direct {v2, p0, v0}, Lcsk;-><init>(Lcsz;Liwa;)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcsz;->g:Lmaq;

    .line 41
    .line 42
    invoke-static {v1, v2, v0}, Llys;->g(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {v0}, Lmaf;->q(Lman;)Lmaf;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    new-instance v1, Lcsn;

    .line 51
    .line 52
    const/4 v2, 0x0

    .line 53
    invoke-direct {v1, p1, v2}, Lcsn;-><init>(Ljava/lang/Object;I)V

    .line 54
    .line 55
    .line 56
    iget-object p0, p0, Lcsz;->g:Lmaq;

    .line 57
    .line 58
    invoke-static {v0, v1, p0}, Llys;->g(Lman;Lkza;Ljava/util/concurrent/Executor;)Lman;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    return-object p0

    .line 63
    :cond_0
    check-cast p1, Lcsx;

    .line 64
    .line 65
    iget-object p0, p0, Lcsi;->a:Ljava/lang/Object;

    .line 66
    .line 67
    :try_start_0
    sget-object v3, Lcsz;->a:Llph;

    .line 68
    .line 69
    invoke-virtual {v3}, Llns;->f()Lloq;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    check-cast v3, Llpe;

    .line 74
    .line 75
    const/16 v4, 0x84

    .line 76
    .line 77
    invoke-interface {v3, v1, v0, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    check-cast v3, Llpe;

    .line 82
    .line 83
    const-string v4, "initialize(): bound to superpacks service."

    .line 84
    .line 85
    invoke-interface {v3, v4}, Llpe;->s(Ljava/lang/String;)V

    .line 86
    .line 87
    .line 88
    iget-object v3, p1, Lcsx;->b:Ljava/lang/Object;

    .line 89
    .line 90
    sget v4, Lctc;->b:I

    .line 91
    .line 92
    const-string v4, "captions_i18n_v0_mandatory"

    .line 93
    .line 94
    move-object v5, p0

    .line 95
    check-cast v5, Lcsz;

    .line 96
    .line 97
    invoke-virtual {v5, v3, v4}, Lcsz;->r(Liwa;Ljava/lang/String;)Linv;

    .line 98
    .line 99
    .line 100
    invoke-static {p1}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 101
    .line 102
    .line 103
    move-result-object p0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 104
    goto :goto_0

    .line 105
    :catch_0
    sget-object p1, Lcsz;->a:Llph;

    .line 106
    .line 107
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 108
    .line 109
    .line 110
    move-result-object p1

    .line 111
    check-cast p1, Llpe;

    .line 112
    .line 113
    const/16 v3, 0x8b

    .line 114
    .line 115
    invoke-interface {p1, v1, v0, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 116
    .line 117
    .line 118
    move-result-object p1

    .line 119
    check-cast p1, Llpe;

    .line 120
    .line 121
    const-string v0, "initialize(): superpacks service crashed, force re-initialization."

    .line 122
    .line 123
    invoke-interface {p1, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    check-cast p0, Lcsz;

    .line 127
    .line 128
    iget-object p1, p0, Lcsz;->f:Lihp;

    .line 129
    .line 130
    invoke-virtual {p1}, Lihp;->d()V

    .line 131
    .line 132
    .line 133
    iget-object p1, p0, Lcsz;->f:Lihp;

    .line 134
    .line 135
    new-instance v0, Lcso;

    .line 136
    .line 137
    invoke-direct {v0, p0}, Lcso;-><init>(Lcsz;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p1, v0}, Lihp;->b(Llab;)Lman;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    :goto_0
    return-object p0

    .line 145
    :cond_1
    check-cast p1, Lcsx;

    .line 146
    .line 147
    sget-object v0, Lcsz;->a:Llph;

    .line 148
    .line 149
    iget-object p1, p1, Lcsx;->b:Ljava/lang/Object;

    .line 150
    .line 151
    iget-object p0, p0, Lcsi;->a:Ljava/lang/Object;

    .line 152
    .line 153
    invoke-interface {p1, p0}, Liwa;->l(Liwd;)V

    .line 154
    .line 155
    .line 156
    sget-object p0, Lmai;->a:Lman;

    .line 157
    .line 158
    return-object p0

    .line 159
    :cond_2
    check-cast p1, Ljava/util/Set;

    .line 160
    .line 161
    iget-object p0, p0, Lcsi;->a:Ljava/lang/Object;

    .line 162
    .line 163
    check-cast p0, Lcsz;

    .line 164
    .line 165
    invoke-virtual {p0, p1}, Lcsz;->a(Ljava/util/Set;)Lman;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    return-object p0
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method
