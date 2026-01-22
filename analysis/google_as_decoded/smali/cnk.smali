.class final Lcnk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Ljava/lang/Object;

.field final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public constructor <init>(Lcnl;Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput p3, p0, Lcnk;->c:I

    iput-object p1, p0, Lcnk;->a:Ljava/lang/Object;

    iput-object p2, p0, Lcnk;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/util/Locale;Lj$/util/Optional;I)V
    .locals 0

    .line 2
    iput p3, p0, Lcnk;->c:I

    iput-object p1, p0, Lcnk;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcnk;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 4

    .line 1
    iget v0, p0, Lcnk;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lcnk;->a:Ljava/lang/Object;

    .line 6
    .line 7
    const-string v0, "triggerLanguageResourcesDelete(): Failed to initialize remote language manager."

    .line 8
    .line 9
    check-cast p0, Lj$/util/Optional;

    .line 10
    .line 11
    invoke-static {p1, v0, p0}, Lcnq;->x(Ljava/lang/Throwable;Ljava/lang/String;Lj$/util/Optional;)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    sget-object v0, Lcnq;->a:Llph;

    .line 16
    .line 17
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llpe;

    .line 22
    .line 23
    invoke-interface {v0, p1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Llpe;

    .line 28
    .line 29
    const-string v0, "onFailure"

    .line 30
    .line 31
    const/16 v1, 0x321

    .line 32
    .line 33
    const-string v2, "com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl$9"

    .line 34
    .line 35
    const-string v3, "RemoteLanguageManagerImpl.java"

    .line 36
    .line 37
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Llpe;

    .line 42
    .line 43
    const-string v0, "%s(): Failed to initialize remote language manager."

    .line 44
    .line 45
    iget-object p0, p0, Lcnk;->b:Ljava/lang/Object;

    .line 46
    .line 47
    invoke-interface {p1, v0, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    return-void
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

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 4

    .line 1
    iget v0, p0, Lcnk;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcky;

    .line 6
    .line 7
    iget-object v0, p0, Lcnk;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Ljava/util/Locale;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :try_start_0
    iget-object p1, p1, Lcky;->b:Lckn;

    .line 16
    .line 17
    iget-object v1, p0, Lcnk;->a:Ljava/lang/Object;

    .line 18
    .line 19
    sget-object v2, Lcnq;->a:Llph;

    .line 20
    .line 21
    new-instance v2, Lcmz;

    .line 22
    .line 23
    const/4 v3, 0x2

    .line 24
    invoke-direct {v2, v3}, Lcmz;-><init>(I)V

    .line 25
    .line 26
    .line 27
    check-cast v1, Lj$/util/Optional;

    .line 28
    .line 29
    invoke-virtual {v1, v2}, Lj$/util/Optional;->map(Ljava/util/function/Function;)Lj$/util/Optional;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-virtual {v1, v2}, Lj$/util/Optional;->orElse(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    check-cast v1, Lcku;

    .line 39
    .line 40
    invoke-interface {p1, v0, v1}, Lckn;->l(Ljava/lang/String;Lcku;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :catch_0
    move-exception p1

    .line 45
    iget-object p0, p0, Lcnk;->a:Ljava/lang/Object;

    .line 46
    .line 47
    const-string v0, "triggerLanguageResourcesDelete(): Remote error while triggering delete."

    .line 48
    .line 49
    check-cast p0, Lj$/util/Optional;

    .line 50
    .line 51
    invoke-static {p1, v0, p0}, Lcnq;->x(Ljava/lang/Throwable;Ljava/lang/String;Lj$/util/Optional;)V

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :cond_0
    check-cast p1, Lcky;

    .line 56
    .line 57
    :try_start_1
    iget-object v0, p0, Lcnk;->a:Ljava/lang/Object;

    .line 58
    .line 59
    invoke-interface {v0, p1}, Lcnl;->a(Lcky;)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :catch_1
    move-exception p1

    .line 64
    sget-object v0, Lcnq;->a:Llph;

    .line 65
    .line 66
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    check-cast v0, Llpe;

    .line 71
    .line 72
    invoke-interface {v0, p1}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    check-cast p1, Llpe;

    .line 77
    .line 78
    const-string v0, "onSuccess"

    .line 79
    .line 80
    const/16 v1, 0x31a

    .line 81
    .line 82
    const-string v2, "com/google/android/apps/miphone/aiai/captions/language/remoteimpl/RemoteLanguageManagerImpl$9"

    .line 83
    .line 84
    const-string v3, "RemoteLanguageManagerImpl.java"

    .line 85
    .line 86
    invoke-interface {p1, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    check-cast p1, Llpe;

    .line 91
    .line 92
    iget-object p0, p0, Lcnk;->b:Ljava/lang/Object;

    .line 93
    .line 94
    const-string v0, "%s(): Remote error while running on remote language manager"

    .line 95
    .line 96
    invoke-interface {p1, v0, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    return-void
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
