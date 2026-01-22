.class public final synthetic Lcmf;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcmf;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcmf;->a:Ljava/lang/Object;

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
.method public final accept(Ljava/lang/Object;)V
    .locals 7

    .line 1
    iget v0, p0, Lcmf;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_3

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_2

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    if-eq v0, v1, :cond_1

    .line 13
    .line 14
    const/4 v1, 0x4

    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    check-cast p1, Lckc;

    .line 18
    .line 19
    sget-object v0, Lcmw;->a:Llph;

    .line 20
    .line 21
    iget-object p0, p0, Lcmf;->a:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast p0, Llgy;

    .line 24
    .line 25
    invoke-virtual {p1, p0}, Lckc;->aY(Llgy;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    check-cast p1, Lckc;

    .line 30
    .line 31
    sget-object v0, Lcmw;->a:Llph;

    .line 32
    .line 33
    iget-object p0, p0, Lcmf;->a:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p0, Lj$/util/Optional;

    .line 36
    .line 37
    invoke-virtual {p1, p0}, Lckc;->a(Lj$/util/Optional;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    check-cast p1, Lckc;

    .line 42
    .line 43
    sget-object v0, Lcmw;->a:Llph;

    .line 44
    .line 45
    iget-object p0, p0, Lcmf;->a:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p0, Ljava/util/Locale;

    .line 48
    .line 49
    invoke-virtual {p1, p0}, Lckc;->f(Ljava/util/Locale;)V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_2
    check-cast p1, Lckc;

    .line 54
    .line 55
    sget-object v0, Lcmw;->a:Llph;

    .line 56
    .line 57
    iget-object p0, p0, Lcmf;->a:Ljava/lang/Object;

    .line 58
    .line 59
    :try_start_0
    iget-object p1, p1, Lckc;->a:Lckq;

    .line 60
    .line 61
    check-cast p0, Ljava/util/Locale;

    .line 62
    .line 63
    invoke-virtual {p0}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-interface {p1, p0}, Lckq;->i(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :catch_0
    move-exception p0

    .line 72
    move-object v6, p0

    .line 73
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->a:Llph;

    .line 74
    .line 75
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    const-string v3, "onPreferredCaptionsLanguageChanged"

    .line 80
    .line 81
    const/16 v4, 0x1c9

    .line 82
    .line 83
    const-string v1, "onPreferredCaptionsLanguageChanged(): Remote error while updating listener."

    .line 84
    .line 85
    const-string v2, "com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService$3"

    .line 86
    .line 87
    const-string v5, "CaptionsDownloadService.java"

    .line 88
    .line 89
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :cond_3
    check-cast p1, Lgsb;

    .line 94
    .line 95
    invoke-interface {p1}, Lgsb;->a()Z

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    iget-object p0, p0, Lcmf;->a:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast p0, Lcmw;

    .line 102
    .line 103
    iget-object p0, p0, Lcmw;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 104
    .line 105
    invoke-virtual {p0, p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :cond_4
    check-cast p1, Ljava/util/Locale;

    .line 110
    .line 111
    sget-object v0, Lcmw;->a:Llph;

    .line 112
    .line 113
    iget-object p0, p0, Lcmf;->a:Ljava/lang/Object;

    .line 114
    .line 115
    invoke-interface {p0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    move-result p0

    .line 119
    if-nez p0, :cond_5

    .line 120
    .line 121
    sget-object p0, Lcmw;->a:Llph;

    .line 122
    .line 123
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    check-cast p0, Llpe;

    .line 128
    .line 129
    const-string v0, "checkAvailableForDownloadFuture"

    .line 130
    .line 131
    const/16 v1, 0x320

    .line 132
    .line 133
    const-string v2, "com/google/android/apps/miphone/aiai/captions/language/persistentimpl/PersistentLanguageManagerImpl"

    .line 134
    .line 135
    const-string v3, "PersistentLanguageManagerImpl.java"

    .line 136
    .line 137
    invoke-interface {p0, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    check-cast p0, Llpe;

    .line 142
    .line 143
    invoke-virtual {p1}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    const-string v0, "Language for Live Caption is not available for download: %s"

    .line 148
    .line 149
    invoke-interface {p0, v0, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 150
    .line 151
    .line 152
    :cond_5
    return-void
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

.method public final synthetic andThen(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
    .locals 2

    .line 1
    iget v0, p0, Lcmf;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_3

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_2

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    if-eq v0, v1, :cond_1

    .line 13
    .line 14
    const/4 v1, 0x4

    .line 15
    if-eq v0, v1, :cond_0

    .line 16
    .line 17
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :cond_1
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_2
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :cond_3
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    :cond_4
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0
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
