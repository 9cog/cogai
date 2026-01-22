.class public final synthetic Lcsk;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Lcsz;

.field public final synthetic b:Liwa;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcsz;Liwa;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcsk;->a:Lcsz;

    .line 5
    .line 6
    iput-object p2, p0, Lcsk;->b:Liwa;

    .line 7
    .line 8
    const-string p1, "LIVE_CAPTION"

    .line 9
    .line 10
    iput-object p1, p0, Lcsk;->c:Ljava/lang/String;

    .line 11
    .line 12
    return-void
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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget-object v0, p0, Lcsk;->c:Ljava/lang/String;

    .line 2
    .line 3
    check-cast p1, Ljava/util/Set;

    .line 4
    .line 5
    const-string v1, "LIVE_CAPTION"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_3

    .line 12
    .line 13
    iget-object v1, p0, Lcsk;->b:Liwa;

    .line 14
    .line 15
    iget-object p0, p0, Lcsk;->a:Lcsz;

    .line 16
    .line 17
    sget v2, Lctc;->b:I

    .line 18
    .line 19
    const-string v2, "sound"

    .line 20
    .line 21
    const-string v3, "captions_v1"

    .line 22
    .line 23
    const/4 v4, 0x0

    .line 24
    invoke-virtual {p0, v1, v3, v2, v4}, Lcsz;->o(Liwa;Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_0

    .line 29
    .line 30
    const-string v2, "asr"

    .line 31
    .line 32
    invoke-virtual {p0, v1, v3, v2, v4}, Lcsz;->o(Liwa;Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-nez v2, :cond_0

    .line 37
    .line 38
    const-string v2, "punctuation"

    .line 39
    .line 40
    invoke-virtual {p0, v1, v3, v2, v4}, Lcsz;->o(Liwa;Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    if-eqz v2, :cond_3

    .line 45
    .line 46
    :cond_0
    invoke-virtual {p0, v1, v4}, Lcsz;->n(Liwa;Z)Z

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_3

    .line 51
    .line 52
    iget-object v2, p0, Lcsz;->d:Lcji;

    .line 53
    .line 54
    invoke-interface {v2}, Lcji;->aj()Z

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    if-nez v2, :cond_1

    .line 59
    .line 60
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 61
    .line 62
    invoke-interface {p1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    if-eqz p1, :cond_1

    .line 67
    .line 68
    sget-object p1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 69
    .line 70
    invoke-virtual {p0, v1, p1, v4}, Lcsz;->p(Liwa;Ljava/util/Locale;Z)Z

    .line 71
    .line 72
    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_3

    .line 75
    .line 76
    :cond_1
    :try_start_0
    invoke-interface {v1, v3, v0}, Liwa;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iget-object p0, p0, Lcsz;->h:Ljava/util/Map;

    .line 80
    .line 81
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    check-cast p0, Ljava/util/Set;

    .line 86
    .line 87
    if-eqz p0, :cond_2

    .line 88
    .line 89
    invoke-interface {p0, v3}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    :cond_2
    invoke-static {v3}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    new-instance p1, Lcst;

    .line 97
    .line 98
    invoke-direct {p1}, Lcst;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-interface {v1, p0, p1}, Liwa;->k(Ljava/util/List;Livx;)V

    .line 102
    .line 103
    .line 104
    sget-object p0, Lcsz;->a:Llph;

    .line 105
    .line 106
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    check-cast p0, Llpe;

    .line 111
    .line 112
    const-string p1, "com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl"

    .line 113
    .line 114
    const-string v0, "maybeReleaseLegacyResources"

    .line 115
    .line 116
    const-string v1, "CaptionsResourceManagerImpl.java"

    .line 117
    .line 118
    const/16 v2, 0x261

    .line 119
    .line 120
    invoke-interface {p0, p1, v0, v2, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    check-cast p0, Llpe;

    .line 125
    .line 126
    const-string p1, "maybeReleaseLegacyResources(): legacy resources were released successfully."

    .line 127
    .line 128
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 129
    .line 130
    .line 131
    goto :goto_0

    .line 132
    :catch_0
    move-exception p0

    .line 133
    move-object v6, p0

    .line 134
    sget-object p0, Lcsz;->a:Llph;

    .line 135
    .line 136
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    const-string v3, "maybeReleaseLegacyResources"

    .line 141
    .line 142
    const/16 v4, 0x265

    .line 143
    .line 144
    const-string v1, "maybeReleaseLegacyResources(): failed to release legacy resources."

    .line 145
    .line 146
    const-string v2, "com/google/android/apps/miphone/aiai/captions/resources/remoteimpl/CaptionsResourceManagerImpl"

    .line 147
    .line 148
    const-string v5, "CaptionsResourceManagerImpl.java"

    .line 149
    .line 150
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 151
    .line 152
    .line 153
    :cond_3
    :goto_0
    const/4 p0, 0x0

    .line 154
    return-object p0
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
