.class final Lgvi;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Z

.field final synthetic b:Lgvl;


# direct methods
.method public constructor <init>(Lgvl;Z)V
    .locals 0

    .line 1
    iput-boolean p2, p0, Lgvi;->a:Z

    .line 2
    .line 3
    iput-object p1, p0, Lgvi;->b:Lgvl;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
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
.method public final a(Ljava/lang/Throwable;)V
    .locals 7

    .line 1
    sget-object p0, Lgvl;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v3, "onFailure"

    .line 8
    .line 9
    const/16 v4, 0x15d

    .line 10
    .line 11
    const-string v1, "getLanguageAsrLocale() failed"

    .line 12
    .line 13
    const-string v2, "com/google/android/apps/miphone/aiai/translate/settings/settingsui/datamodel/lcimpl/LiveCaptionSettingPortalViewModelImpl$6"

    .line 14
    .line 15
    const-string v5, "LiveCaptionSettingPortalViewModelImpl.java"

    .line 16
    .line 17
    move-object v6, p1

    .line 18
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    return-void
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 5

    .line 1
    check-cast p1, Lj$/util/Optional;

    .line 2
    .line 3
    invoke-virtual {p1}, Lj$/util/Optional;->isPresent()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    iget-boolean v0, p0, Lgvi;->a:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lgvi;->b:Lgvl;

    .line 14
    .line 15
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Ljava/util/Locale;

    .line 20
    .line 21
    iget-object v2, v0, Lgvl;->o:Ljava/util/Map;

    .line 22
    .line 23
    invoke-interface {v2, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    iget-object v0, v0, Lgvl;->o:Ljava/util/Map;

    .line 30
    .line 31
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Lcll;

    .line 36
    .line 37
    sget-object v1, Lcll;->d:Lcll;

    .line 38
    .line 39
    invoke-virtual {v0, v1}, Lcll;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_1

    .line 44
    .line 45
    :cond_0
    iget-boolean v0, p0, Lgvi;->a:Z

    .line 46
    .line 47
    if-eqz v0, :cond_2

    .line 48
    .line 49
    iget-object v0, p0, Lgvi;->b:Lgvl;

    .line 50
    .line 51
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Ljava/util/Locale;

    .line 56
    .line 57
    iget-object v2, v0, Lgvl;->o:Ljava/util/Map;

    .line 58
    .line 59
    invoke-interface {v2, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v2

    .line 63
    if-eqz v2, :cond_2

    .line 64
    .line 65
    iget-object v0, v0, Lgvl;->o:Ljava/util/Map;

    .line 66
    .line 67
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Lcll;

    .line 72
    .line 73
    sget-object v1, Lcll;->c:Lcll;

    .line 74
    .line 75
    invoke-virtual {v0, v1}, Lcll;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_2

    .line 80
    .line 81
    :cond_1
    iget-object p0, p0, Lgvi;->b:Lgvl;

    .line 82
    .line 83
    invoke-virtual {p1}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    check-cast p1, Ljava/util/Locale;

    .line 88
    .line 89
    new-instance v0, Lgvh;

    .line 90
    .line 91
    invoke-direct {v0}, Lgvh;-><init>()V

    .line 92
    .line 93
    .line 94
    invoke-static {v0}, Lj$/util/Optional;->of(Ljava/lang/Object;)Lj$/util/Optional;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    iget-object p0, p0, Lgvl;->m:Lclx;

    .line 99
    .line 100
    invoke-interface {p0, p1, v0}, Lclx;->e(Ljava/util/Locale;Lj$/util/Optional;)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    :cond_2
    sget-object v0, Lgvl;->a:Llph;

    .line 105
    .line 106
    invoke-virtual {v0}, Llns;->h()Lloq;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    check-cast v0, Llpe;

    .line 111
    .line 112
    const-string v1, "onSuccess"

    .line 113
    .line 114
    const/16 v2, 0x155

    .line 115
    .line 116
    const-string v3, "com/google/android/apps/miphone/aiai/translate/settings/settingsui/datamodel/lcimpl/LiveCaptionSettingPortalViewModelImpl$6"

    .line 117
    .line 118
    const-string v4, "LiveCaptionSettingPortalViewModelImpl.java"

    .line 119
    .line 120
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    check-cast v0, Llpe;

    .line 125
    .line 126
    iget-boolean p0, p0, Lgvi;->a:Z

    .line 127
    .line 128
    const-string v1, "removeLanguage(), empty locale [%s] or infeasible state [%b]"

    .line 129
    .line 130
    invoke-interface {v0, v1, p1, p0}, Llpe;->H(Ljava/lang/String;Ljava/lang/Object;Z)V

    .line 131
    .line 132
    .line 133
    return-void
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
